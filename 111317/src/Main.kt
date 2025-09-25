//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    for (i in 1..1_000_000) {
        if (i % 11 == 0 && i % 13 == 0 && i % 17 == 0) {
            println("O primeiro número divisível por 11, 13 e 17 é: $i")
            break
        }
    }
}
//NICOLAS RAIAM MELO PEREIRA