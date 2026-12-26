package com.arabicengineer.starter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    TaskScreen()
                }
            }
        }
    }
}

@androidx.compose.runtime.Composable
private fun TaskScreen() {
    val tasks = remember { mutableStateListOf<TaskItem>() }
    var title by remember { mutableStateOf("") }
    var nextId by remember { mutableStateOf(1L) }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("مساحة مهامي", style = MaterialTheme.typography.headlineMedium)
        Text("تطبيق Android أصلي باستخدام Kotlin وJetpack Compose", style = MaterialTheme.typography.bodyMedium)
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                modifier = Modifier.weight(1f),
                label = { Text("مهمة جديدة") },
                singleLine = true
            )
            Button(onClick = {
                val cleanTitle = title.trim()
                if (cleanTitle.isNotEmpty()) {
                    val updated = TaskOperations.add(tasks.toList(), cleanTitle, nextId)
                    tasks.clear()
                    tasks.addAll(updated)
                    nextId += 1
                }
                title = ""
            }) { Text("إضافة") }
        }
        Text("المهام المتبقية: " + tasks.count { !it.completed }, style = MaterialTheme.typography.titleMedium)
        if (tasks.isEmpty()) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Text("لا توجد مهام بعد. أضف مهمتك الأولى.", modifier = Modifier.padding(18.dp))
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(tasks, key = { it.id }) { task ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = task.completed,
                                onCheckedChange = {
                                    val updated = TaskOperations.toggle(tasks.toList(), task.id)
                                    tasks.clear()
                                    tasks.addAll(updated)
                                }
                            )
                            Text(
                                task.title,
                                modifier = Modifier.weight(1f),
                                textDecoration = if (task.completed) TextDecoration.LineThrough else TextDecoration.None
                            )
                            Button(onClick = {
                                val updated = TaskOperations.remove(tasks.toList(), task.id)
                                tasks.clear()
                                tasks.addAll(updated)
                            }) { Text("حذف") }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(2.dp))
        Text("نسخة اختبار أصلية: Kotlin · Compose · Gradle", style = MaterialTheme.typography.labelSmall)
    }
}