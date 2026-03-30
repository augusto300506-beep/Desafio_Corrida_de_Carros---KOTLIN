fun main() {

    // Criando pilotos
    val p1 = Piloto("Ayrton", 30, 95)
    val p2 = Piloto("Lewis", 35, 90)
    val p3 = Piloto("Max", 25, 92)

    // Criando carros
    val c1 = Carro(200, 80, 70, 100, 10, 85, p1)
    val c2 = Carro(195, 85, 75, 100, 12, 80, p2)
    val c3 = Carro(210, 78, 68, 100, 11, 88, p3)

    // Lista de carros
    val listaCarros = mutableListOf(c1, c2, c3)

    // Criando pista
    val pista = Pista(listaCarros, voltas = 5, clima = "sol")

    println("LARGADA AUTORIZADA")
    Thread.sleep(1000)

    // Narração das voltas
    for (volta in 1..pista.voltas) {
        println("Volta $volta...")

        if (volta == 2) println("Ultrapassagem acontecendo")
        if (volta == 3) println("O carro derrapou na pista")
        if (volta == 4) println("Últimas voltas decisivas")

        Thread.sleep(800)
    }

    println("FIM DA CORRIDA")
    Thread.sleep(1000)

    // Calcula resultado
    val resultado = pista.iniciarCorrida()

    println("RESULTADO FINAL:")

    // Placar com delay
    for ((posicao, item) in resultado.withIndex()) {
        val carro = item.first
        val pontos = item.second

        Thread.sleep(500)
        println("${posicao + 1}º lugar: ${carro.piloto.nome} - Pontuação: $pontos")
    }
}