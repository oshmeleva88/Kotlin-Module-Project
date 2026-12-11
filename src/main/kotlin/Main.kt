fun main(args: Array<String>) {
    println("Hello World!")
    val archiveList: MutableList<Archive> = mutableListOf()
    val menu: ArchiveMenu = ArchiveMenu(archiveList)
    menu.show()

}