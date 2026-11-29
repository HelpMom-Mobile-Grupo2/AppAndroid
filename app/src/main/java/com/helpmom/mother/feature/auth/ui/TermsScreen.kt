package com.helpmom.mother.feature.auth.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.helpmom.mother.HelpMomApp
import kotlinx.coroutines.launch

// Cada sección de los términos: un título y su texto.
private data class TermsSection(val title: String, val body: String)

private val termsSections = listOf(
    TermsSection(
        "Aceptación",
        "Al marcar las casillas de abajo aceptas estos términos. Si no estás de acuerdo, no uses la app. Debes tener 18 años o más para usar HelpMom."
    ),
    TermsSection(
        "HelpMom es una simulación educativa",
        "HelpMom es un proyecto académico del curso \"Aplicaciones para dispositivos móviles\" de la UPC. La frecuencia cardiaca fetal y la temperatura que ves son simuladas, no vienen de un dispositivo médico. El semáforo y el asistente de chat no diagnostican ni reemplazan a tu médico."
    ),
    TermsSection(
        "Emergencias",
        "HelpMom no es un servicio de emergencias. Si tienes sangrado, dolor fuerte, fiebre, pérdida de líquido o si dejas de sentir a tu bebé, llama al 106 (SAMU). Recuerda que la app necesita internet para funcionar."
    ),
    TermsSection(
        "Qué datos guardamos",
        "En el servidor guardamos tu nombre, tu correo, tu contraseña cifrada, las fechas de tu embarazo, las mediciones simuladas, tus síntomas, tus conversaciones con el asistente y las alertas que envías. En tu teléfono guardamos tu sesión, las mediciones recientes para que las veas sin conexión y los artículos que guardas."
    ),
    TermsSection(
        "Para qué usamos tus datos",
        "Usamos tus datos solo para que la app funcione y con fines académicos. No los vendemos, no los usamos para publicidad y no los compartimos con terceros."
    ),
    TermsSection(
        "Tus datos de salud",
        "Tus datos de salud son datos sensibles según la Ley N.° 29733, Ley de Protección de Datos Personales. Por eso te pedimos un permiso aparte para tratarlos."
    ),
    TermsSection(
        "Qué ve tu acompañante",
        "Tu acompañante solo ve tu nombre, tu semana de embarazo, el color del semáforo con un mensaje general, las alertas \"Pasa la Voz\" que tú envías y los tips del día. Nunca ve tus valores clínicos, tus síntomas ni tus conversaciones."
    ),
    TermsSection(
        "Vincular y desvincular",
        "Tú decides a quién vincular con tu código. Puedes desvincular a tu acompañante cuando quieras desde Perfil."
    ),
    TermsSection(
        "Tus derechos",
        "Puedes pedir ver, corregir o eliminar tus datos (derechos ARCO) y retirar tu permiso. Al cerrar sesión se borran los datos guardados en tu teléfono. Para eliminar tu cuenta del servidor, escríbele al equipo."
    ),
    TermsSection(
        "Uso correcto",
        "Usa la app solo para tu propio seguimiento. No compartas tu cuenta ni intentes alterar el servicio."
    ),
    TermsSection(
        "Seguridad",
        "La app se comunica con el servidor solo por HTTPS. No compartas tu contraseña con nadie."
    ),
    TermsSection(
        "Nuestro compromiso ético",
        "El equipo desarrolla HelpMom siguiendo el Código de Ética de Ingeniería de Software de ACM/IEEE y el Código de Ética del Colegio de Ingenieros del Perú (CIP). Ponemos tu salud, tu seguridad y tu privacidad por encima de cualquier otro interés. Somos honestos sobre las limitaciones de la app (es una simulación), no recolectamos más datos de los necesarios y documentamos el proceso de desarrollo de forma transparente en GitHub."
    ),
    TermsSection(
        "Responsabilidad",
        "La app se ofrece \"tal cual\". El equipo no se responsabiliza por decisiones de salud que tomes solo con la información de la app."
    ),
    TermsSection(
        "Cambios en estos términos",
        "Si hacemos cambios importantes, te pediremos que los aceptes de nuevo."
    ),
    TermsSection(
        "Ley aplicable y contacto",
        "Estos términos se rigen por las leyes del Perú, incluida la Ley N.° 29733 y su reglamento. Contacto: equipo HelpMom-Mobile-Grupo2, curso \"Aplicaciones para dispositivos móviles\", UPC."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermsScreen(readOnly: Boolean = false, onBack: () -> Unit = {}, onAccepted: () -> Unit = {}) {
    val app = LocalContext.current.applicationContext as HelpMomApp
    var acceptedTerms by rememberSaveable { mutableStateOf(false) }
    var acceptedHealthData by rememberSaveable { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Términos y Condiciones", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    if (readOnly) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Atrás")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(termsSections) { section ->
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = section.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.semantics { heading() }
                        )
                        Text(text = section.body, style = MaterialTheme.typography.bodyLarge)
                    }
                }
                item {
                    Text(
                        text = "Última actualización: noviembre de 2026",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (!readOnly) {
                HorizontalDivider()
                Column(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    TermsCheckboxRow(
                        text = "Leí y acepto los términos y condiciones",
                        checked = acceptedTerms,
                        onCheckedChange = { acceptedTerms = it }
                    )
                    TermsCheckboxRow(
                        text = "Autorizo el tratamiento de mis datos de salud para el seguimiento de mi embarazo",
                        checked = acceptedHealthData,
                        onCheckedChange = { acceptedHealthData = it }
                    )
                    Spacer(Modifier.height(8.dp))
                    Button(
                        enabled = acceptedTerms && acceptedHealthData,
                        onClick = {
                            scope.launch {
                                app.container.sessionStore.acceptTerms(System.currentTimeMillis())
                                onAccepted()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Aceptar y continuar", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

// Toda la fila es táctil (no solo la casilla) y mide al menos 48 dp de alto.
@Composable
private fun TermsCheckboxRow(text: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .toggleable(
                value = checked,
                role = Role.Checkbox,
                onValueChange = onCheckedChange
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // onCheckedChange = null: el clic lo maneja la fila completa.
        Checkbox(checked = checked, onCheckedChange = null)
        Text(text = text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(start = 12.dp))
    }
}
