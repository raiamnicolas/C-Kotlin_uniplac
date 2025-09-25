import kotlin.math.*
import kotlin.random.Random

/**
 * Função principal - ponto de entrada do programa
 * Controla o loop principal do jogo e pergunta se quer jogar novamente
 */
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

/**
 * Classe principal que representa o jogo de Batalha Naval
 * Contém toda a lógica do jogo, tabuleiro e controle de pontuação
 */
class BatalhaNaval {
    // Tabuleiro onde ficam os navios: 0=água, 1=porta-aviões, 2=cruzador, 3=rebocador
    private val tabuleiro = Array(10) { IntArray(10) }
    
    // Marca onde o jogador já atirou: true=já jogou nesta posição
    private val jogadas = Array(10) { BooleanArray(10) }
    
    // Marca onde o jogador acertou navios: true=acertou navio aqui
    private val acertos = Array(10) { BooleanArray(10) }
    
    // Variáveis de controle do jogo
    private var pontos = 0      // Pontuação atual do jogador
    private var tentativas = 15 // Número de tiros restantes
    
    /**
     * Função principal que executa uma partida completa
     * Mostra instruções, coloca navios, executa turnos e finaliza o jogo
     */
    fun jogar() {
        println("\n=== BATALHA NAVAL ===")
        println("Objetivo: Afunde a frota em 15 tentativas!")
        println("Frota: 10 Porta-aviões, 1 Cruzador, 2 Rebocadores")
        
        colocarNavios()  // Posiciona todos os navios no tabuleiro
        
        // Loop principal do jogo - continua até acabar tentativas ou afundar tudo
        while (tentativas > 0 && !todosAfundados()) {
            mostrarTabuleiro()  // Exibe o tabuleiro atual
            println("\nTentativas restantes: $tentativas")
            println("Pontuação: $pontos")
            
            val coords = lerCoordenadas()  // Lê onde o jogador quer atirar
            if (coords != null && !jogadas[coords.first][coords.second]) {
                jogar(coords.first, coords.second)  // Processa o tiro
                tentativas--  // Diminui o número de tentativas
            }
        }
        
        fimDeJogo()  // Mostra resultado final e estatísticas
    }
    
    /**
     * Coloca todos os navios da frota aleatoriamente no tabuleiro
     * Garante que não se sobreponham usando posições vazias
     */
    private fun colocarNavios() {
        // Coloca 10 porta-aviões (representados pelo número 1)
        repeat(10) {
            val pos = posicaoVazia()  // Encontra uma posição livre
            tabuleiro[pos.first][pos.second] = 1
        }
        
        // Coloca 1 cruzador (representado pelo número 2)
        val pos = posicaoVazia()
        tabuleiro[pos.first][pos.second] = 2
        
        // Coloca 2 rebocadores (representados pelo número 3)
        repeat(2) {
            val pos = posicaoVazia()
            tabuleiro[pos.first][pos.second] = 3
        }
    }
    
    /**
     * Encontra uma posição vazia no tabuleiro para colocar um navio
     * Usa números aleatórios até encontrar uma casa que tenha valor 0 (água)
     */
    private fun posicaoVazia(): Pair<Int, Int> {
        var linha: Int
        var coluna: Int
        do {
            linha = Random.nextInt(10)   // Linha aleatória de 0 a 9
            coluna = Random.nextInt(10)  // Coluna aleatória de 0 a 9
        } while (tabuleiro[linha][coluna] != 0)  // Repete se a posição já tem navio
        return Pair(linha, coluna)
    }
    
    /**
     * Exibe o tabuleiro atual para o jogador
     * Mostra diferentes símbolos dependendo do estado de cada posição
     */
    private fun mostrarTabuleiro() {
        println("\n  A B C D E F G H I J")  // Cabeçalho com letras das colunas
        
        for (i in 0..9) {  // Para cada linha
            print("${i+1} ")  // Número da linha (1 a 10)
            
            for (j in 0..9) {  // Para cada coluna
                when {
                    // Se acertou um navio aqui, mostra a letra do tipo de navio
                    acertos[i][j] -> {
                        when (tabuleiro[i][j]) {
                            1 -> print("P ")  // Porta-aviões atingido
                            2 -> print("C ")  // Cruzador atingido
                            3 -> print("R ")  // Rebocador atingido
                        }
                    }
                    // Se já jogou aqui mas errou, mostra água (~)
                    jogadas[i][j] -> print("~ ")
                    // Se ainda não explorou, mostra ponto (.)
                    else -> print(". ")
                }
            }
            println()  // Nova linha após cada fileira
        }
    }
    
