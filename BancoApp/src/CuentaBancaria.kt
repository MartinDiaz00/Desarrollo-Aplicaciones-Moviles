open class CuentaBancaria (
    val numeroCuenta: Int,
    val cliente: Cliente, //enlazando dato a la CLASE de cliente
    saldoInicial: Double
){

    // Encapsular = Proteger Datos
    private var saldo: Double = saldoInicial

    // Crear metodo para acceder al saldo sin acceder directo al saldo

    fun obtenerSaldo(): Double{
        return saldo // Permite consultar el saldo sin acceder directamente
    }

    // Deposito
    fun depositar(monto:Double){
        if (monto <= 0){
            // Para lanzar una exception
            throw IllegalArgumentException("El monto debe ser mayor a 0")
        }
        // En caso contrario (Que si se deposite)
        saldo += monto
        println("Dinero ingresado: $monto")

    }

    // Retiro de dinero
    fun retirar(monto: Double){
        if (monto > saldo){
            throw SaldoInsuficienteException("Saldo Insuficiente")
        }

        // Si el monto es menor al saldo
        saldo -= monto
        println("Cantidad retirada: $monto")
    }

    // Polimorfismo
    // Open = metodo abierto para que las clases hijas puedan cambiar su comportamiento
    open fun mostrarTipoCuenta(){
        println("Cuenta Bancaria")

    }

}