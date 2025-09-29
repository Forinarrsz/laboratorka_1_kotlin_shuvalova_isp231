const val pi = 3.1415
fun main(){
    println("hello world")
    println("today is funny")

    val city = "Moscow"
    var temp = 20
    temp += 5
    println(pi)

    val count: Int = 2
    println(count)

    val game = "dota 2"
    val year = 2005
    val msg = "$game - пользовательская карта для warcraft III, разрабатываемая с $year года"
    println(msg)

    val name = "alina" //строковая переменная "имя"
    val age = 18 // целочисленная переменная - возраст
    println("hello") //вывод в консоль "привет"
    println("my name is $name") //вывод в косоль форматированной строки с переменной name
    println("my age is $age") // вывод в косоль форматированной строки с переменной age

    val a = 10 //неизменяемая переменная хранящая в себе целое число
    val b = 15 //неизменяемая переменная хранящая в себе целое число
    val c = a+b+8 //переменная содержащая в себе сумму переменных a b и цифры 8
    val str = c.toString() //спреобразование переменной c (целое число) в строку
    println(str) //вывод строки в консоль
    val numlist = arrayOf(1,2,3) //неизменяемая переменная -- массив чисел
    var x =0 // целочисленная переменная
    while (x < 3) //цикл, который выполняется до тех пор, пока условие истинно
        {
        println("item $x is ${numlist[x]}") // выводит строку с номером элемента x и значением из массива numlist по индексу x
        x = x+1} // увеличивает значение x на 1, чтобы в итоге цикл завершился
    val num: Double = 12.7
    val integernum: Int = num.toInt()
    println(integernum)

    val q: Int = 7
    val r: Double = 3.5
    val m: Int = r.toInt()
    println(q+r)
    println(q/r)





}

