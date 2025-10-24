package com.rudra.netvisionisp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rudra.netvisionisp.data.model.Router

@Composable
fun RoutersScreen(routers: List<Router>, onRemoveRouter: (Router) -> Unit) {
    LazyColumn(modifier = Modifier.padding(16.dp)) {
        items(routers) { router ->
            RouterItem(router, onRemoveRouter)
        }
    }
}

@Composable
fun RouterItem(router: Router, onRemoveRouter: (Router) -> Unit) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 4.dp)) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = router.name)
                Text(text = router.model)
            }
            Text(text = router.status)
            Button(onClick = { onRemoveRouter(router) }) {
                Icon(Icons.Default.Delete, contentDescription = "Remove Router")
            }
        }
    }
}
