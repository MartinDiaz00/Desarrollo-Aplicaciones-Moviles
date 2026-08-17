class CuentaCorriente(
    numeroCuenta: Int,
    cliente: Cliente,
    saldoInicial: Double,
    val limiteTransferencia: Double
) : CuentaBancaria(numeroCuenta, cliente, saldoInicial) {
    override fun mostrarTipoCuenta() {
        println("Cuenta Corriente")
        println("Limite de transferencia: $limiteTransferencia")
    }
}