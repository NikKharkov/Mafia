package com.example.mafia.ui.screens.menu.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mafia.ui.shared.MyButton
import com.example.mafia.ui.shared.MyTextField
import com.example.mafia.ui.shared.TopBarWithBack
import com.example.mafia.ui.theme.Dark
import com.example.mafia.ui.theme.Gold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddFriendDialog(
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit,
    onSendClick: (String) -> Unit
) {
    var playerName by remember { mutableStateOf("") }

    BasicAlertDialog(onDismissRequest = onDismiss) {
        Column(
            modifier = modifier
                .background(
                    color = Dark,
                    shape = RoundedCornerShape(12.dp)
                )
                .border(
                    width = 2.dp,
                    color = Gold,
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            TopBarWithBack(
                onCloseClick = onDismiss,
                label = "Add Friend"
            )

            MyTextField(
                value = playerName,
                onValueChange = { playerName = it },
                placeHolderText = "Who's your accomplice?",
                modifier = Modifier.fillMaxWidth()
            )

            MyButton(
                text = "Send",
                onClick =  { onSendClick(playerName) },
                enabled = playerName.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
            )
        }
    }
}