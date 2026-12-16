package com.example.gestion_opycorp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.gestion_opycorp.datos.repository.OportunidadRepository
import com.example.gestion_opycorp.ui.menu.MenuScreen
import com.example.gestion_opycorp.ui.oportunidad.OportunidadViewModel
import com.example.gestion_opycorp.ui.theme.Gestion_OpYCorpTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MenuScreenUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun menuScreen_muestraBadgeYContenidoSegunRol() {
        val fakeDao = FakeAndroidDao()
        val repository = OportunidadRepository(fakeDao)
        val viewModel = OportunidadViewModel(repository)

        composeTestRule.setContent {
            Gestion_OpYCorpTheme {
                MenuScreen(
                    usuarioNombre = "Marco Palma",
                    usuarioRol = "Supervisor Comercial",
                    viewModel = viewModel,
                    onNavigateToLista = {},
                    onNavigateToCrear = {},
                    onNavigateToCatalogoApi = {},
                    onLogout = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Agencia Atenas").assertIsDisplayed()
        composeTestRule.onNodeWithText("Marco Palma").assertIsDisplayed()
        composeTestRule.onNodeWithText("Perfil: Supervisor Comercial").assertIsDisplayed()
        composeTestRule.onNodeWithText("Resumen de Oportunidades & Activaciones").assertIsDisplayed()
        composeTestRule.onNodeWithText("Lista & Supervisión de Oportunidades").assertIsDisplayed()
    }

    @Test
    fun menuScreen_clickEnLista_ejecutaOnNavigateToLista() {
        val fakeDao = FakeAndroidDao()
        val repository = OportunidadRepository(fakeDao)
        val viewModel = OportunidadViewModel(repository)

        var navegacionListaEjecutada = false

        composeTestRule.setContent {
            Gestion_OpYCorpTheme {
                MenuScreen(
                    usuarioNombre = "Joaquín Díez",
                    usuarioRol = "Ejecutivo Comercial",
                    viewModel = viewModel,
                    onNavigateToLista = { navegacionListaEjecutada = true },
                    onNavigateToCrear = {},
                    onNavigateToCatalogoApi = {},
                    onLogout = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Lista & Supervisión de Oportunidades").performClick()
        assertTrue(navegacionListaEjecutada)
    }
}
