package mx.edu.itson.potros.practica8

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.*

class MainActivity : AppCompatActivity() {
    //Conectar a la BD de Firebase
    private val userRef = FirebaseDatabase.getInstance().getReference("Users")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnSave: Button = findViewById(R.id.save_button) as Button
        btnSave.setOnClickListener { saveMarkFromForm() }

        userRef.addChildEventListener(object : ChildEventListener {
            override fun onCancelled(error: DatabaseError) {}
            override fun onChildMoved(snapshot: DataSnapshot, previousChildName: String?) {}
            override fun onChildChanged(snapshot: DataSnapshot, previousChildName: String?) {}
            override fun onChildRemoved(snapshot: DataSnapshot) {}

            override fun onChildAdded(dataSnapshot: DataSnapshot, p1: String?) {
                val value = dataSnapshot.getValue(User::class.java)

                if (value is User) {
                    val usuario = value
                    if (usuario != null) {
                        writeMark(usuario)
                    }
                }
            }
        })
    }
    //Declarar las funciones
    private fun saveMarkFromForm() {
        val name: EditText = findViewById(R.id.et_name) as EditText
        val lastName: EditText = findViewById(R.id.et_lastName) as EditText
        val age: EditText = findViewById(R.id.et_age) as EditText

        val usuario = User(
            firstName = name.text.toString(),
            lastName = lastName.text.toString(),
            age = age.text.toString()
        )

        userRef.push().setValue(usuario)

        name.setText("")
        lastName.setText("")
        age.setText("")
    }

    private fun writeMark(mark: User) {
        val listV: TextView = findViewById(R.id.list_textView) as TextView
        val text = listV.text.toString() + mark.toString() + "\n"
        listV.text = text
    }

    }
