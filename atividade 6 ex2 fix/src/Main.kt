// NICOLAS RAIAM MELO PEREIRA
fun main() {
    print("Digite uma string: ")
    val texto = readln()

    print("Digite a letra a ser contada: ")
    val letra = readln()[0]

    var contador = 0
    for (c in texto) {
        if (c == letra) contador++
    }

    println("A letra '$letra' aparece $contador vez(es) na string.")
}
