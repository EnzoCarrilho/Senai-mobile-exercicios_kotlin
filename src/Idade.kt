fun main(){
    val idade = 13

    when {
        idade in 0 ..  11 -> println("Criança")
        idade in 12 .. 17 -> println("Adolescente")
        idade in 18 .. 59 -> println("Adulto")
        idade >= 60 -> println("Idoso")
        else -> println("Idade inválida")
    }
}