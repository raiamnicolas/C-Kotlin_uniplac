fun main() {
    val numeros = listOf(10, 2, 5, 8, 3)
    val total = somaNumerosImpares(numeros)
    println("A soma dos números ímpares é: $total")
}

fun somaNumerosImpares(list: List<Int>): Int {
    var soma = 0
    for (i in 0 until list.size) {
        if (list[i] % 2 == 0) {
            soma += list[i]
        }
    }
    return soma

}