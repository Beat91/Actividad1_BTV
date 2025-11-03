package com.example.actividad1_btv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.actividad1_btv.ui.theme.Actividad1_BTVTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Actividad1_BTVTheme {
                NavegacionApp()
            }
        }
    }
}

@Composable
@Preview
fun NavegacionApp() {

    val navController = rememberNavController()
    var salarioBruto by rememberSaveable { mutableStateOf(0.0) }
    var baseImponible by rememberSaveable { mutableStateOf(0.0) }
    var irpfPorcentaje by rememberSaveable { mutableStateOf(0f) }
    var retencionIrpf by rememberSaveable { mutableStateOf(0.0) }
    var salarioNeto by rememberSaveable { mutableStateOf(0.0) }
    var cotizacionSS by rememberSaveable { mutableStateOf(0.0) }

    NavHost(navController = navController, startDestination = "introducirDatos") {
        composable("introducirDatos") {
            IntroducirDatos(
                onNavegar = { bruto, base, irpf, retencion, neto, deducciones ->
                    salarioBruto = bruto
                    baseImponible = base
                    irpfPorcentaje = irpf
                    retencionIrpf = retencion
                    salarioNeto = neto
                    cotizacionSS = deducciones
                    navController.navigate("resultados")
                }
            )
        }
        composable("resultados") {
            Resultados(
                salarioBruto = salarioBruto,
                baseImponible = baseImponible,
                irpfPorcentaje = irpfPorcentaje,
                retencionIrpf = retencionIrpf,
                salarioNeto = salarioNeto,
                cotizacionSS = cotizacionSS,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
//@Preview(showBackground = true)
@Composable
fun IntroducirDatos(onNavegar: (Double, Double, Float, Double, Double, Double) -> Unit) {
    var salarioBruto by rememberSaveable { mutableStateOf(value = "") }
    var numeroPagas by rememberSaveable { mutableStateOf(value = "") }
    var edadTexto by rememberSaveable { mutableStateOf(value = "") }
    var grupoProfesional by rememberSaveable { mutableStateOf(value = "") }
    var gradoDiscapacidad by rememberSaveable { mutableStateOf(value = "") }
    var estadoCivil by rememberSaveable { mutableStateOf(value = "") }
    var numHijos by rememberSaveable { mutableStateOf(value = "") }
    var mensaje by rememberSaveable { mutableStateOf<String?>(null) }
    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.fillMaxWidth(),
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.tertiary,
                ),
                title = {
                    Text("Calculadora de Salario Neto")
                }
            )
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = innerPadding),
            color = MaterialTheme.colorScheme.tertiary,

            ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Introduce los siguientes datos:",
                    style = TextStyle(
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                )
                Spacer(
                    modifier = Modifier.height(height = 18.dp)
                )
                TextField(
                    value = salarioBruto,
                    onValueChange = { salarioBruto = it.trim() },
                    label = { Text(text = "Salario Bruto Anual") }
                )
                Spacer(
                    modifier = Modifier.height(height = 18.dp)
                )
                TextField(
                    value = numeroPagas,
                    onValueChange = { numeroPagas = it.trim() },
                    label = { Text(text = "Cantidad de pagas anuales") },
                    placeholder = { Text(text = "Ej: 12, 13, 14, 15 o 16", fontSize = 14.sp) }
                )
                Spacer(
                    modifier = Modifier.height(height = 18.dp)
                )
                TextField(
                    value = edadTexto,
                    onValueChange = { edadTexto = it.trim() },
                    label = { Text(text = "Edad") }
                )
                Spacer(
                    modifier = Modifier.height(height = 18.dp)
                )
                TextField(
                    value = grupoProfesional,
                    onValueChange = { grupoProfesional = it.trim() },
                    label = { Text(text = "Grupo profesional del 1 al 10") },
                    placeholder = { Text(text = "Ej: 1, 2, 3...10", fontSize = 14.sp) }
                )
                Spacer(
                    modifier = Modifier.height(height = 18.dp)
                )
                TextField(
                    value = gradoDiscapacidad,
                    onValueChange = { gradoDiscapacidad = it.trim() },
                    label = { Text(text = "Grado de discapacidad") },
                    placeholder = { Text(text = "Ej: 0, 33, 65...100", fontSize = 14.sp) }
                )
                Spacer(
                    modifier = Modifier.height(height = 18.dp)
                )
                TextField(
                    value = estadoCivil,
                    onValueChange = { estadoCivil = it.trim() },
                    label = { Text(text = "Estado civil") },
                    placeholder = {
                        Text(
                            text = "Ej: Casado/a, Soltero/a, Divorciado/a, Viudo/a",
                            fontSize = 14.sp
                        )
                    }
                )
                Spacer(
                    modifier = Modifier.height(height = 18.dp)
                )
                TextField(
                    value = numHijos,
                    onValueChange = { numHijos = it.trim() },
                    label = { Text(text = "Numero de hijos") },
                    placeholder = { Text(text = "Ej: 0, 1, 2...", fontSize = 14.sp) }
                )
                Spacer(
                    modifier = Modifier.height(height = 18.dp)
                )
                Button(
                    onClick = {
                        val sBruto = salarioBruto.toDoubleOrNull()
                        val nPagas = numeroPagas.toIntOrNull()
                        val edad = edadTexto.toIntOrNull()
                        val gProfesional = grupoProfesional.toIntOrNull()
                        val gDiscapacidad = gradoDiscapacidad.toIntOrNull()
                        val nHijos = numHijos.toIntOrNull()

                        /*Base imponible =
                        S. Bruto -  Seg. Social - minimo por edad - reduccion por discapacidad - reduccion por situacion familiar e hijos
                        */

                        if (sBruto == null || nPagas == null || edad == null ||
                            gProfesional == null || gDiscapacidad == null ||
                            estadoCivil.isEmpty() || nHijos == null
                        ) {
                            mensaje = "Debes rellenar todos los campos para realizar el cálculo"
                            return@Button
                        }

                        val exencionEdad = when (edad) {
                            in 0..65 -> 5550.0
                            in 65..75 -> 6700.0
                            else -> 8100.0
                        }

                        val exencionDiscapacidad = when (gDiscapacidad) {
                            in 33..64 -> 3000.0
                            in 65..100 -> 9000.0
                            else -> 0.0
                        }

                        var exencionFamiliar = if (estadoCivil.lowercase()
                                .startsWith("casad") || estadoCivil.lowercase()
                                .startsWith("viud")
                        ) 3400.0 else 0.0
                        exencionFamiliar += when (nHijos) {
                            1 -> 2400.0
                            2 -> 4000.0
                            in 3..1000 -> 4500.0
                            else -> 0.0
                        }
                        val tipoSS = when (gProfesional) {
                            in 1..2 -> 0.0635
                            in 3..4 -> 0.0640
                            in 5..7 -> 0.0645
                            in 8..10 -> 0.0650
                            else -> 0.0645
                        }
                        val cotizacionSS = sBruto * tipoSS

                        var baseImp =
                            sBruto - cotizacionSS - exencionEdad - exencionDiscapacidad - exencionFamiliar
                        if (baseImp <= 0) {
                            baseImp = 0.0
                        }

                        val irpfPorcentaje = when {
                            baseImp <= 0 -> 0f
                            baseImp <= 12450 -> 19f
                            baseImp <= 22000 -> 24f
                            baseImp <= 35220 -> 30f
                            baseImp <= 60000 -> 37f
                            baseImp <= 300000 -> 45f
                            else -> 47f
                        }

                        val retencionIrpf = baseImp * (irpfPorcentaje / 100)

                        val salarioNeto = (sBruto - retencionIrpf - cotizacionSS) / nPagas


                        onNavegar(
                            sBruto,
                            baseImp,
                            irpfPorcentaje,
                            retencionIrpf,
                            salarioNeto,
                            cotizacionSS
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                ) {
                    Text(
                        text = "Calcular",
                        fontSize = 22.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Spacer(
                    modifier = Modifier.height(height = 18.dp)
                )
                if (mensaje != null) {
                    Text(
                        text = mensaje!!,
                        style = TextStyle(
                            color = Color.White,
                            fontSize = 18.sp,
                        )
                    )
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Resultados(
    salarioBruto: Double,
    baseImponible: Double,
    irpfPorcentaje: Float,
    retencionIrpf: Double,
    salarioNeto: Double,
    cotizacionSS: Double,
    onVolver: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.fillMaxWidth(),
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.tertiary,
                ),
                title = {
                    Text("Calculadora de Salario Neto")
                }
            )
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = innerPadding),
            color = MaterialTheme.colorScheme.tertiary
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Resultados del cálculo",
                    fontWeight = FontWeight.Bold,
                    fontSize = 26.sp,
                    color = Color.White
                )
                Spacer(Modifier.height(24.dp))
                Text(
                    text = "Salario bruto: %.2f €".format(salarioBruto),
                    color = Color.White,
                    fontSize = 22.sp,
                    lineHeight = 26.sp
                )
                Spacer(
                    modifier = Modifier.height(height = 20.dp)
                )
                Text(
                    text = "Base imponible: %.2f €".format(baseImponible),
                    color = Color.White,
                    fontSize = 22.sp,
                    lineHeight = 26.sp
                )
                Spacer(
                    modifier = Modifier.height(height = 20.dp)
                )
                Text(
                    text = "Porcentaje IRPF: %.2f %%".format(irpfPorcentaje),
                    color = Color.White,
                    fontSize = 22.sp,
                    lineHeight = 26.sp
                )
                Spacer(
                    modifier = Modifier.height(height = 20.dp)
                )
                Text(
                    text = "Retención: %.2f €".format(retencionIrpf),
                    color = Color.White,
                    fontSize = 22.sp,
                    lineHeight = 26.sp
                )
                Spacer(
                    modifier = Modifier.height(height = 20.dp)
                )
                Text(
                    text = "Cotización SS: %.2f €".format(cotizacionSS),
                    color = Color.White,
                    fontSize = 22.sp,
                    lineHeight = 26.sp
                )
                Spacer(
                    modifier = Modifier.height(height = 20.dp)
                )
                Text(
                    text = "Salario neto mensual: %.2f €".format(salarioNeto),
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 28.sp
                )

                Spacer(Modifier.height(32.dp))
                Button(
                    onClick = onVolver,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer
                    )
                ) {
                    Text(
                        text = "Volver",
                        fontSize = 22.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}