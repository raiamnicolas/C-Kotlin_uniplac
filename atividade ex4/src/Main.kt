fun main() {
    val a = IntArray(20)
    for (i in a.indices) {
        println("Digite o ${i + 1}º valor:")
        a[i] = readLine()!!.toInt()
    }

    val b = a.copyOf()
    var i = 0
    var j = b.size - 1
    while (i < j) {
        val tmp = b[i]
        b[i] = b[j]
        b[j] = tmp
        i++
        j--
    }

    println("Vetor A: ${a.joinToString()}")
    println("Vetor B: ${b.joinToString()}")
}
//NICOLAS RAIAM