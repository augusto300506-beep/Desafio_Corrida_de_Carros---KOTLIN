data class Carro(
    val velocidade: Int,
    val aceleracao: Int,
    val freio: Int,
    val tanque: Int,
    val consumo: Int,
    val resistencia: Int,
    val piloto: Piloto // Cada carro tem um piloto
)