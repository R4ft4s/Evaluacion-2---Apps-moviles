package com.example.gestion_opycorp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.gestion_opycorp.datos.repository.OportunidadRepository
import com.example.gestion_opycorp.ui.oportunidad.OportunidadFormScreen
import com.example.gestion_opycorp.ui.oportunidad.OportunidadViewModel
import com.example.gestion_opycorp.ui.theme.Gestion_OpYCorpTheme
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class OportunidadFormUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun oportunidadFormScreen_muestraSeccionesYValidaCamposVacios() {
        val fakeDao = FakeAndroidDao()
        val repository = OportunidadRepository(fakeDao)
        val viewModel = OportunidadViewModel(repository)

        composeTestRule.setContent {
            Gestion_OpYCorpTheme {
                OportunidadFormScreen(
                    oportunidadId = 0,
                    viewModel = viewModel,
                    onNavigateBack = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Registrar Oportunidad").assertIsDisplayed()
        composeTestRule.onNodeWithText("1. Evento, Actividad & Organización").assertIsDisplayed()
        composeTestRule.onNodeWithText("Guardar Oportunidad (Room & Backend)").performClick()

        // Verifica que la validación falló al guardar vacía
        val state = viewModel.uiState.value
        assertNotNull(state.nombreError)
    }
}
