/**
 * Mini Desafío - Clase 1
 * Fundamentos de Kotlin: variables, tipos de datos y operaciones
 *
 * Empresa: venta de entradas para un evento
 * Solo se usan los contenidos de la Clase 1 (val, var, String, Int,
 * Double, Boolean, Char, operadores matemáticos, comparaciones,
 * operadores lógicos y String Templates). No se usan if, when,
 * ciclos ni funciones adicionales.
 */
fun main() {

    //Datos del evento (val = no cambian)
    val nombreEvento: String = "Kotlin Fest"
    val precioEntrada: Double = 12500.0
    val cargoServicio: Double = 1500.0
    val descuento: Double = 5000.0
    val eventoDisponible: Boolean = true
    val categoria: Char = 'A'

    //Datos del comprador (val = no cambian) 
    val edadComprador: Int = 20
    val tieneAutorizacion: Boolean = true
    
    var cantidadEntradas: Int = 3
    val subtotal: Double = precioEntrada * cantidadEntradas
    val cargoTotalServicio: Double = cargoServicio * cantidadEntradas
    val totalAntesDescuento: Double = subtotal + cargoTotalServicio
    val totalFinal: Double = totalAntesDescuento - descuento
    val esMayorDeEdad: Boolean = edadComprador >= 18

    val puedeComprar: Boolean = esMayorDeEdad && tieneAutorizacion && eventoDisponible
    val compraGrande: Boolean = (cantidadEntradas >= 3) && (totalFinal > 30000)
    cantidadEntradas = cantidadEntradas + 1
    
    println("================================")
    println("RESUMEN DE COMPRA")
    println("================================")
    println()
    println("Evento: $nombreEvento")
    println("Categoría: $categoria")
    println("Precio entrada: \$$precioEntrada")
    println("Cantidad inicial: ${cantidadEntradas - 1}")
    println()
    println("Subtotal: \$$subtotal")
    println("Cargo por servicio: \$$cargoTotalServicio")
    println("Total antes del descuento: \$$totalAntesDescuento")
    println("Descuento: \$$descuento")
    println("Total final: \$$totalFinal")
    println()
    println("Mayor de edad: $esMayorDeEdad")
    println("Evento disponible: $eventoDisponible")
    println("Tiene autorización: $tieneAutorizacion")
    println("Puede comprar: $puedeComprar")
    println()
    println("Cantidad actualizada: $cantidadEntradas")
    println("Compra grande: $compraGrande")
}