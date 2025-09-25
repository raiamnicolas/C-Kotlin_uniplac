// NICOLAS RAIAM MELO PEREIRA
fun main() {
    print("Digite o texto plano: ")
    val textoPlano = readln()

    val deslocamento = 4

    val sbCifrado = StringBuilder(textoPlano)
    for (i in 0 until sbCifrado.length) {
        sbCifrado.setCharAt(i, (sbCifrado[i].code + deslocamento).toChar())
    }

    println("Texto cifrado: $sbCifrado")

    val sbDecifrado = StringBuilder(sbCifrado.toString())
    for (i in 0 until sbDecifrado.length) {
        sbDecifrado.setCharAt(i, (sbDecifrado[i].code - deslocamento).toChar())
    }

    println("Texto decifrado: $sbDecifrado")
}
