// Herencia :
class CuentaAhorro(
    numeroCuenta: Int,
    cliente: Cliente,
    saldoInicial: Double,
    val tasaInteres: Double

) : CuentaBancaria(numeroCuenta = numeroCuenta, cliente, saldoInicial) {
    //Heredo metodo con polimorfismo
    //Sobreescribir = Override
    override fun mostrarTipoCuenta() {
        println("Tipo de Cuenta: Cuenta de Ahorro")
        println("Interes: $tasaInteres")
    }
}