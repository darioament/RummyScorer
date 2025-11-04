package com.rummyscorer.ui.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rummyscorer.ui.components.AddButton
import com.rummyscorer.ui.components.TopContent
@Composable
fun MainScreen() {
    Column() {
        TopContent()
        Spacer(modifier = Modifier.height(25.dp))
        AddButton(0, {}, Modifier)
    }
}
