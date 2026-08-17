fun main(){
    println("Banco App")

    // Creamos un cliente
    val cliente = Cliente(nombre = "Martin Diaz", rut = "22.102.514-8")

    // Crear cuentas
    val cuentaAhorro = CuentaAhorro(numeroCuenta = 1001, cliente, saldoInicial = 100000.0, tasaInteres = 3.5)
    val cuentaCorriente = CuentaCorriente(numeroCuenta = 1002, cliente, saldoInicial = 180000.0, 200000.0)


    // Polimorfismo
    val cuentas: List<CuentaBancaria> = listOf(cuentaAhorro, cuentaCorriente)

    for(cuenta in cuentas){
        println(cuenta)
        println("=================")
        cuenta.mostrarTipoCuenta()
    }



    // Manejo de Errores

    try{
        println("Ingrese el monto a retirar: ")
        val monto = readln().toDouble()
        cuentaAhorro.retirar(monto)
        println("Saldo restante: $ ${cuentaAhorro.obtenerSaldo()}")
    }catch(error:NumberFormatException){
        println("Error, debes ingresar un dato numerico")
    }catch(error:SaldoInsuficienteException){
        println("Error: ${error.message}")
    }finally{
        println("Operacion Bancaria Finalizada")
    }

    println("Programa Finalizado Correctamente")



}