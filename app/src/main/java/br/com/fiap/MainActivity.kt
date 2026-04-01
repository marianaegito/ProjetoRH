package br.com.fiap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.com.fiap.ui.theme.SistemaERS2Theme
import br.com.fiap.ui.theme.TelaPrincipal

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            SistemaERS2Theme {
                TelaPrincipal()
            }
        }
    }
}