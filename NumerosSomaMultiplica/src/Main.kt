/**
 * Aluno: [Nicolas Raiam]
 */
fun main() {
    print("Digite o primeiro número (float): ")
    val n1 = readln().toFloat()
    print("Digite o segundo número (float): ")
    val n2 = readln().toFloat()

    val soma = n1 + n2
    val resultado = soma * n1

    println("O primeiro número lido foi $n1, o segundo número lido foi $n2. O resultado final é: $resultado")
}
