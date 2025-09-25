fun main() {
    println("Digite N:")
    val n = readLine()!!.toInt()
    val v = IntArray(n)

    for (i in v.indices) {
        println("Digite o ${i + 1}º número:")
        v[i] = readLine()!!.toInt()
    }

    var qtd = 0
    print("Pares: ")
    for (num in v) {
        if (num % 2 == 0) {
            print("$num ")
            qtd++
        }
    }
    println()
    println("Quantidade de pares: $qtd")
}
//NICOLAS RAIAM