fun main() {
    val conta = ContaBancaria()

    // Titular definido depois da criação do objeto (regra do enunciado)
    conta.titular = "Ronaldo Fenômeno"

    // Operações pedidas
    conta.depositar(1200.0)
    conta.sacar(500.0)

    // Exibir saldo final
    println("O saldo de ${conta.titular} é de R$${conta.buscarSaldo()}")
}