// NICOLAS RAIAM MELO PEREIRA
fun main() {
    for (i in 1..1_000_000) {
        if (i % 11 == 0 && i % 13 == 0 && i % 17 == 0) {
            println(i)
            break
        }
    }
}
