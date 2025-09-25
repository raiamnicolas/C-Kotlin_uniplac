fun main() {
    println("Digite N:")
    val n = readLine()!!.toInt()

    val a = IntArray(n)
    val b = IntArray(n)
    val c = IntArray(n)

    for (i in a.indices) {
        print("A[$i]: ")
        a[i] = readLine()!!.toInt()
    }
    for (i in b.indices) {
        print("B[$i]: ")
        b[i] = readLine()!!.toInt()
    }
    for (i in c.indices) {
        c[i] = a[i] + b[i]
    }

    println("A: ${a.joinToString()}")
    println("B: ${b.joinToString()}")
    println("C: ${c.joinToString()}")
}
//NICOLAS RAIAM