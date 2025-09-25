import kotlin.random.Random

fun main() {
    val v = IntArray(30)
    for (i in v.indices) {
        v[i] = Random.nextInt(0, 100)
    }

    println("Original: ${v.joinToString()}")
    v.sort()
    println("Ordenado: ${v.joinToString()}")
}
//NICOLAS RAIAM