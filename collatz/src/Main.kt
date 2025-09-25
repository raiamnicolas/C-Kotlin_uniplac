fun main() {
    print("Digite um número inicial: ")
    var x = readln().toInt()

    print("$x ")
    while (x != 1) {
        x = if (x % 2 == 0) x / 2 else 3 * x + 1
        print("-> $x ")
    }
}
//NICOLAS RAIAM MELO PEREIRA