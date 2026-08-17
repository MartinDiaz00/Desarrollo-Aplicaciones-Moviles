class Cliente(
    var nombre: String,
    var rut: String,

) {
    //Contenido
    fun mostrarInformacion() {
        println("$nombre con rut: $rut")

    }
}