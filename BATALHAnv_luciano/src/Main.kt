import kotlin.math.*
import kotlin.random.Random

/*
ALUNOS:
ALEXANDRE ROCHA - FEATURES
CARLOS EDUARDO - INTERFACE
NICOLAS PEREIRA - LOGICA
 */

// Loop principal, permite jogar várias vezes
fun main() {
    var jogarNovamente = true

    while (jogarNovamente) {
        val jogo = BatalhaNaval()
        jogo.jogar()

        print("Deseja jogar novamente? (s/n): ")
        val resposta = readLine()?.lowercase() ?: "n"
        when (resposta) {
            "s", "sim" -> jogarNovamente = true
            else -> jogarNovamente = false
        }
    }

    println("Obrigado por jogar Batalha Naval!")
}

// Controla toda a lógica e dados de uma partida
class BatalhaNaval {
    // --- Códigos de Cor ANSI ---
    val RESET = "\u001B[0m"
    val VERMELHO = "\u001B[31m"
    val VERDE = "\u001B[32m"
    val AZUL = "\u001B[34m"

    // --- Arrays Principais ---
    // 0=água, 1=porta-aviões, 2=cruzador, 3=rebocador
    val tabuleiro = Array(10) { IntArray(10) }
    val jogadas = Array(10) { BooleanArray(10) }
    val acertos = Array(10) { BooleanArray(10) }

    // --- Variáveis de Controle ---
    var pontos = 0
    var tentativas = 15
    var portaAvioesAfundados = 0
    var cruzadoresAfundados = 0
    var rebocadoresAfundados = 0

    // Orquestra uma partida do início ao fim
    fun jogar() {
        println("\n==================================================")
        println("           BATALHA NAVAL")
        println("==================================================")
        println("OBJETIVO: Afunde a frota em 15 tentativas!")
        println("FROTA: 10 Porta-avioes, 1 Cruzador, 2 Rebocadores")
        println("PONTOS: Porta-avioes(5), Cruzador(15), Rebocador(10)")
        println("==================================================")

        inicializarJogo()
        colocarNavios()

        while (tentativas > 0 && todosAfundados() == false) {
            mostrarTabuleiro()
            mostrarStatus()

            val linha = lerLinha()
            val coluna = lerColuna()

            if (linha != -1 && coluna != -1) {
                if (jogadas[linha][coluna] == false) {
                    processarJogada(linha, coluna)
                    tentativas = tentativas - 1
                } else {
                    println("Você já jogou nesta posição!")
                }
            }
        }

        finalizarJogo()
    }

    // Limpa o tabuleiro e reseta as variáveis para uma nova partida
    fun inicializarJogo() {
        for (i in 0..9) {
            for (j in 0..9) {
                tabuleiro[i][j] = 0
                jogadas[i][j] = false
                acertos[i][j] = false
            }
        }

        pontos = 0
        tentativas = 15
        portaAvioesAfundados = 0
        cruzadoresAfundados = 0
        rebocadoresAfundados = 0
    }

    // Posiciona a frota aleatoriamente no tabuleiro
    fun colocarNavios() {
        // Coloca 10 porta-aviões (valor 1)
        var contador = 0
        while (contador < 10) {
            val linha = Random.nextInt(0, 10)
            val coluna = Random.nextInt(0, 10)
            if (tabuleiro[linha][coluna] == 0) {
                tabuleiro[linha][coluna] = 1
                contador = contador + 1
            }
        }

        // Coloca 1 cruzador (valor 2)
        var colocado = false
        while (colocado == false) {
            val linha = Random.nextInt(0, 10)
            val coluna = Random.nextInt(0, 10)
            if (tabuleiro[linha][coluna] == 0) {
                tabuleiro[linha][coluna] = 2
                colocado = true
            }
        }

        // Coloca 2 rebocadores (valor 3)
        contador = 0
        while (contador < 2) {
            val linha = Random.nextInt(0, 10)
            val coluna = Random.nextInt(0, 10)
            if (tabuleiro[linha][coluna] == 0) {
                tabuleiro[linha][coluna] = 3
                contador = contador + 1
            }
        }

        println("Frota inimiga posicionada! A batalha começou!")
    }

