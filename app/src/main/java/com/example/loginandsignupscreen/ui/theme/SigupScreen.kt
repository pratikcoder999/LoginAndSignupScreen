package com.example.loginandsignupscreen.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun SignupScreen() {

    val darkBlue = Color(0xFF0B2545)
    val lightBlue = Color(0xFF03A9F4)

    var EmailAddress by remember{ mutableStateOf("") }
    var Password by remember{ mutableStateOf("") }
    var Name by remember{ mutableStateOf("") }
    var Phone by remember{ mutableStateOf("") }
    var DOB by remember{ mutableStateOf("") }
    var ConfirmPassword by remember{ mutableStateOf("") }


    Box(
        modifier = Modifier.fillMaxSize().background(color = darkBlue)
    ) {

        Column{

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, top = 56.dp)
        )

        {
            IconButton(
                onClick = { /*TODO*/ },
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = lightBlue,
                    contentColor = Color.White
                )
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Re-log_in",
                )
            }

            Spacer(modifier = Modifier.width(30.dp))

            Text(
                text = "Create Account",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
        }

            Spacer(modifier = Modifier.width(100.dp))

            Column(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 36.dp, topEnd = 36.dp))
                .background(color = Color.White)
                .padding(24.dp)
            ) {

                Spacer(modifier = Modifier.width(100.dp))

                //Name
                Text(
                    text = "Name",
                    color = Color.Gray,
                    fontSize = 20.sp
                )
                TextField(
                    value = Name,
                    onValueChange = { Name = it },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = lightBlue,
                        unfocusedIndicatorColor = lightBlue,
                        cursorColor = lightBlue,
                    ),
                    textStyle = LocalTextStyle.current.copy(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    singleLine = true,
                )

                Spacer(modifier = Modifier.height(10.dp))

            //Email Address
            Text(
                text = "Email Address",
                color = Color.Gray,
                fontSize = 20.sp
            )
            TextField(
                value = EmailAddress,
                onValueChange = { EmailAddress = it },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = lightBlue,
                    unfocusedIndicatorColor = lightBlue,
                    cursorColor = lightBlue,
                ),
                textStyle = LocalTextStyle.current.copy(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                ),
                singleLine = true,
            )

                Spacer(modifier = Modifier.height(10.dp))

                //Phone
                Text(
                    text = "Phone",
                    color = Color.Gray,
                    fontSize = 20.sp
                )
                TextField(
                    value = Phone,
                    onValueChange = { Phone = it },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = lightBlue,
                        unfocusedIndicatorColor = lightBlue,
                        cursorColor = lightBlue,
                    ),
                    textStyle = LocalTextStyle.current.copy(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    singleLine = true,
                )

            Spacer(modifier = Modifier.height(10.dp))
                //Name
                Text(
                    text = "Name",
                    color = Color.Gray,
                    fontSize = 20.sp
                )
                TextField(
                    value = Name,
                    onValueChange = { Name = it },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = lightBlue,
                        unfocusedIndicatorColor = lightBlue,
                        cursorColor = lightBlue,
                    ),
                    textStyle = LocalTextStyle.current.copy(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    singleLine = true,
                )

                Spacer(modifier = Modifier.height(10.dp))

                //DOB
                Text(
                    text = "Date Of Birth",
                    color = Color.Gray,
                    fontSize = 20.sp
                )
                TextField(
                    value = DOB,
                    onValueChange = { DOB = it },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = lightBlue,
                        unfocusedIndicatorColor = lightBlue,
                        cursorColor = lightBlue,
                    ),
                    textStyle = LocalTextStyle.current.copy(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    singleLine = true,
                )

                Spacer(modifier = Modifier.height(10.dp))

            //Password
            Text(
                text = "Password",
                color = Color.Gray,
                fontSize = 20.sp
            )
            TextField(
                value = Password,
                onValueChange = { Password = it },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = lightBlue,
                    unfocusedIndicatorColor = lightBlue,
                    cursorColor = lightBlue,
                ),
                textStyle = LocalTextStyle.current.copy(
                    fontSize = 20.sp,
                ),
                singleLine = true,
            )

            Spacer(modifier = Modifier.height(10.dp))

                //ConfirmPassword
                Text(
                    text = "ConfirmPassword",
                    color = Color.Gray,
                    fontSize = 20.sp
                )
                TextField(
                    value = ConfirmPassword,
                    onValueChange = { ConfirmPassword = it },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = lightBlue,
                        unfocusedIndicatorColor = lightBlue,
                        cursorColor = lightBlue,
                    ),
                    textStyle = LocalTextStyle.current.copy(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    singleLine = true,
                )

                Spacer(modifier = Modifier.height(50.dp))

            //Create account button
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = darkBlue,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(
                    text = "CREATE ACCOUNT",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }

            //Sign_up
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Already have an account?",
                    fontSize = 19.sp,
                    color = Color.Gray
                )
                Text(
                    text = " Log in ",
                    fontSize = 18.sp,
                    color = Color.Gray,
                    fontWeight = Bold,
                    modifier = Modifier.clickable(onClick = {/*pending*/ })
                )
            }
        }
        }
    }
}
