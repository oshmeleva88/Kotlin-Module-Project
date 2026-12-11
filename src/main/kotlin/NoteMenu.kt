class NoteMenu(val arcive: Archive) {
    fun show(){
        //println("Архив ${arcive.name}")
        var goBack = false
        while(!goBack){
            val menu = Menu("---Выбор заметки---")
            menu.addMenuItem("Создать замеку",{
                arcive.notes.add(Note(menu.createObject("заметка")))
            })

            arcive.notes.forEach { note ->
                menu.addMenuItem(name = note.noteName, {
                    note.show()
                    menu.isRunning = false
                })
            }

            menu.addMenuItem("Назад", {
                menu.isRunning = false
                goBack = true
            })
            menu.showMenu()
        }
    }
}