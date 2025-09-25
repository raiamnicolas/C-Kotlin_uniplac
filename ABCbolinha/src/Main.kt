/**
 * Aluno: [Nicolas Raiam]
 */
fun main() {
    print("Nome do funcionário: ")
    val nome = readln()
    print("Salário atual: ")
    val salarioAtual = readln().toDouble()

    val novoSalario = salarioAtual * 1.25

    println("$nome, seu novo salário será R$ %.2f".format(novoSalario))
}
