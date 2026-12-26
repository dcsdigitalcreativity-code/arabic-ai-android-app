package com.arabicengineer.starter

data class TaskItem(
    val id: Long,
    val title: String,
    val completed: Boolean = false
)

object TaskOperations {
    fun add(items: List<TaskItem>, title: String, id: Long): List<TaskItem> {
        val clean = title.trim()
        if (clean.isEmpty()) return items
        return listOf(TaskItem(id = id, title = clean)) + items
    }

    fun toggle(items: List<TaskItem>, id: Long): List<TaskItem> =
        items.map { if (it.id == id) it.copy(completed = !it.completed) else it }

    fun remove(items: List<TaskItem>, id: Long): List<TaskItem> =
        items.filterNot { it.id == id }
}