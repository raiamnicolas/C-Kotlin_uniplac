fun main() {
    var opcao: Int

    //NICOLAS RAIAM

    do {
        println("\n=== MENU DE EXERCÍCIOS ===")
        println("1 - Idade")
        println("2 - Nota Fiscal")
        println("3 - Inverter Valores")
        println("4 - Sorteio")
        println("5 - Adivinhação")
        println("6 - Cifra de César (com deslocamento padrão)")
        println("7 - Cifra de César (com deslocamento personalizado)")
        println("0 - Sair")
        print("Escolha uma opção: ")

        opcao = readLine()?.toIntOrNull() ?: -1

        when (opcao) {
            1 -> exercicioIdade()
            2 -> exercicioNotaFiscal()
            3 -> exercicioInverterValores()
            4 -> exercicioSorteio()
            5 -> exercicioAdivinhacao()
            6 -> {
                print("Digite o texto para criptografar: ")
                val texto = readLine() ?: ""
                println("Resultado: ${cifraCesar(texto)}")
            }
            7 -> {
                print("Digite o texto para criptografar: ")
                val texto = readLine() ?: ""
                print("Digite o deslocamento: ")
                val desloc = readLine()?.toIntOrNull() ?: 0
                println("Resultado: ${cifraCesar(texto, desloc)}")
            }
            0 -> println("Encerrando programa...")
            else -> println("Opção inválida!")
        }
    } while (opcao != 0)
}

//Exercícios

fun exercicioIdade() {
    print("Digite seu nome: ")
    val nome = readLine() ?: ""
    print("Digite sua idade: ")
    val idade = readLine()?.toIntOrNull() ?: 0
    println("Olá $nome, você tem $idade anos.")
}

fun exercicioNotaFiscal() {
    print("Digite o valor do produto: ")
    val valor = readLine()?.toDoubleOrNull() ?: 0.0
    print("Digite a quantidade: ")
    val qtd = readLine()?.toIntOrNull() ?: 0
    val total = valor * qtd
    println("Total da compra: R$ $total")
}

fun exercicioInverterValores() {
    print("Digite o primeiro valor: ")
    var a = readLine()?.toIntOrNull() ?: 0
    print("Digite o segundo valor: ")
    var b = readLine()?.toIntOrNull() ?: 0
    val temp = a
    a = b
    b = temp
    println("Valores invertidos: a=$a, b=$b")
}

fun exercicioSorteio() {
    val numeroSorteado = (1..10).random()
    print("Adivinhe um número de 1 a 10: ")
    val palpite = readLine()?.toIntOrNull() ?: 0
    if (palpite == numeroSorteado) {
        println("Parabéns! Você acertou.")
    } else {
        println("Errou! O número era $numeroSorteado.")
    }
}

fun exercicioAdivinhacao() {
    val numeroSorteado = (1..100).random()
    var tentativas = 0
    var palpite: Int
    println("Tente adivinhar o número entre 1 e 100")
    do {
        print("Digite seu palpite: ")
        palpite = readLine()?.toIntOrNull() ?: 0
        tentativas++
        when {
            palpite < numeroSorteado -> println("Maior!")
            palpite > numeroSorteado -> println("Menor!")
        }
    } while (palpite != numeroSorteado)
    println("Acertou em $tentativas tentativas!")
}

//Cifra de César

fun cifraCesar(texto: String): String {
    return cifraCesar(texto, 3)
}

fun cifraCesar(texto: String, desloc: Int): String {
    val resultado = StringBuilder()
    for (char in texto) {
        if (char.isLetter()) {
            val base = if (char.isUpperCase()) 'A' else 'a'
            val novoChar = ((char - base + desloc) % 26 + base.code).toChar()
            resultado.append(novoChar)
        } else {
            resultado.append(char)
        }
    }
    return resultado.toString()
}
