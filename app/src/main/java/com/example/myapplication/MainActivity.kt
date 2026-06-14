package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Cadastro()
                }
            }
        }
    }
}

@Composable
fun Cadastro(){

    var nome by remember {mutableStateOf("")}
    var idade by remember {mutableStateOf("")}
    var cidade by remember {mutableStateOf("")}
    var exebirResumo by remember {mutableStateOf(false)}

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text("CADASTRO DE DADOS")

        Column(
            horizontalAlignment = Alignment.Start
        ){
            Spacer(modifier = Modifier.height(16.dp))

            Text("NOME: ")
            TextField(
                value = nome,
                onValueChange = {
                        novoNome -> nome = novoNome
                },
                label = {Text("Digite seu nome")}
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("IDADE:")
            TextField(
                value = idade,
                onValueChange = {
                        novoIdade  -> idade = novoIdade
                },
                label = {Text("Digite a sua idade...")}
            )

            Spacer(modifier =Modifier.height(16.dp))

            Text("CIDADE:")
            TextField(
                value = cidade,
                onValueChange = {
                        novaCidade -> cidade = novaCidade
                },
                label = {Text("Digite a cidade...")}
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    exebirResumo = true
                },
                modifier = Modifier.align(Alignment.End)
            ){
                Text("Registrar")

            }
            if(exebirResumo){
                if (nome.isNotBlank() && idade.isNotBlank() && cidade.isNotBlank()) {
                    Text("Seu nome é $nome.")
                    Text("Você tem $idade anos.")
                    Text("Mora em $cidade.")
                } else {
                    Text("Dados incompletos!")
                }
            }

        }



    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Cadastro()
    }
}