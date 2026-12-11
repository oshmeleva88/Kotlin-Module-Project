import java.util.Scanner

class Menu(val title: String) {
    val menuItems = mutableListOf<Pair<String, () -> Unit>>()
    var isRunning: Boolean = true

    var scaner = Scanner(System.`in`)

    fun addMenuItem(name: String, action: () -> Unit) {
        menuItems.add(name to action)
    }

    fun showMenu() {
        while (isRunning) {
            println("$title")
            menuItems.forEachIndexed { index, pair -> println("$index.${pair.first}") }
            println("Выберите пункт меню: ")
            val str: String = scaner.nextLine()
            if (str.toIntOrNull() == null) {
                println("Некорректный ввод")
            } else {
                val inputNum = str.toInt()
                if (inputNum !in (0 until menuItems.size)) {
                    println("Неизвестная команда")
                } else {
                    menuItems[inputNum].second()
                }
            }
        }
    }

    fun checkUserInput(): String {
        val str: String = scaner.nextLine()
        if(str.trim().isEmpty()){
            println("Значение не может быть пустым!")
            return  ""
        }else{
            return str
        }
    }

    fun createObject(objectType: String) : String{
        var itemName: String
        itemName = ""
        while (itemName == "") {
            when(objectType){
                "архив"->{ println("Введите название архива:")}
                "заметка"->{ println("Заметка:")}
            }

            itemName = checkUserInput()
        }
        isRunning = false
        return  itemName
    }
}