    // Desenha o tabuleiro que o jogador vê durante a partida
    fun mostrarTabuleiro() {
        println("\n  A B C D E F G H I J")

        for (i in 0..9) {
            print("${i+1} ")

            for (j in 0..9) {
                if (acertos[i][j] == true) {
                    if (tabuleiro[i][j] == 1) {
                        print("$VERMELHO" + "P " + "$RESET")
                    } else if (tabuleiro[i][j] == 2) {
                        print("$VERMELHO" + "C " + "$RESET")
                    } else if (tabuleiro[i][j] == 3) {
                        print("$VERMELHO" + "R " + "$RESET")
                    }
                } else if (jogadas[i][j] == true) {
                    print("$VERDE" + "~ " + "$RESET")
                } else {
                    print(". ")
                }
            }
            println()
        }
    }

    // Mostra os contadores (tentativas, pontos, etc)
    fun mostrarStatus() {
        println("\nSTATUS DA PARTIDA:")
        println("Tentativas restantes: $tentativas")
        println("Pontuação atual: $pontos")
        println("Navios afundados:")
        println("  Porta-avioes: $portaAvioesAfundados/10")
        println("  Cruzadores: $cruzadoresAfundados/1")
        println("  Rebocadores: $rebocadoresAfundados/2")

        val totalAfundados = portaAvioesAfundados + cruzadoresAfundados + rebocadoresAfundados
        println("  Total: $totalAfundados/13")
    }

    // Captura e valida a linha (1-10) do jogador
    fun lerLinha(): Int {
        print("Digite a linha (1 a 10): ")
        val entrada = readLine()?.toIntOrNull() ?: 0

        if (entrada < 1 || entrada > 10) {
            println("Linha inválida! Digite um número de 1 a 10")
            return -1
        }
        return entrada - 1
    }

    // Captura e valida a coluna (A-J) do jogador
    fun lerColuna(): Int {
        print("Digite a coluna (A a J): ")
        val entrada = readLine()?.uppercase() ?: ""

        if (entrada.length != 1) {
            println("Coluna inválida! Digite uma letra de A a J")
            return -1
        }

        val coluna = entrada[0] - 'A'

        if (coluna < 0 || coluna > 9) {
            println("Coluna inválida! Digite uma letra de A a J")
            return -1
        }
        return coluna
    }

    // Lógica do tiro: verifica se acertou, calcula pontos, etc.
    fun processarJogada(linha: Int, coluna: Int) {
        jogadas[linha][coluna] = true

        if (tabuleiro[linha][coluna] != 0) {
            acertos[linha][coluna] = true

            if (tabuleiro[linha][coluna] == 1) {
                pontos = pontos + 5
                portaAvioesAfundados = portaAvioesAfundados + 1
                println("\nAlvo atingido! Porta-avioes abatido!")
                println("+5 pontos! Pontuação: $pontos")
            } else if (tabuleiro[linha][coluna] == 2) {
                pontos = pontos + 15
                cruzadoresAfundados = cruzadoresAfundados + 1
                println("\nAlvo atingido! Cruzador abatido!")
                println("+15 pontos! Pontuação: $pontos")
            } else if (tabuleiro[linha][coluna] == 3) {
                pontos = pontos + 10
                rebocadoresAfundados = rebocadoresAfundados + 1
                println("\nAlvo atingido! Rebocador abatido!")
                println("+10 pontos! Pontuação: $pontos")
            }
        } else {
            val distancia = calcularDistancia(linha, coluna)
            if (distancia == 1) {
                println("\nÁgua! Dica: 1 - Errou, mas está a 1 casa de distância")
            } else if (distancia == 2) {
                println("\nÁgua! Dica: 2 - Errou, mas está a 2 casas de distância")
            } else if (distancia == 3) {
                println("\nÁgua! Dica: 3 - Errou, mas está a 3 casas de distância")
            } else {
                println("\nÁgua! Dica: M - Errou por muito, distância maior que 3")
            }
        }
    }

    // Lógica da dica: calcula a distância para o navio mais próximo
    fun calcularDistancia(linha: Int, coluna: Int): Int {
        var menorDistancia = 10

        for (i in 0..9) {
            for (j in 0..9) {
                if (tabuleiro[i][j] != 0 && acertos[i][j] == false) {
                    val distLinha = if (linha > i) linha - i else i - linha
                    val distColuna = if (coluna > j) coluna - j else j - coluna
                    val dist = if (distLinha > distColuna) distLinha else distColuna

                    if (dist < menorDistancia) {
                        menorDistancia = dist
                    }
                }
            }
        }
        return menorDistancia
    }

