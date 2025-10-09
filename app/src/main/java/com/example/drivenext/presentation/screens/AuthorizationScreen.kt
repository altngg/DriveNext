package com.example.drivenext.presentation.screens

import androidx.compose.foundation.Image
import com.example.drivenext.R
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.drivenext.ui.theme.gray
import com.example.drivenext.ui.theme.purple
import com.example.drivenext.ui.theme.white


@Composable
fun AuthorizationScreen(
    navigateToLogIn: () -> Unit,
    navigateToSignUp: () -> Unit,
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
                .padding(horizontal = 20.dp)
                .systemBarsPadding()
        ){
            Text(
                text = stringResource(R.string.app_name),
                color = purple,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.slogan),
                color = purple,
                fontSize = 16.sp,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth(),
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(110.dp))

            Image(
                painter = painterResource(id = R.drawable.ic_logo),
                contentDescription = "DriveNext Logo",
                modifier = Modifier.size(350.dp)
            )
            Spacer(modifier = Modifier.height(50.dp))

            Column {
                //login
                TextButton(
                    onClick = { navigateToLogIn() },
                    modifier = Modifier
                        .size(width = 350.dp, height = 50.dp)
                        .background(
                            color = purple, shape = RoundedCornerShape(8.dp)
                    ),
                ){
                    Text(
                        text = stringResource(R.string.sign_in),
                        color = white,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                    )
                }
                Spacer(modifier = Modifier.height(15.dp))

                //registration
                TextButton(
                    onClick = { navigateToSignUp() },
                    modifier = Modifier
                        .size(width = 350.dp, height = 50.dp)
                        .background(
                            color = white, shape = RoundedCornerShape(8.dp)
                        )
                        .border(1.dp, gray, shape = RoundedCornerShape(8.dp))
                ) {
                    Text(
                        text = stringResource(R.string.sign_up),
                        color = purple,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                    )
                }

            }
        }
    }

}
@Preview(showBackground = true)
@Composable
fun AuthorizationScreenPreview () {
    AuthorizationScreen(
        navigateToLogIn = {},
        navigateToSignUp = {},
    )
}