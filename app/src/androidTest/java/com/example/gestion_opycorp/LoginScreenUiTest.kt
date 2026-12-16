package com.example.gestion_opycorp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.gestion_opycorp.ui.auth.LoginScreen
import com.example.gestion_opycorp.ui.theme.Gestion_OpYCorpTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginScreenUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_muestraElementosIniciales() {
        composeTestRule.setContent {
            Gestion_OpYCorpTheme {
                LoginScreen(
                    onLoginSuccess = { _, _ -> },
                    onNavigateToRegister = { }
                )
            }
        }

        composeTestRule.onNodeWithText("Agencia Atenas").assertIsDisplayed()
        composeTestRule.onNodeWithText("Ingreso a Plataforma").assertIsDisplayed()
        composeTestRule.onNodeWithText("Ingresar").assertIsDisplayed()
    }

    @Test
    fun loginScreen_credencialesCorrectas_ejecutaOnLoginSuccess() {
        var loginExitoso = false
        var rolRetornado = ""

        composeTestRule.setContent {
            Gestion_OpYCorpTheme {
                LoginScreen(
                    onLoginSuccess = { _, rol ->
                        loginExitoso = true
                        rolRetornado = rol
                    },
                    onNavigateToRegister = { }
                )
            }
        }

        composeTestRule.onNodeWithText("Correo Electrónico *").performTextInput("ejecutivo@atenas.cl")
        composeTestRule.onNodeWithText("Contraseña *").performTextInput("demo123")
        composeTestRule.onNodeWithText("Ingresar").performClick()

        assertTrue(loginExitoso)
        assertEquals("Ejecutivo Comercial", rolRetornado)
    }

    @Test
    fun loginScreen_credencialesIncorrectas_muestraMensajeError() {
        var loginExitoso = false

        composeTestRule.setContent {
            Gestion_OpYCorpTheme {
                LoginScreen(
                    onLoginSuccess = { _, _ -> loginExitoso = true },
                    onNavigateToRegister = { }
                )
            }
        }

        composeTestRule.onNodeWithText("Correo Electrónico *").performTextInput("usuario@invalido.cl")
        composeTestRule.onNodeWithText("Contraseña *").performTextInput("wrongpass")
        composeTestRule.onNodeWithText("Ingresar").performClick()

        assertTrue(!loginExitoso)
        composeTestRule.onNodeWithText("Credenciales inválidas. Verifique correo y contraseña.").assertIsDisplayed()
    }
}
