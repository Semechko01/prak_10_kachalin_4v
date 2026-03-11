class Prostie_Provoda : Calcularot_Kachestva {
    override var Q = 0.0
    var obrodka2 = false;
    var type = ""
    var diameter = 0.0
    var how_much = 0
    override fun CalculateQuality() {
        Q = diameter * how_much
        if(obrodka2 == true)
            Q = Q * 2
        else
            Q = Q * 0.7
    }
    open fun Printinfo() {
        print("Тип: $type | Количество жил кабеля: $how_much | Диаметр: $diameter | Качество c оплеткой: $Q")
    }
}