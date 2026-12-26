package com.arabicengineer.starter

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskItemTest {
    @Test fun addTrimsTitleAndIgnoresBlankInput() {
        val tasks = TaskOperations.add(emptyList(), "  قراءة كتاب  ", 1L)
        assertEquals("قراءة كتاب", tasks.single().title)
        assertTrue(TaskOperations.add(tasks, "   ", 2L) === tasks)
    }

    @Test fun toggleChangesOnlySelectedTask() {
        val tasks = listOf(TaskItem(1, "الأولى"), TaskItem(2, "الثانية"))
        val changed = TaskOperations.toggle(tasks, 2L)
        assertFalse(changed[0].completed)
        assertTrue(changed[1].completed)
    }

    @Test fun removeDeletesSelectedTask() {
        val tasks = listOf(TaskItem(1, "الأولى"), TaskItem(2, "الثانية"))
        assertEquals(listOf(TaskItem(2, "الثانية")), TaskOperations.remove(tasks, 1L))
    }
}