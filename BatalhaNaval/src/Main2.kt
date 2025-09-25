import kotlin.math.*
import kotlin.random.Random

fun main() {
    var jogarNovamente = true

    while (jogarNovamente) {
        val jogo = BatalhaNaval()
        jogo.jogar()

        print("Deseja jogar novamente? (s/n): ")
        jogarNovamente = readln().lowercase() == "s"
    }

    println("Obrigado por jogar!")
}

class BatalhaNaval {
    // Tabuleiro 10x10: 0=vazio, 1=porta-avioes, 2=cruzador, 3=rebocador
    private val tabuleiro = Array(10) { IntArray(10) }
    private val jogadas = Array(10) { BooleanArray(10) } // true = já jogou
    private val acertos = Array(10) { BooleanArray(10) } // true = acertou navio
    private var pontos = 0
    private var tentativas = 15

    fun jogar() {
        println("\n=== BATALHA NAVAL ===")
        println("Objetivo: Afunde a frota em 15 tentativas!")
        println("Frota: 10 Porta-aviões, 1 Cruzador, 2 Rebocadores")

        colocarNavios()

        while (tentativas > 0 && !todosAfundados()) {
            mostrarTabuleiro()
            println("\nTentativas restantes: $tentativas")
            println("Pontuação: $pontos")

            val coords = lerCoordenadas()
            if (coords != null && !jogadas[coords.first][coords.second]) {
                jogar(coords.first, coords.second)
                tentativas--
            }
        }

        fimDeJogo()
    }

    private fun colocarNavios() {
        // 10 porta-aviões (valor 1)
        repeat(10) {
            val pos = posicaoVazia()
            tabuleiro[pos.first][pos.second] = 1
        }

        // 1 cruzador (valor 2)
        val pos = posicaoVazia()
        tabuleiro[pos.first][pos.second] = 2

        // 2 rebocadores (valor 3)
        repeat(2) {
            val pos = posicaoVazia()
            tabuleiro[pos.first][pos.second] = 3
        }
    }

    private fun posicaoVazia(): Pair<Int, Int> {
        var linha: Int
        var coluna: Int
        do {
            linha = Random.nextInt(10)
            coluna = Random.nextInt(10)
        } while (tabuleiro[linha][coluna] != 0)
        return Pair(linha, coluna)
    }

    private fun mostrarTabuleiro() {
        println("\n  A B C D E F G H I J")
        for (i in 0..9) {
            print("${i+1} ")
            for (j in 0..9) {
                when {
                    acertos[i][j] -> {
                        when (tabuleiro[i][j]) {
                            1 -> print("P ") // Porta-aviões atingido
                            2 -> print("C ") // Cruzador atingido
                            3 -> print("R ") // Rebocador atingido
                        }
                    }
                    jogadas[i][j] -> print("~ ") // Água
                    else -> print(". ") // Não explorado
                }
            }
            println()
        }
    }

    private fun lerCoordenadas(): Pair<Int, Int>? {
        print("Digite as coordenadas (ex: A1): ")
        val input = readln().uppercase()

        if (input.length < 2) return null

        val coluna = input[0] - 'A'
        val linha = input.substring(1).toIntOrNull()?.minus(1)

        if (linha == null || linha !in 0..9 || coluna !in 0..9) {
            println("Coordenadas inválidas!")
            return null
        }

        if (jogadas[linha][coluna]) {
            println("Você já jogou nesta posição!")
            return null
        }

        return Pair(linha, coluna)
    }

    private fun jogar(linha: Int, coluna: Int) {
        jogadas[linha][coluna] = true

        if (tabuleiro[linha][coluna] != 0) {
            // Acertou navio
            acertos[linha][coluna] = true
            when (tabuleiro[linha][coluna]) {
                1 -> {
                    pontos += 5
                    println("Alvo atingido! Porta-aviões abatido!")
                }
                2 -> {
                    pontos += 15
                    println("Alvo atingido! Cruzador abatido!")
                }
                3 -> {
                    pontos += 10
                    println("Alvo atingido! Rebocador abatido!")
                }
            }
        } else {
            // Errou - dar dica de proximidade
            val distancia = calcularDistancia(linha, coluna)
            val dica = when {
                distancia == 1 -> "1"
                distancia == 2 -> "2"
                distancia == 3 -> "3"
                else -> "M"
            }
            println("Água! Dica: $dica - ${getDicaTexto(dica)}")
        }
    }

    private fun calcularDistancia(linha: Int, coluna: Int): Int {
        var menorDistancia = 10

        for (i in 0..9) {
            for (j in 0..9) {
                if (tabuleiro[i][j] != 0 && !acertos[i][j]) {
                    val dist = max(abs(linha - i), abs(coluna - j))
                    if (dist < menorDistancia) {
                        menorDistancia = dist
                    }
                }
            }
        }

        return menorDistancia
    }

    private fun getDicaTexto(dica: String): String = when (dica) {
        "1" -> "Errou, mas está a 1 casa de distância"
        "2" -> "Errou, mas está a 2 casas de distância"
        "3" -> "Errou, mas está a 3 casas de distância"
        else -> "Errou por muito, distância maior que 3"
    }

    private fun todosAfundados(): Boolean {
        for (i in 0..9) {
            for (j in 0..9) {
                if (tabuleiro[i][j] != 0 && !acertos[i][j]) {
                    return false
                }
            }
        }
        return true
    }

    private fun fimDeJogo() {
        println("\n=== FIM DE JOGO ===")

        if (todosAfundados()) {
            println("PARABÉNS! Você afundou toda a frota!")
        } else {
            println("Suas tentativas acabaram!")
        }

        println("Pontuação final: $pontos")

        // Mostrar mapa completo
        println("\n=== MAPA REVELADO ===")
        println("  A B C D E F G H I J")
        for (i in 0..9) {
            print("${i+1} ")
            for (j in 0..9) {
                when {
                    tabuleiro[i][j] != 0 && acertos[i][j] -> {
                        // Navio atingido (VERMELHO)
                        when (tabuleiro[i][j]) {
                            1 -> print("P ")
                            2 -> print("C ")
                            3 -> print("R ")
                        }
                    }
                    tabuleiro[i][j] != 0 -> {
                        // Navio não atingido (AZUL)
                        when (tabuleiro[i][j]) {
                            1 -> print("p ")
                            2 -> print("c ")
                            3 -> print("r ")
                        }
                    }
                    jogadas[i][j] -> print("~ ") // Água (VERDE)
                    else -> print(". ") // Não explorado
                }
            }
            println()
        }

        println("\nLegenda:")
        println("P/C/R = Navios abatidos")
        println("p/c/r = Navios restantes")
        println("~     = Tiros na água")
        println(".     = Não explorado")
    }
}