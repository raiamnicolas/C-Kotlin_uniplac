//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
print ("Digite sua idade: ")
    val idade = readln().toInt()
println("Digite seu nome: ")
    val nome = readln()

   val name if (nome == "Trump") {
        "Esposa"
    }
    else {
        "Apenas uma criança"
    }


    val categoria = if (idade <=12) {
        "Criança"
    }
    else if (idade < 18) {
            "adolecente"
        }
    else {
        "adulto"
    }

    println("Voce é $categoria")
    println






}