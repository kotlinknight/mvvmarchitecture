package com.nutri.learningmvvmarchitecture.ui.keyvalue

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nutri.learningmvvmarchitecture.data.model.KeyValue
import com.nutri.learningmvvmarchitecture.ui.theme.LearningMvvmArchitectureTheme

@Composable
fun KeyValueListScreen(
    viewModel: KeyValueListViewModel,
    contentPadding: PaddingValues,
    onAddClick: () -> Unit,
    onEditClick: (String) -> Unit
) {
    val items by viewModel.items.collectAsState()

    KeyValueListContent(
        items = items,
        contentPadding = contentPadding,
        onAddClick = onAddClick,
        onEditClick = onEditClick,
        onDeleteClick = { viewModel.deleteByKey(it) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun KeyValueListContent(
    items: List<KeyValue>,
    contentPadding: PaddingValues,
    onAddClick: () -> Unit,
    onEditClick: (String) -> Unit,
    onDeleteClick: (String) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Room Key/Value", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        contentWindowInsets = WindowInsets.safeDrawing,
        floatingActionButton = {
            Box(modifier = Modifier.padding(contentPadding)) {
                ExtendedFloatingActionButton(
                    onClick = onAddClick,
                    icon = { Icon(Icons.Default.Add, contentDescription = "Add") },
                    text = { Text("Add") }
                )
            }
        }
    ) { innerPadding ->
        if (items.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(contentPadding)
            ) {
                Text(
                    text = "No items yet. Tap Add to insert a new key/value.",
                    modifier = Modifier.align(Alignment.Center),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(contentPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items, key = { it.key }) { item ->
                    KeyValueRow(
                        item = item,
                        onEditClick = { onEditClick(item.key) },
                        onDeleteClick = { onDeleteClick(item.key) }
                    )
                }
                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
    }
}

@Composable
private fun KeyValueRow(
    item: KeyValue,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.key,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.value,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = onEditClick) {
                Icon(Icons.Default.Edit, contentDescription = "Edit")
            }
            IconButton(onClick = onDeleteClick) {
                Icon(Icons.Default.Delete, contentDescription = "Delete")
            }
        }
    }
}

private val SampleKeyValueList = listOf(
    KeyValue("api_url", "https://api.example.com"),
    KeyValue("api_key", "sk_test_51Mz..."),
    KeyValue("theme", "dark"),
    KeyValue("notifications_enabled", "true")
)

@Preview(showBackground = true)
@Composable
private fun KeyValueListScreenPreview() {
    LearningMvvmArchitectureTheme {
        KeyValueListContent(
            items = SampleKeyValueList,
            contentPadding = PaddingValues(0.dp),
            onAddClick = {},
            onEditClick = {},
            onDeleteClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun KeyValueListScreenEmptyPreview() {
    LearningMvvmArchitectureTheme {
        KeyValueListContent(
            items = emptyList(),
            contentPadding = PaddingValues(0.dp),
            onAddClick = {},
            onEditClick = {},
            onDeleteClick = {}
        )
    }
}

