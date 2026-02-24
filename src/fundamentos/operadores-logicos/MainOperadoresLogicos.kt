fun main() {

    println("=== Desafio: Operadores Lógicos (com entrada do usuário) ===")

    // 1) Comparar igualdade de duas Strings
    print("1) Digite a primeira string: ")
    val stringA = readln()

    print("   Digite a segunda string: ")
    val stringB = readln()

    println("   A string A é igual à string B? ${stringA == stringB}")
    println()

    // 2) Verificar se pode dirigir (>= 18)
    print("2) Digite sua idade: ")
    val idade = readln().toIntOrNull()

    if (idade == null) {
        println("   Erro: idade inválida (digite um número inteiro). Encerrando.")
        return
    }

    val podeDirigir = idade >= 18
    println("   Pode dirigir? $podeDirigir")
    println()

    // 3) Inverter a lógica: NÃO pode dirigir
    println("3) NÃO pode dirigir? ${!podeDirigir}")
    println()

    // 4) É motorista OU tem 17 anos ou mais
    print("4) Você é motorista? (S/N): ")
    val respostaMotorista = readln().trim().uppercase()
    val ehMotorista = respostaMotorista == "S"

    println("   É motorista OU tem 17+? ${ehMotorista || idade >= 17}")
    println()

    // 5) É motorista E tem mais de 30 anos
    println("5) É motorista E tem mais de 30? ${ehMotorista && idade > 30}")
    println()

    // 6) Desconto para iMac com preço >= 10.000
    print("6) Digite o nome do produto: ")
    val produto = readln().trim()

    print("   Digite o preço do produto: ")
    val preco = readln().toDoubleOrNull()

    if (preco == null) {
        println("   Erro: preço inválido (digite um número). Encerrando.")
        return
    }

    if (produto == "iMac" && preco >= 10000.0) {
        val total = preco * 0.88 // 12% de desconto
        println("   Desconto aplicado de 12%. Total a pagar: R$ %.2f".format(total))
    } else {
        println("   Sem desconto aplicado.")
    }
    println()

    // Desafio When: dia útil ou fim de semana
    print("When) Digite o dia (SEG, TER, QUA, QUI, SEX, SAB, DOM): ")
    val dia = readln().trim().uppercase()

    val tipoDia = when (dia) {
        "SAB", "DOM" -> "Fim de semana"
        "SEG", "TER", "QUA", "QUI", "SEX" -> "Dia útil"
        else -> "Erro: dia inválido"
    }

    println("   Dia informado: $dia -> $tipoDia")
}