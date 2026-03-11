open class Provod_Bez_Obvodki(): Cabel("",0,0.0) {
    override fun Printinfo() {
        println("Тип: $type | Количество жил кабеля: $how_much | Диаметр: $diameter | Качество: ${Q}")
    }
    override fun CalculateQuality() {
        Q = how_much * diameter;
    }
}