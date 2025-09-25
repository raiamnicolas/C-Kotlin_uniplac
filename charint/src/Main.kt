fun main() {
    print("Digite seu nome: ")
    val nome = readln()

    for (c in nome) {
        val valor = c.code
        val divisao = valor / 4.0
        val inteira = valor / 4
        val resto = valor % 4
        val fracionada = divisao - inteira

        println("$c = $valor / 4 = $divisao | Inteira: $inteira | Fracionada: $fracionada | Resto: $resto")
    }
}
//NICOLAS RAIAM MELO PEREIRA