    // Verifica a condição de vitória (todos os navios afundados)
    fun todosAfundados(): Boolean {
        for (i in 0..9) {
            for (j in 0..9) {
                if (tabuleiro[i][j] != 0 && acertos[i][j] == false) {
                    return false
                }
            }
        }
        return true
    }

    // Chamado no fim da partida para mostrar os resultados
    fun finalizarJogo() {
        println("\n==================================================")
        println("              FIM DE JOGO")
        println("==================================================")

        if (todosAfundados() == true) {
            println("PARABÉNS! Você afundou toda a frota inimiga!")
        } else {
            println("Suas tentativas acabaram!")
        }

        println("Pontuação final: $pontos")

        mostrarMapaCompleto()
        mostrarEstatisticas()
    }

    // Mostra o gabarito no final, com todos os navios
    fun mostrarMapaCompleto() {
        println("\nMAPA COMPLETO REVELADO:")
        println("  A B C D E F G H I J")

        for (i in 0..9) {
            print("${i+1} ")
            for (j in 0..9) {
                if (tabuleiro[i][j] != 0 && acertos[i][j] == true) {
                    if (tabuleiro[i][j] == 1) {
                        print("$VERMELHO" + "P " + "$RESET")
                    } else if (tabuleiro[i][j] == 2) {
                        print("$VERMELHO" + "C " + "$RESET")
                    } else if (tabuleiro[i][j] == 3) {
                        print("$VERMELHO" + "R " + "$RESET")
                    }
                } else if (tabuleiro[i][j] != 0) {
                    if (tabuleiro[i][j] == 1) {
                        print("$AZUL" + "p " + "$RESET")
                    } else if (tabuleiro[i][j] == 2) {
                        print("$AZUL" + "c " + "$RESET")
                    } else if (tabuleiro[i][j] == 3) {
                        print("$AZUL" + "r " + "$RESET")
                    }
                } else if (jogadas[i][j] == true) {
                    print("$VERDE" + "~ " + "$RESET")
                } else {
                    print(". ")
                }
            }
            println()
        }

        println("\nLegenda:")
        println("$VERMELHO" + "P/C/R = Navios abatidos" + "$RESET")
        println("$AZUL" + "p/c/r = Navios restantes" + "$RESET")
        println("$VERDE" + "~     = Tiros na água" + "$RESET")
        println(".     = Não explorado")
    }

    // Mostra o placar final com precisão, eficiência, etc.
    fun mostrarEstatisticas() {
        val tentativasUsadas = 15 - tentativas
        val totalNavios = 13
        val naviosAfundados = portaAvioesAfundados + cruzadoresAfundados + rebocadoresAfundados

        println("\nESTATÍSTICAS FINAIS:")
        println("Pontuação Final: $pontos pontos")
        println("Tentativas Usadas: $tentativasUsadas/15")

        if (tentativasUsadas > 0) {
            val precisao = (naviosAfundados * 100) / tentativasUsadas
            println("Precisão: $precisao%")
        }

        val eficiencia = (naviosAfundados * 100) / totalNavios
        println("Eficiência: $eficiencia%")

        println("\nNAVIOS DESTRUÍDOS:")
        val pontosPortaAvioes = portaAvioesAfundados * 5
        val pontosCruzadores = cruzadoresAfundados * 15
        val pontosRebocadores = rebocadoresAfundados * 10

        println("Porta-aviões: $portaAvioesAfundados/10 ($pontosPortaAvioes pts)")
        println("Cruzadores: $cruzadoresAfundados/1 ($pontosCruzadores pts)")
        println("Rebocadores: $rebocadoresAfundados/2 ($pontosRebocadores pts)")

        if (pontos >= 70) {
            println("\nCLASSIFICAÇÃO: ALMIRANTE!")
        } else if (pontos >= 50) {
            println("\nCLASSIFICAÇÃO: CAPITÃO!")
        } else if (pontos >= 30) {
            println("\nCLASSIFICAÇÃO: TENENTE!")
        } else if (pontos >= 15) {
            println("\nCLASSIFICAÇÃO: RECRUTA!")
        } else {
            println("\nCLASSIFICAÇÃO: MARINHEIRO NOVATO!")
        }
    }
}
