package com.example.retrhiltcompose.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.retrhiltcompose.domain.model.UserItemModel

@Composable
fun UserScreen(
    userViewModel: UserViewModel = hiltViewModel()
) {
    val userState by userViewModel.userUiState.collectAsStateWithLifecycle()
    val userStateDB by userViewModel.userUiStateDB.collectAsStateWithLifecycle()

    var isDialogOpen by remember {
        mutableStateOf(false)
    }
    var userName by remember { mutableStateOf<UserItemModel>(UserItemModel()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 15.dp, vertical = 50.dp),
        //   horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            // horizontalAlignment = Alignment.Start,
            //  verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "List From Network",
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Yellow,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            when (userState) {
                is UserUiState.Loading -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator()
                    }

                }

                is UserUiState.Empty -> {
                    Text("No data Found")
                }

                is UserUiState.Success<List<UserItemModel>> -> {
                    val users = (userState as UserUiState.Success<List<UserItemModel>>).data
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(15.dp)
                    ) {
                        items(users, { it.id }) { user ->
                            UserItem(user) {

                            }
                        }
                    }
                }

                is UserUiState.Error -> {
                    Text("Error occurred: ${(userState as UserUiState.Error).message}")

                }
            }
        }

        HorizontalDivider(
            //    modifier = Modifier.padding(horizontal = 16.dp), // Optional side margins
            thickness = 1.dp,
            color = Color.LightGray
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            //  horizontalAlignment = Alignment.Start,
            //  verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "List From Local",
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Yellow,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            when (userStateDB) {
                is UserUiState.Loading -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator()
                    }

                }

                is UserUiState.Empty -> {
                    Text("No data Found")
                }

                is UserUiState.Success<List<UserItemModel>> -> {
                    val users = (userStateDB as UserUiState.Success<List<UserItemModel>>).data
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(15.dp)
                    ) {
                        items(users, { it.id }) { user ->
                            UserItem(
                                user,
                                onClicked = {
                                    isDialogOpen = !isDialogOpen
                                    userName = user
                                }
                            )
                        }
                    }
                }

                is UserUiState.Error -> {
                    Text("Error occurred: ${(userState as UserUiState.Error).message}")

                }
            }
        }
    }

    if(isDialogOpen) {
        EditUserNameDialog(
            userName,
            onDismiss = {
                isDialogOpen = !isDialogOpen
            },
        ) {
            isDialogOpen = !isDialogOpen
            userName = it
            userViewModel.updateUserName(it)
        }
    }


}

@Composable
fun UserItem(user: UserItemModel, onClicked: () -> Unit) {
    Column(
        modifier = Modifier.clickable(enabled = true, onClick = {
            onClicked.invoke()
        })
    ) {
        Text(user.username, fontWeight = FontWeight.ExtraBold, fontSize = 25.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(user.phone, fontWeight = FontWeight.Bold)
    }

}

@Composable
fun EditUserNameDialog(
    draftText: UserItemModel,
    onDismiss: () -> Unit,
    onConfirm: (UserItemModel) -> Unit
) {
    var draftTextState by remember { mutableStateOf<UserItemModel>(draftText) }

    AlertDialog(
        title = {
            Text("Edit User")
        },
        text = {
            OutlinedTextField(
                value = draftTextState.username,
                onValueChange = {
                   draftTextState = draftTextState.copy(
                       username = it
                   )
                }
            )
        },
        onDismissRequest = {
            onDismiss()
        },
        confirmButton = {
            Text(text = "Confirm", modifier = Modifier.clickable { onConfirm(draftTextState) })
        },
        dismissButton = {
            Text(text = "Cancel", modifier = Modifier.clickable { onDismiss() })
        },
        )

}