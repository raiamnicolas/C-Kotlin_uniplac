// NICOLAS RAIAM MELO PEREIRA
fun main() {
    print("Digite o texto plano: ")
    val textoPlano = readln()

    val deslocamento = 4

    val textoCifrado = StringBuilder()
    for (c in textoPlano) {
        textoCifrado.append((c.code + deslocamento).toChar())
    }

    println("Texto cifrado: $textoCifrado")

    val textoDecifrado = StringBuilder()
    for (c in textoCifrado.toString()) {
        textoDecifrado.append((c.code - deslocamento).toChar())
    }

    println("Texto decifrado: $textoDecifrado")
}
