// NICOLAS RAIAM MELO PEREIRA
fun main() {
    print("Digite uma string: ")
    val s = readln()

    print("Digite o caractere a ser substituído: ")
    val ch1 = readln()[0]

    print("Digite o novo caractere: ")
    val ch2 = readln()[0]

    val resultado = s.replace(ch1, ch2)
    println("Resultado: $resultado")
}
