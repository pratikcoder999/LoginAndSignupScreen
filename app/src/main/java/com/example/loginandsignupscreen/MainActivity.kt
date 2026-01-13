package com.example.loginandsignupscreen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.loginandsignupscreen.ui.theme.LoginAndSignupScreenTheme
import com.example.loginandsignupscreen.ui.theme.SignupScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginAndSignupScreenTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SignupScreen()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreen() {

    val darkBlue = Color(0xFF0B2545)
    val lightBlue = Color(0xFF03A9F4)

    var EmailAddress by remember{ mutableStateOf("") }
    var Password by remember{ mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()
        .background(Color.White)
    ){

        Image(
            painter = painterResource(R.drawable.students),
            contentDescription = "Students"
        )

        Text(text = "skip",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            modifier = Modifier.align(Alignment.TopEnd)
                       .padding(top = 35.dp, end = 24.dp)
                       .clickable( onClick = {/*pending*/} )
            )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ){
            Spacer(modifier = Modifier.height(70.dp))

            Box(
                modifier = Modifier
                    .background(color = darkBlue, shape = CircleShape)
                    .size(size = 160.dp)
                    .border(width = 4.dp, color = Color.White, shape = CircleShape),
                contentAlignment = Alignment.Center
            ){
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Logo",
                    tint = Color.White,
                    modifier = Modifier.size(size = 80.dp).rotate(degrees = -35f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Welcome Aditya!",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                modifier = Modifier.padding(top = 40.dp)
            )

            Spacer(modifier = Modifier.height(90.dp))

            Column(modifier = Modifier.fillMaxWidth()
                                      .padding(24.dp)
            ) {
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

                Spacer(modifier = Modifier.height(30.dp))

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

                //Forgot Password
                Text(
                    text = "Forgot Password?",
                    color = lightBlue,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                        .clickable(onClick = {/*pending*/ })
                )

                Spacer(modifier = Modifier.height(98.dp))

                //LoginButton
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = darkBlue,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ){
                    Text(text = "Log In",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp)
                }

                //Sign_up
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(text = "Don't have an account?",
                        fontSize = 19.sp,
                        color = Color.Gray
                    )
                    Text(text = " Sign Up ",
                        fontSize = 18.sp,
                        color = Color.Gray,
                        fontWeight = Bold ,
                        modifier = Modifier.clickable(onClick = {/*pending*/ })
                    )
                }
            }
        }
    }
}