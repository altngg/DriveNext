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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.example.drivenext.R
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.drivenext.ui.theme.gray
import com.example.drivenext.ui.theme.purple
import com.example.drivenext.ui.theme.white

@Composable
fun SignUpScreen1(
    navigateToSignUp2: () -> Unit,
    navigateBack: () -> Unit,
){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(white),
        contentAlignment = Alignment.Center
    ){
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp).padding(top = 16.dp, bottom = 32.dp)
                .systemBarsPadding()
        ){
            //title + form
            Column (
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
            ){
                Box(
                    contentAlignment = Alignment.CenterStart,
                    modifier = Modifier
                        .fillMaxWidth()
                ){
                    Image(
                        painter = painterResource(id = R.drawable.left_arrow),
                        contentDescription = "Left arrow",
                        modifier = Modifier.size(20.dp).clickable(onClick = {navigateBack()})
                    )

                    Text(
                        text = stringResource(R.string.reg_title),
                        style = MaterialTheme.typography.bodyLarge,
                        fontSize = 24.sp,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(100.dp))

                Column (
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ){
                    //mail
                    Column {
                        Text(
                            text = stringResource(R.string.mail)
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        OutlinedTextField(
                            value = stringResource(R.string.mail_sign),
                            onValueChange = { },
                            placeholder = { Text(text = stringResource(id = R.string.mail_sign), color = Color.Gray) },
                            modifier = Modifier.fillMaxWidth().height(45.dp),
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    //pass
                    Column {
                        Text(
                            text = stringResource(R.string.signup_pass_title1)
                        )
                        Spacer(modifier = Modifier.height(4.dp))

                        OutlinedTextField(
                            value = stringResource(R.string.password_sign),
                            onValueChange = { },
                            placeholder = {Text(text = stringResource(R.string.password_sign), color = Color.Gray)},
                            modifier = Modifier.fillMaxWidth().height(45.dp),
                            trailingIcon = {
                                Image(
                                    painter = painterResource(R.drawable.visible),
                                    contentDescription = "Visible icon",
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    //repeat pass
                    Column {
                        Text(
                            text = stringResource(R.string.signup_pass_title2)
                        )
                        Spacer(modifier = Modifier.height(4.dp))

                        OutlinedTextField(
                            value = stringResource(R.string.password_sign),
                            onValueChange = { },
                            placeholder = {Text(text = stringResource(R.string.password_sign), color = Color.Gray)},
                            modifier = Modifier.fillMaxWidth().height(45.dp),
                            trailingIcon = {
                                Image(
                                    painter = painterResource(R.drawable.visible),
                                    contentDescription = "Visible icon",
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    Row (
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.height(40.dp)
                    ){
                        Checkbox(
                            checked = false,
                            onCheckedChange = { },
                            modifier = Modifier.size(20.dp),
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = stringResource(R.string.terms_agreement),
                            style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 14.sp),
                            fontSize = 12.sp,
                        )
                    }

                }
            }

            Spacer(modifier = Modifier.weight(1f))

            TextButton(
                onClick = { navigateToSignUp2() },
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
fun SignUpScreen1Preview() {
    SignUpScreen1(
        navigateToSignUp2 = {},
        navigateBack = {},
    )
}
