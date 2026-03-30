import kotlin.random.Random

class Pista(
    val carros: MutableList<Carro>,
    val voltas: Int,
    val clima: String
) {

    // Função que calcula o resultado da corrida
    fun iniciarCorrida(): List<Pair<Carro, Int>> {

        val resultados = mutableListOf<Pair<Carro, Int>>()

        for (carro in carros) {

            var desempenho =
                carro.velocidade +
                        carro.aceleracao +
                        carro.freio +
                        carro.resistencia +
                        carro.piloto.habilidade

            // Influência do clima
            if (clima == "chuva") {
                desempenho -= 10
            }

            // Variação aleatória
            desempenho += Random.nextInt(-30, 31)

            resultados.add(Pair(carro, desempenho))
        }

        return resultados.sortedByDescending { it.second }
    }
}