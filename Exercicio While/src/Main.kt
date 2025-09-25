//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    var soma = 0
    var numero: Int
    while (true) {
        print("Digite um numero: ")
        numero = readLine()!!.toInt()
        if (numero == 0) {
            break
        }
        if(numero % 2 != 0) {
            soma += numero
        }
    }

    println("A soma dos numeros impares digitados é $soma")
}