fun main () {
// Criar um array bidimensional de dimensões 4 x 5 e populá-lo automaticamente com inteiros
    val array2D2 = Array(4) { Array(5) { (0..99).random() } }

    var soma = 0
    for (l in array2D2.indices) {
        for (c in array2D2[l].indices) {
            soma += array2D2[l][c]
        }
    }

    val totalElementos = array2D2.size * array2D2[0].size
    val media = soma.toDouble() / totalElementos

    println("Soma de todos os valores: $soma")
    println("Média dos valores: $media")
}