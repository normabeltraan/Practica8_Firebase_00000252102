package mx.edu.itson.potros.practica8

data class User(
    var firstName: String? = null,
    var lastName: String? = null,
    var age: String? = null
) {
    override fun toString() = "$firstName\t$lastName\t$age"
}
