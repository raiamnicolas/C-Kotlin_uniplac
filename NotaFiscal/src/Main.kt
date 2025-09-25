//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    print ("Digite o valor da nota fiscal: " )

    val valorNota = readln().toDouble()

    val percentual = when {
        valorNota <= 999.99 -> 0.02
        valorNota <= 2999.99 -> 0.025
        valorNota <= 6999.99 -> 0.028
        else -> 0.03
    }
    val imposto = valorNota * percentual
    val percentualFormatado = percentual * 100

    println("\nResumo da Nota Fiscal:")
    println("Valor da nota fiscal: R$ %.2f".format(valorNota))
    println("Percentual de imposto aplicado: %.1f%%".format(percentualFormatado))
    println("Valor do imposto: R$ %.2f".format(imposto))

}