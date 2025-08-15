data class Task(var title: String, var isDone: Boolean = false)


fun main() {
    val taskList = mutableListOf<Task>()
    var running = true

    while (running) {
        println(
            """
      =====================================
               To-Do-List-Manger
      =====================================
          1.add task
          2.view task
          3.mark task as done
          4.delete task
          5.exit
        """.trimIndent()
        )

        println("enter your choice:")
        when (readln().toIntOrNull()) {
            1 -> {
                println("enter task title")
                val title = readLine()?.trim()
                if (!title.isNullOrBlank()) {
                    taskList.add(Task(title))
                    println("\n task added! \n")
                } else {
                    println("choose from 1 to 5")
                }

            }

            2 -> {
                println("\n your tasks:")
                if (taskList.isEmpty()) {
                    println("your tasks list is empty")
                } else {
                    taskList.forEachIndexed { i, task ->
                        val status = if (task.isDone) "✅" else "❌"
                        println("$i $status ${task.title}")
                    }
                    println()
                }
            }

            3 -> {
                println("\n enter task number to mark it as done:")
                taskList.forEachIndexed { i, task ->
                    println("$i ${task.title}")
                }
                val index = readln()?.toIntOrNull()
                if (index != null && index in taskList.indices) {
                    taskList[index].isDone = true
                    println("task \" ${taskList[index].title}\" marked as done ✅\n")
                } else {
                    println("enter a valid task number")
                }

            }

            4 -> {
                println("enter the task number to be deleted")
                val index = readln()?.toIntOrNull()
                if (index != null && index in taskList.indices) {
                    val removed = taskList.removeAt(index)
                    println("task \" ${removed.title}\" deleted.\n")
                } else {
                    println("enter correct task number to delete the task")
                }

            }

            5 -> {
                println("\n \"sayonara\" 👋\n ")
                running = false
            }

            else -> println("\ninvalid choice. please try again")
        }
        println("--------------------------------------")
    }
}