import java.util.Scanner

class Note(text: String) {
    val noteText: String = text
    val noteName: String = text.take(20)+"..."
    var goBack = false
    fun show(){
        println("Текст заметки:")
        println(noteText)
        println("")
        println("Для возврата в предыдущее меню нажмите 0")
        var scaner = Scanner(System.`in`)

        while (!goBack){
            var str: String = scaner.nextLine()
            if(str=="0") {
                goBack = true
            } else {
                println("Для возврата в предыдущее меню нажмите 0")
            }
        }
    }
}