    /**
     * Lê as coordenadas digitadas pelo jogador e converte para números
     * Valida se a entrada está no formato correto (ex: A1, B5, J10)
     * Retorna null se a entrada for inválida ou posição já jogada
     */
    private fun lerCoordenadas(): Pair<Int, Int>? {
        print("Digite as coordenadas (ex: A1): ")
        val input = readln().uppercase()  // Lê entrada e converte para maiúsculo
        
        // Verifica se tem pelo menos 2 caracteres
        if (input.length < 2) return null
        
        // Converte letra para número de coluna (A=0, B=1, etc.)
        val coluna = input[0] - 'A'
        
        // Converte o resto para número de linha e subtrai 1 (1=0, 2=1, etc.)
        val linha = input.substring(1).toIntOrNull()?.minus(1)
        
        // Valida se os números estão dentro do tabuleiro (0 a 9)
        if (linha == null || linha !in 0..9 || coluna !in 0..9) {
            println("Coordenadas inválidas!")
            return null
        }
        
        // Verifica se já jogou nesta posição
        if (jogadas[linha][coluna]) {
            println("Você já jogou nesta posição!")
            return null
        }
        
        return Pair(linha, coluna)
    }
    
    /**
     * Processa um tiro do jogador em uma posição específica
     * Verifica se acertou navio ou água e dá feedback apropriado
     */
    private fun jogar(linha: Int, coluna: Int) {
        jogadas[linha][coluna] = true  // Marca que já jogou nesta posição
        
        if (tabuleiro[linha][coluna] != 0) {
            // ACERTOU UM NAVIO!
            acertos[linha][coluna] = true  // Marca como acerto
            
            // Dá pontos e mensagem específica para cada tipo de navio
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
            // ERROU - ATINGIU ÁGUA
            // Calcula distância até o navio mais próximo e dá dica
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
    
    /**
     * Calcula a menor distância entre uma posição e qualquer navio não afundado
     * Usa a distância de Chebyshev (permite movimento diagonal)
     */
    private fun calcularDistancia(linha: Int, coluna: Int): Int {
        var menorDistancia = 10  // Começa com distância maior que o possível
        
        // Verifica todos os navios ainda não afundados
        for (i in 0..9) {
            for (j in 0..9) {
                // Se tem navio aqui e não foi atingido ainda
                if (tabuleiro[i][j] != 0 && !acertos[i][j]) {
                    // Calcula distância (maior diferença entre linha ou coluna)
                    val dist = max(abs(linha - i), abs(coluna - j))
                    if (dist < menorDistancia) {
                        menorDistancia = dist
                    }
                }
            }
        }
        
        return menorDistancia
    }
    
    /**
     * Converte o código de dica em texto explicativo para o jogador
     */
    private fun getDicaTexto(dica: String): String = when (dica) {
        "1" -> "Errou, mas está a 1 casa de distância"
        "2" -> "Errou, mas está a 2 casas de distância" 
        "3" -> "Errou, mas está a 3 casas de distância"
        else -> "Errou por muito, distância maior que 3"
    }
    
    /**
     * Verifica se todos os navios já foram afundados
     * Retorna true se não sobrou nenhum navio intacto
     */
    private fun todosAfundados(): Boolean {
        for (i in 0..9) {
            for (j in 0..9) {
                // Se encontrar qualquer navio que não foi atingido, ainda não acabou
                if (tabuleiro[i][j] != 0 && !acertos[i][j]) {
                    return false
                }
            }
        }
        return true  // Todos os navios foram afundados
    }
    
    /**
     * Exibe o resultado final do jogo e revela todo o mapa
     * Mostra estatísticas e permite ver onde estavam todos os navios
     */
    private fun fimDeJogo() {
        println("\n=== FIM DE JOGO ===")
        
        // Determina se ganhou ou perdeu
        if (todosAfundados()) {
            println("PARABÉNS! Você afundou toda a frota!")
        } else {
            println("Suas tentativas acabaram!")
        }
        
        println("Pontuação final: $pontos")
        
        // Mostra o mapa completo revelando todos os navios
        println("\n=== MAPA REVELADO ===")
        println("  A B C D E F G H I J")
        for (i in 0..9) {
            print("${i+1} ")
            for (j in 0..9) {
                when {
                    // Navio que foi atingido - letra maiúscula (representa VERMELHO)
                    tabuleiro[i][j] != 0 && acertos[i][j] -> {
                        when (tabuleiro[i][j]) {
                            1 -> print("P ")  // Porta-aviões abatido
                            2 -> print("C ")  // Cruzador abatido
                            3 -> print("R ")  // Rebocador abatido
                        }
                    }
                    // Navio que sobreviveu - letra minúscula (representa AZUL)
                    tabuleiro[i][j] != 0 -> {
                        when (tabuleiro[i][j]) {
                            1 -> print("p ")  // Porta-aviões intacto
                            2 -> print("c ")  // Cruzador intacto
                            3 -> print("r ")  // Rebocador intacto
                        }
                    }
                    // Tiro na água - símbolo ~ (representa VERDE)
                    jogadas[i][j] -> print("~ ")
                    // Área não explorada
                    else -> print(". ")
                }
            }
            println()
        }
        
        // Legenda explicando os símbolos
        println("\nLegenda:")
        println("P/C/R = Navios abatidos (VERMELHO)")
        println("p/c/r = Navios restantes (AZUL)") 
        println("~     = Tiros na água (VERDE)")
        println(".     = Não explorado")
    }
}