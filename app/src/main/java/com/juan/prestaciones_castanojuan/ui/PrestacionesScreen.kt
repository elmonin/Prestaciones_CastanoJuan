package com.juan.prestaciones_castanojuan.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juan.prestaciones_castanojuan.viewmodel.PrestacionesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrestacionesScreen(viewModel: PrestacionesViewModel) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            "CALCULADORA DE PRESTACIONES SOCIALES",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(bottom = 16.dp)
                .align(Alignment.CenterHorizontally)
        )

        OutlinedTextField(
            value = viewModel.salario,
            onValueChange = { viewModel.onSalarioChanged(it) },
            label = { Text("Salario Mensual ($)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.diasTrabajados,
            onValueChange = { viewModel.onDiasChanged(it) },
            label = { Text("Días Trabajados (máx 360)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(
                checked = viewModel.tieneAuxilioTransporte,
                onCheckedChange = null,
                enabled = false
            )
            Text(
                text = "Recibe Auxilio de Transporte",
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            // CAMBIO 1: Botón con borde
            OutlinedButton(onClick = { viewModel.calcularPrestaciones() }) {
                Text("CALCULAR")
            }
            // CAMBIO 1: Botón con borde
            OutlinedButton(onClick = { viewModel.limpiarCampos() }) {
                Text("LIMPIAR")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (viewModel.mostrarError) {
            Text(
                text = viewModel.mensajeError,
                color = Color.Red,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        if (viewModel.resultado.total > 0 && !viewModel.mostrarError) {

            // CAMBIO 2: Separadores para la sección de resultados
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            Text(
                "RESULTADOS",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp).align(Alignment.CenterHorizontally)
            )
            Divider(modifier = Modifier.padding(bottom = 8.dp))

            ResultadoItem("Prima de Servicios:", viewModel.formatearMoneda(viewModel.resultado.prima))
            ResultadoItem("Cesantías:", viewModel.formatearMoneda(viewModel.resultado.cesantias))
            ResultadoItem("Intereses s/Cesantías:", viewModel.formatearMoneda(viewModel.resultado.interesesCesantias))
            ResultadoItem("Vacaciones:", viewModel.formatearMoneda(viewModel.resultado.vacaciones))

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "TOTAL PRESTACIONES:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Text(
                        viewModel.formatearMoneda(viewModel.resultado.total),
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}

@Composable
fun ResultadoItem(label: String, valorFormateado: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 16.sp)
        Text(valorFormateado, fontSize = 16.sp, fontWeight = FontWeight.Medium)
    }
}