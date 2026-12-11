import kotlin.system.exitProcess

class ArchiveMenu(val archiveList: MutableList<Archive>) {
    fun show() {
        while (true) {
            val menu = Menu("===Выбор архива===")
            menu.addMenuItem("Создать архив", {
                addArchive(menu.createObject("архив"))
            })
            archiveList.forEach { archive ->
                menu.addMenuItem(name = archive.name, {
                    menu.isRunning = false
                    val noteMenu: NoteMenu = NoteMenu(archive)
                    noteMenu.show()
                })
            }
            menu.addMenuItem("Выход", {
                println("До свидания!")
                exitProcess(0)
            })
            menu.showMenu()
        }
    }
    fun addArchive(name: String){
        archiveList.add(Archive(name))
    }
}