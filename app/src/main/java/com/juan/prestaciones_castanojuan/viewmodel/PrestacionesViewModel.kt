package com.juan.prestaciones_castanojuan.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.juan.prestaciones_castanojuan.model.PrestacionesResult
import java.text.NumberFormat
import java.util.Locale

class PrestacionesViewModel : ViewModel() {

    companion object {
        const val SALARIO_MINIMO: Double = 1300000.0
        const val AUXILIO_TRANSPORTE: Double = 162000.0
        const val DIAS_ANIO: Int = 360
        const val TOPE_AUXILIO_TRANSPORTE = SALARIO_MINIMO * 2
    }

    var salario by mutableStateOf("")
    var diasTrabajados by mutableStateOf("")

    var tieneAuxilioTransporte by mutableStateOf(false)
        private set

    var resultado by mutableStateOf(PrestacionesResult())
        private set

    var mostrarError by mutableStateOf(false)
    var mensajeError by mutableStateOf("")

    fun onSalarioChanged(nuevoSalario: String) {
        salario = nuevoSalario
        val salarioNum = nuevoSalario.toDoubleOrNull()

        tieneAuxilioTransporte = if (salarioNum != null && salarioNum <= TOPE_AUXILIO_TRANSPORTE) {
            true
        } else {
            false
        }
    }

    fun onDiasChanged(nuevosDias: String) {
        diasTrabajados = nuevosDias
    }

    fun limpiarCampos() {
        salario = ""
        diasTrabajados = ""
        tieneAuxilioTransporte = false
        resultado = PrestacionesResult()
        mostrarError = false
        mensajeError = ""
    }

    fun calcularPrestaciones() {
        mostrarError = false

        val salarioNum = salario.toDoubleOrNull()
        val diasNum = diasTrabajados.toIntOrNull()

        if (salarioNum == null || salarioNum <= 0) {
            mensajeError = "El salario debe ser un número válido mayor a 0."
            mostrarError = true
            return
        }
        if (diasNum == null || diasNum < 1 || diasNum > DIAS_ANIO) {
            mensajeError = "Los días trabajados deben estar entre 1 y $DIAS_ANIO."
            mostrarError = true
            return
        }

        val aplicaAuxilio = tieneAuxilioTransporte
        val baseCesantias = if (aplicaAuxilio) {
            salarioNum + AUXILIO_TRANSPORTE
        } else {
            salarioNum
        }

        val prima = (salarioNum * diasNum) / DIAS_ANIO
        val cesantias = (baseCesantias * diasNum) / DIAS_ANIO
        val intereses = (cesantias * diasNum * 0.12) / DIAS_ANIO
        val vacaciones = (salarioNum * diasNum) / 720.0
        val total = prima + cesantias + intereses + vacaciones

        resultado = PrestacionesResult(
            prima = prima,
            cesantias = cesantias,
            interesesCesantias = intereses,
            vacaciones = vacaciones,
            total = total
        )
    }

    fun formatearMoneda(valor: Double): String {
        val formatter = NumberFormat.getCurrencyInstance(Locale("es", "CO"))
        formatter.maximumFractionDigits = 0
        return formatter.format(valor)
    }
}