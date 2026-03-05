package Quiz1
// Quiz1 v2 – Fundamentos de Kotlin
// Se construlle la clase data que representa la entidad Huesped
data class Huesped(
    val documento: String,
    val nombreCompleto: String,
    val telefono: String,
    val correo: String
)

fun main() {
    println(" SISTEMA REGISTRO DE HUESPED ")

    // Se solicita al usuario ingresar el documento y se establecen las validaciones correspondientes
    var documento: String
    do {
        print("Ingrese número de documento: ")
        documento = readLine()?.trim() ?: ""

        // el when lo utilizamos dentro del do para definirque print se debe usar

        when {
            documento.isBlank() ->
                println("El documento no puede estar vacío.")
            !documento.matches(Regex("^[0-9]+$")) ->
                println("El documento solo debe contener números.")
            documento.length !in 6..12 ->
                println("El documento debe tener entre 6 y 12 dígitos.")
        }
   // Este ciclo while vuelve a pedir el dato solicitado si ocurre alguno de los errores de lo contrario termina y asi sucede en los otros procesos solicitados
    } while (
        documento.isBlank() ||
        !documento.matches(Regex("^[0-9]+$")) ||
        documento.length !in 6..12
    )

    // Se le solicita al usuario el nombre completo y se realizan las validaciones necesarias
    var nombre: String
    do {
        print("Ingrese nombres completos: ")
        nombre = readLine()?.trim() ?: ""

        when {
            nombre.isBlank() ->
                println("El nombre no puede estar vacío.")
            nombre.length < 3 ->
                println("El nombre debe tener al menos 3 caracteres.")
            !nombre.matches(Regex("^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$")) ->
                println("El nombre solo puede contener letras y espacios.")
        }

    } while (
        nombre.isBlank() ||
        nombre.length < 3 ||
        !nombre.matches(Regex("^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$"))
    )

    // Se solicita al usuario ingresar el numero de telefono con las validaciones necesarias
    var telefono: String
    do {
        print("Ingrese número de teléfono: ")
        telefono = readLine()?.trim() ?: ""

        when {
            !telefono.matches(Regex("^[0-9]+$")) ->
                println("El teléfono solo debe contener números.")
            telefono.length != 10 ->
                println("El teléfono debe tener exactamente 10 dígitos.")
        }

    } while (
        !telefono.matches(Regex("^[0-9]+$")) ||
        telefono.length != 10
    )

    // se le solicita al usuario ingresar el correo con las validaciones necesarias
    var correo: String
    val regexCorreo =
        Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    do {
        print("Ingrese correo electrónico: ")
        correo = readLine()?.trim() ?: ""

        when {
            correo.isBlank() ->
                println(" El correo no puede estar vacío.")
            correo.contains(" ") ->
                println("El correo no debe contener espacios.")
            !correo.matches(regexCorreo) ->
                println("Formato de correo inválido.")
        }

    } while (
        correo.isBlank() ||
        correo.contains(" ") ||
        !correo.matches(regexCorreo)
    )

    // Se esta creando el objeto huesped con los datos solicitados
    val huesped = Huesped(
        documento = documento,
        nombreCompleto = nombre,
        telefono = telefono,
        correo = correo
    )

    // Se entrega el resumen de los datos ingresados
    println(" REGISTRO DEL HUESPED ")
    println("Documento: ${huesped.documento}")
    println("Nombre: ${huesped.nombreCompleto}")
    println("Teléfono: ${huesped.telefono}")
    println("Correo: ${huesped.correo}")
    println("Registro realizado correctamente.")
}