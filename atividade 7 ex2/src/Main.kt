import kotlin.random.Random
import kotlin.random.nextInt

//NICOLAS RAIAM MELO PEREIRA

fun main () {
    val v = IntArray(30)
    for (i in v.indices) {
        v[i] = Random.nextInt(0,100)
    }

    var menor =v[0]
    var posMenor = 0
    var maior = v[0]
    var posMaior = 0
    var soma = 0

    for (i in v.indices) {
        soma += v[i]
        if (v[i] < menor) { menor = v[i]; posMenor = i }
        if (v[i] > maior) { maior = v[i]; posMaior = i }
    }

    val media = soma.toDouble() / v.size

    println("Conteúdo: ${v.joinToString()}")
    println("Menor: $menor na posição $posMenor")
    println("Maior: $maior na posição $posMaior")
    println("Média: $media")
}
