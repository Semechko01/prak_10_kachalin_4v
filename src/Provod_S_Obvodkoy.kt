class Provod_S_Obvodkoy(): Provod_Bez_Obvodki() {
    var P = false;
    var Qp = 0.0
    override fun CalculateQuality(){
        Q = how_much * diameter
        if(P == true)
        {
            Qp = 2 * Q
        }
        else
        {
            Qp = 0.7 * Q
        }
    }
    override fun Printinfo() {
        print("Тип: $type | Количество жил кабеля: $how_much | Диаметр: $diameter | Качество c оплеткой: $Qp")
    }
}