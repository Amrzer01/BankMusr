package com.amr.bankmusr

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amr.bankmusr.ui.theme.BankMusrTheme
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BankMusrTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BankMusrApp()
                }
            }
        }
    }
}

@Composable
fun BankMusrApp() {
    var locale by remember { mutableStateOf(Locale.getDefault()) }

    val context = LocalContext.current
    val configuration = Configuration(context.resources.configuration)
    configuration.setLocale(locale)
    val localizedContext = context.createConfigurationContext(configuration)

    CompositionLocalProvider(
        LocalContext provides localizedContext,
        LocalConfiguration provides configuration
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            LogicDesign(
                modifier = Modifier.padding(innerPadding),
                onLanguageChange = { newLocale -> locale = newLocale }
            )
        }
    }
}

@Composable
fun LogicDesign(
    modifier: Modifier = Modifier,
    onLanguageChange: (Locale) -> Unit
) {
    var emailField by remember { mutableStateOf("") }
    var passwordField by remember { mutableStateOf("") }

    val isFormFilled = emailField.isNotBlank() && passwordField.isNotBlank()
    val buttonColor = if (isFormFilled) Color(0xFFD32F2F) else Color(0xFFFFCDD2)

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        LanguageSwitcher(
            onLanguageChange = onLanguageChange,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 20.dp, end = 20.dp)
        )

        Image(
            painter = painterResource(R.drawable.bm_icon),
            contentDescription = stringResource(R.string.bank_icon_description),
            modifier = Modifier
                .padding(top = 20.dp, start = 20.dp)
                .size(150.dp)
                .align(Alignment.TopStart)
        )

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = emailField,
                onValueChange = { emailField = it },
                label = { Text(stringResource(R.string.username)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = passwordField,
                onValueChange = { passwordField = it },
                label = { Text(stringResource(R.string.password)) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { /* TODO: login logic */ },
                enabled = isFormFilled,
                colors = ButtonDefaults.buttonColors(
                    containerColor = buttonColor,
                    disabledContainerColor = Color(0xFFFFCDD2)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(stringResource(R.string.login), color = Color.White)
            }
        }

        BasicImageRow(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 20.dp)
        )
    }
}

@Composable
fun LanguageSwitcher(
    modifier: Modifier = Modifier,
    onLanguageChange: (Locale) -> Unit
) {
    var currentLang by remember { mutableStateOf(Locale.getDefault().language) }

    TextButton(
        onClick = {
            val newLocale = if (currentLang == "ar") Locale("en") else Locale("ar")
            currentLang = newLocale.language
            onLanguageChange(newLocale)
        },
        modifier = modifier
            .width(120.dp)
            .height(100.dp)
            .padding(top = 40.dp)
    ) {
        Text(
            text = if (currentLang == "ar") "English " else "العربية",
            color = Color(0xFFD32F2F),
            fontSize = 20.sp
        )
    }
}

@Composable
fun BasicImageRow(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Image(painter = painterResource(R.drawable.our_products), contentDescription = "Image 1", modifier = Modifier.size(80.dp))
        Image(painter = painterResource(R.drawable.exchange_rate), contentDescription = "Image 2", modifier = Modifier.size(80.dp))
        Image(painter = painterResource(R.drawable.security_tips), contentDescription = "Image 3", modifier = Modifier.size(80.dp))
        Image(painter = painterResource(R.drawable.nearest_branch_or_atm), contentDescription = "Image 4", modifier = Modifier.size(80.dp))
    }
}

@Preview(showBackground = false, showSystemUi = true)
@Composable
fun BankMusrAppPreview() {
    BankMusrTheme {
        BankMusrApp()
    }
}
