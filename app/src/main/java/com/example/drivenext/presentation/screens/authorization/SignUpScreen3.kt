package com.example.drivenext.presentation.screens.authorization

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.drivenext.R
import com.example.drivenext.ui.theme.*
import com.example.drivenext.ui.theme.purple

@Composable
fun SignUpScreen3(
    navigateToCongratsScreen: () -> Unit,
    navigateBack: () -> Unit,
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(white),
        contentAlignment = Alignment.Center
    ) {
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp).padding(top = 16.dp, bottom = 32.dp)
                .systemBarsPadding()
        ) {
            // title + avatar + form
            Column (
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                // title
                Box (
                    contentAlignment = Alignment.CenterStart,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Image (
                        painter = painterResource(id = R.drawable.left_arrow),
                        contentDescription = "Left arrow",
                        modifier = Modifier.size(20.dp).clickable {navigateBack()}
                    )

                    Text (
                        text = stringResource(R.string.reg_title),
                        style = MaterialTheme.typography.bodyLarge,
                        fontSize = 24.sp,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                // avatar + form
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // profile photo + text
                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // profile photo
                        Box {
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .clip(CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.pfp),
                                    contentDescription = "Profile photo",
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape)
                                )
                            }
                            Image(
                                painter = painterResource(id = R.drawable.add_pfp),
                                contentDescription = "Add photo",
                                modifier = Modifier
                                    .size(20.dp)
                                    .align(Alignment.TopEnd)
                                    .offset(y = 75.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        Text(
                            text = stringResource(R.string.photo_desc),
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // form
                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // dl num
                        Column {
                            Text(
                                text = stringResource(R.string.dl_num)
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            OutlinedTextField(
                                value = TextFieldValue(""),
                                onValueChange = { },
                                placeholder = { Text("0000000000",
                                    color = Color.Gray,
                                    modifier = Modifier.fillMaxWidth()) },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // date
                        Column {
                            Text(
                                text = stringResource(R.string.datev_title)
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            OutlinedTextField(
                                value = TextFieldValue(""),
                                onValueChange = { },
                                placeholder = { Text("DD/MM/YYYY",
                                    color = Color.Gray,
                                    modifier = Modifier.fillMaxWidth()) },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                leadingIcon = {
                                    Image(
                                        painter = painterResource(id = R.drawable.calendar),
                                        contentDescription = "Calendar icon",
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // photo
                        Column (
                            horizontalAlignment = Alignment.Start,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = stringResource(R.string.dl_upload),
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Row (
                                verticalAlignment = Alignment.CenterVertically,
                            )
                            {
                                Image(
                                    painter = painterResource(id = R.drawable.upload),
                                    contentDescription = "Upload icon",
                                    modifier = Modifier.size(50.dp)
                                )

                                Spacer(modifier = Modifier.width(16.dp))

                                Text(
                                    text = stringResource(R.string.upload)
                                )
                            }

                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // passport
                        Column (
                            horizontalAlignment = Alignment.Start,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = stringResource(R.string.passp_upload),
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Row (
                                verticalAlignment = Alignment.CenterVertically,
                            )
                            {
                                Image(
                                    painter = painterResource(id = R.drawable.upload),
                                    contentDescription = "Upload icon",
                                    modifier = Modifier.size(50.dp)
                                )

                                Spacer(modifier = Modifier.width(16.dp))

                                Text(
                                    text = stringResource(R.string.upload)
                                )
                            }

                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            TextButton(
                onClick = {navigateToCongratsScreen()},
                modifier = Modifier
                    .size(width = 350.dp, height = 50.dp)
                    .background(
                        color = purple, shape = RoundedCornerShape(8.dp)
                    ),
            ) {
                Text(
                    text = stringResource(R.string.cont),
                    color = white,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignUpScreen3Preview() {
    SignUpScreen3(
        navigateToCongratsScreen = {},
        navigateBack = {},
    )
}