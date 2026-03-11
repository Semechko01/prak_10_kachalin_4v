

fun main()
{
    try{
        var cable = Array(3) { i -> Provod_Bez_Obvodki() }
        for (i in 0..2) {
            println("_________________Информация Новых проводов______________")
            print("Какой тип у проводов: ")
            cable[i].type = readln()
            print("Сколько проводов: ")
            var ss6 = readln().toInt()
            if (ss6 >= 0) {
                cable[i].how_much = ss6
            } else {
                print("Нельзя писать минусовое число")
                return
            }
            print("Какой диаметр у проводов: ")
            var ss5 = readln().toDouble()
            if (ss5 >= 0 && ss5 < 1000)
                cable[i].diameter = ss5
            else {
                print("Нельзя писать минусовое число")
                return
            }
            cable[i].CalculateQuality()
            cable[i].Printinfo()
        }
        var P_cable = Array(3) { z -> Provod_S_Obvodkoy() }
        for (z in 0..2) {
            println("_________________Информация Новых проводов______________")
            print("Введите есть ли у провода обводка(Да/Нет): ")
            var dd = readln()
            if(dd == "Да")
                P_cable[z].P = true
            else if(dd == "Нет")
                P_cable[z].P = false
            else
            {
                println("Такого ответа нету")
                return;
            }
            print("Какой тип у проводов: ")
            P_cable[z].type = readln()
            print("Сколько проводов: ")
            var ss6 = readln().toInt()
            if (ss6 >= 0) {
                P_cable[z].how_much = ss6
            } else {
                print("Нельзя писать минусовое число")
                return
            }
            print("Какой диаметр у проводов: ")
            var ss5 = readln().toDouble()
            if (ss5 >= 0 && ss5 < 1000)
                P_cable[z].diameter = ss5
            else {
                print("Нельзя писать минусовое число")
                return
            }
            P_cable[z].CalculateQuality()
            P_cable[z].Printinfo()
        }
        var V_cable = Array(3) { z -> Prostie_Provoda() }
        for (z in 0..2) {
            println("_________________Информация Новых проводов______________")
            print("Введите есть ли у провода обводка(Да/Нет): ")
            var dd = readln()
            if(dd == "Да")
                V_cable[z].obrodka2 = true
            else if(dd == "Нет")
                V_cable[z].obrodka2 = false
            else
            {
                println("Такого ответа нету")
                return;
            }
            print("Какой тип у проводов: ")
            V_cable[z].type = readln()
            print("Сколько проводов: ")
            var ss6 = readln().toInt()
            if (ss6 >= 0) {
                V_cable[z].how_much = ss6
            } else {
                print("Нельзя писать минусовое число")
                return
            }
            print("Какой диаметр у проводов: ")
            var ss5 = readln().toDouble()
            if (ss5 >= 0 && ss5 < 1000)
                V_cable[z].diameter = ss5
            else {
                print("Нельзя писать минусовое число")
                return
            }
            V_cable[z].CalculateQuality()
            V_cable[z].Printinfo()
        }
    }
    catch(e:NumberFormatException)
    {
        print("Не тот тип данных");
    }
}