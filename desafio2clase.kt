fun estaAprobado(nota: Double): Boolean {
    return nota >= 4.0
}

fun calcularPromedio(notas: List<Double>): Double {
    return notas.average()
}

fun main() {

    val notas = listOf(5.5, 3.2, 6.1, 4.0, 2.8, 5.9, 3.9, 6.5)

    println("================================")
    println("REPORTE ACADÉMICO")
    println("================================")
    println()

    println("Notas registradas:")
    for (nota in notas) {
        println(nota)
    }
    println()

    val notasAprobadas = notas.filter { nota -> estaAprobado(nota) }
    val notasReprobadas = notas.filter { nota -> !estaAprobado(nota) }

    println("Notas aprobadas:")
    println(notasAprobadas)
    println()

    println("Notas reprobadas:")
    println(notasReprobadas)
    println()

    val promedioGeneral = notas.average()
    println("Promedio general: $promedioGeneral")

    val hayNotaSobresaliente = notas.any { nota -> nota >= 6.0 }
    println("Existe una nota 6.0 o superior: $hayNotaSobresaliente")

    val todosAprobaron = notas.all { nota -> estaAprobado(nota) }
    println("Todos aprobaron: $todosAprobaron")

    val primeraReprobada = notas.find { nota -> nota < 4.0 }
    println("Primera nota reprobada: $primeraReprobada")
    println()

    val notasConBonificacion = notas.map { nota -> nota + 0.5 }
    println("Notas con bonificación:")
    println(notasConBonificacion)
    println()

    val promedioPorFuncion = calcularPromedio(notas)
    println("Promedio calculado por función: $promedioPorFuncion")
}