import kotlin.random.Random

fun main() {
    val numeroSorteado = Random.nextInt(0, 100)
    var tentativas: Int
    println("Tente adivinhar o número entre 0 e 99!")

    while (true) {
        print("Digite um número (ou -1 para sair): ")
        tentativas = readln().toInt()

        if (tentativas == -1) {
            println("Você desistiu! O número era $numeroSorteado")
            break
        }

        if (tentativas == numeroSorteado) {
            println("Parabéns! Você acertou, o número era $numeroSorteado")
            break
        } else if (tentativas < numeroSorteado) {
            println("O número sorteado é MAIOR")
        } else {
            println("O número sorteado é MENOR")
        }
    }
}
//NICOLAS RAIAM