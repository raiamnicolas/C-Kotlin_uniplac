import kotlin.math.*
import kotlin.random.Random

/**
 * Função principal - ponto de entrada do programa
 * Controla o loop principal do jogo
 */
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

/**
 * Classe principal que representa o jogo de Batalha Naval
 * Usando apenas comandos básicos aprendidos no início dos cursos
 */
class BatalhaNaval {
    // Tabuleiro onde ficam os navios: 0=água, 1=porta-aviões, 2=cruzador, 3=rebocador
    val tabuleiro = Array(10) { IntArray(10) }
    
    // Marca onde o jogador já atirou: true=já jogou nesta posição
    val jogadas = Array(10) { BooleanArray(10) }
    
    // Marca onde o jogador acertou navios: true=acertou navio aqui
    val acertos = Array(10) { BooleanArray(10) }
    
    // Variáveis de controle do jogo
    var pontos = 0      // Pontuação atual do jogador
    var tentativas = 15 // Número de tiros restantes
    
    // Contadores de navios para estatísticas
    var portaAvioesAfundados = 0
    var cruzadoresAfundados = 0
    var rebocadoresAfundados = 0
    
    /**
     * Função principal que executa uma partida completa
     */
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
        
        // Loop principal do jogo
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
    
    /**
     * Inicializa todos os arrays do jogo
     */
    fun inicializarJogo() {
        // Limpar todos os arrays usando for tradicional
        for (i in 0..9) {
            for (j in 0..9) {
                tabuleiro[i][j] = 0
                jogadas[i][j] = false
                acertos[i][j] = false
            }
        }
        
        // Reset das variáveis
        pontos = 0
        tentativas = 15
        portaAvioesAfundados = 0
        cruzadoresAfundados = 0
        rebocadoresAfundados = 0
    }
    
    /**
     * Coloca todos os navios da frota no tabuleiro
     */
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
    
    /**
     * Exibe o tabuleiro atual do jogo
     */
    fun mostrarTabuleiro() {
        println("\n  A B C D E F G H I J")
        
        for (i in 0..9) {
            print("${i+1} ")
            
            for (j in 0..9) {
                if (acertos[i][j] == true) {
                    // Mostra o tipo de navio atingido
                    if (tabuleiro[i][j] == 1) {
                        print("P ")  // Porta-aviões atingido
                    } else if (tabuleiro[i][j] == 2) {
                        print("C ")  // Cruzador atingido
                    } else if (tabuleiro[i][j] == 3) {
                        print("R ")  // Rebocador atingido
                    }
                } else if (jogadas[i][j] == true) {
                    print("~ ")  // Água
                } else {
                    print(". ")  // Não explorado
                }
            }
            println()
        }
    }
    
    /**
     * Mostra as informações atuais da partida
     */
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
    
    /**
     * Lê a linha das coordenadas do jogador
     */
    fun lerLinha(): Int {
        print("Digite a linha (1 a 10): ")
        val entrada = readLine()?.toIntOrNull() ?: 0
        
        if (entrada < 1 || entrada > 10) {
            println("Linha inválida! Digite um número de 1 a 10")
            return -1
        }
        
        return entrada - 1  // Converte para índice do array (0 a 9)
    }
    
    /**
     * Lê a coluna das coordenadas do jogador
     */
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
    
    /**
     * Processa uma jogada do jogador
     */
    fun processarJogada(linha: Int, coluna: Int) {
        jogadas[linha][coluna] = true
        
        if (tabuleiro[linha][coluna] != 0) {
            // ACERTOU NAVIO
            acertos[linha][coluna] = true
            
            if (tabuleiro[linha][coluna] == 1) {
                // Porta-aviões
                pontos = pontos + 5
                portaAvioesAfundados = portaAvioesAfundados + 1
                println("\nAlvo atingido! Porta-avioes abatido!")
                println("+5 pontos! Pontuação: $pontos")
                
            } else if (tabuleiro[linha][coluna] == 2) {
                // Cruzador
                pontos = pontos + 15
                cruzadoresAfundados = cruzadoresAfundados + 1
                println("\nAlvo atingido! Cruzador abatido!")
                println("+15 pontos! Pontuação: $pontos")
                
            } else if (tabuleiro[linha][coluna] == 3) {
                // Rebocador
                pontos = pontos + 10
                rebocadoresAfundados = rebocadoresAfundados + 1
                println("\nAlvo atingido! Rebocador abatido!")
                println("+10 pontos! Pontuação: $pontos")
            }
            
        } else {
            // ERROU - ÁGUA
            val distancia = calcularDistancia(linha, coluna)
            val dica = ""
            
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
    
    /**
     * Calcula a menor distância até um navio não afundado
     */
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
    
    /**
     * Verifica se todos os navios foram afundados
     */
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
    
    /**
     * Finaliza o jogo mostrando resultados
     */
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
    
    /**
     * Mostra o mapa completo revelando todos os navios
     */
    fun mostrarMapaCompleto() {
        println("\nMAPA COMPLETO REVELADO:")
        println("  A B C D E F G H I J")
        
        for (i in 0..9) {
            print("${i+1} ")
            
            for (j in 0..9) {
                if (tabuleiro[i][j] != 0 && acertos[i][j] == true) {
                    // Navio abatido (VERMELHO)
                    if (tabuleiro[i][j] == 1) {
                        print("P ")  // Porta-aviões abatido
                    } else if (tabuleiro[i][j] == 2) {
                        print("C ")  // Cruzador abatido
                    } else if (tabuleiro[i][j] == 3) {
                        print("R ")  // Rebocador abatido
                    }
                    
                } else if (tabuleiro[i][j] != 0) {
                    // Navio intacto (AZUL)
                    if (tabuleiro[i][j] == 1) {
                        print("p ")  // Porta-aviões intacto
                    } else if (tabuleiro[i][j] == 2) {
                        print("c ")  // Cruzador intacto
                    } else if (tabuleiro[i][j] == 3) {
                        print("r ")  // Rebocador intacto
                    }
                    
                } else if (jogadas[i][j] == true) {
                    print("~ ")  // Tiro na água (VERDE)
                } else {
                    print(". ")  // Não explorado
                }
            }
            println()
        }
        
        println("\nLegenda:")
        println("P/C/R = Navios abatidos (VERMELHO)")
        println("p/c/r = Navios restantes (AZUL)")
        println("~     = Tiros na água (VERDE)")
        println(".     = Não explorado")
    }
    
    /**
     * Mostra as estatísticas finais da partida
     */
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
        
        // Classificação final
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