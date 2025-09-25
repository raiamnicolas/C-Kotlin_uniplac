//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    print("Digite o salário atual: R$ ")
    val salario = readln().toDouble()

    print("Digite o código do cargo (1-Gerente, 2-Engenheiro, 3-Técnico, 4-Supervisor): ")
    val codigoCargo = readln().toInt()

    val percentual = when (codigoCargo) {
        1 -> 0.10
        2 -> 0.20
        3 -> 0.30
        4 -> 0.10
        else -> 0.40
    }

    val novoSalario = salario * (1 + percentual)
    val diferenca = novoSalario - salario

    println("\n--- Resultado ---")
    println("Salário antigo: R$ %.2f".format(salario))
    println("Novo salário: R$ %.2f".format(novoSalario))
    println("Diferença: R$ %.2f".format(diferenca))
}

//NICOLAS RAIAM MELO PEREIRA