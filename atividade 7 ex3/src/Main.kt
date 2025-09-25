fun main() {
    val a = DoubleArray(10)
    for (i in a.indices) {
        println("Digite o ${i + 1}º número:")
        a[i] = readLine()!!.toDouble()
    }

    var soma = 0.0
    for (n in a) soma += n
    val media = soma / a.size

    val b = DoubleArray(10)
    for (i in a.indices) {
        b[i] = a[i] * media
    }

    println("Array A: ${a.joinToString()}")
    println("Média: $media")
    println("Array B: ${b.joinToString()}")
}
