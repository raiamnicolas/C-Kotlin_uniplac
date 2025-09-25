
    import kotlin.random.Random
    fun main() {

        val valorSistema = Random.nextInt(0, 11)

        print("Digite um número entre 0 e 10: ")
        val valorUsuario = readln().toInt()

        if (valorUsuario < 0 || valorUsuario > 10) {
            println("$valorUsuario está fora da faixa de valor permitida!")
        }
        else if (valorUsuario < valorSistema) {
            println("Errou! Deveria ter digitado um valor maior!")
        }
        else if (valorUsuario > valorSistema) {
            println("Errou! Deveria ter digitado um valor menor!")
        }
        else {
            println("Parabéns! Você acertou o número!")
        }

        println("Número sorteado pelo sistema: $valorSistema")
    }


// Nicolas Raiam Melo Pereira