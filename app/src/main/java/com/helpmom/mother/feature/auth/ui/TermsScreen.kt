package com.helpmom.mother.feature.auth.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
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

/** Una sección de los términos: título y texto. */
private data class TermsSection(val title: String, val body: String)

// Basado en las plantillas del curso (Termly y FreePrivacyPolicy) y adaptado a
// HelpMom: simulación educativa, datos de salud (sensibles según la
// Ley N.° 29733), qué ve el acompañante y uso responsable de las alertas.
private val sections = listOf(
    TermsSection(
        "1. Aceptación",
        "Al marcar las dos casillas y pulsar \"Aceptar y continuar\" aceptas estos términos. " +
            "Si no estás de acuerdo, no uses la app. Para usar HelpMom debes tener 18 años o más."
    ),
    TermsSection(
        "2. HelpMom es una simulación educativa",
        "HelpMom es un proyecto académico del curso \"Aplicaciones para dispositivos móviles\" de la UPC. " +
            "Las mediciones de frecuencia cardiaca fetal y temperatura son simuladas: no vienen de un sensor real. " +
            "El semáforo de salud y el asistente de chat no hacen diagnósticos ni reemplazan a tu médico. " +
            "Ante cualquier síntoma o duda, acude a tu centro de salud."
    ),
    TermsSection(
        "3. Emergencias",
        "HelpMom no es un servicio de emergencias. Si sientes sangrado, dolor fuerte, fiebre, " +
            "pérdida de líquido o dejas de sentir a tu bebé, llama al 106 (SAMU) o ve a emergencias de inmediato. " +
            "La app depende de internet y de un servidor que puede tardar en responder: nunca dependas solo de ella."
    ),
    TermsSection(
        "4. Qué datos guardamos",
        "En el servidor del proyecto guardamos tu nombre, tu correo, tu contraseña cifrada, las fechas de tu embarazo, " +
            "tus mediciones simuladas, los síntomas que registras, tus conversaciones con el asistente y las alertas que envías. " +
            "En tu teléfono guardamos tu sesión, tus mediciones recientes para verlas sin conexión y los artículos que guardas."
    ),
    TermsSection(
        "5. Para qué usamos tus datos",
        "Solo para que la app funcione: mostrarte tu seguimiento semanal, el semáforo de salud, responder en el chat " +
            "y avisar a tu acompañante cuando tú lo decides. Los datos se usan con fines académicos. " +
            "No los vendemos, no los usamos para publicidad y no los compartimos con terceros."
    ),
    TermsSection(
        "6. Tus datos de salud",
        "Los datos de tu embarazo, tus mediciones y tus síntomas son datos sensibles según la " +
            "Ley N.° 29733, Ley de Protección de Datos Personales. Por eso te pedimos un permiso aparte " +
            "para tratarlos. Sin ese permiso no podemos ofrecerte el seguimiento."
    ),
    TermsSection(
        "7. Qué ve tu acompañante",
        "Tu acompañante solo ve tu nombre, la semana de embarazo, el color del semáforo con un mensaje general, " +
            "las alertas \"Pasa la Voz\" que tú le envías y los tips del día. Nunca ve tus valores clínicos, " +
            "tus síntomas ni tus conversaciones con el asistente."
    ),
    TermsSection(
        "8. Vincular y desvincular",
        "Tú decides a quién vincular, con un código que generas en la app. Puedes desvincular a tu acompañante " +
            "cuando quieras desde Perfil, sin avisarle. Desde ese momento deja de ver tu información."
    ),
    TermsSection(
        "9. Tus derechos",
        "Puedes pedir ver, corregir o eliminar tus datos (derechos ARCO), y retirar tu permiso cuando quieras. " +
            "Al cerrar sesión se borra lo que la app guardó en tu teléfono. Para eliminar tu cuenta del servidor, " +
            "escríbele al equipo del proyecto."
    ),
    TermsSection(
        "10. Uso correcto de la app",
        "Usa HelpMom solo para tu propio seguimiento. No compartas tu cuenta, no ingreses datos de otras personas " +
            "y no intentes alterar ni sobrecargar el servicio. Cuida tu contraseña."
    ),
    TermsSection(
        "11. Seguridad",
        "La app se comunica con el servidor solo por conexiones cifradas (HTTPS). Aun así, ningún sistema es " +
            "100 % seguro, así que te pedimos no compartir tu contraseña con nadie."
    ),
    TermsSection(
        "12. Responsabilidad",
        "La app se ofrece \"tal cual\", sin garantía de que esté siempre disponible ni de que las alertas lleguen a tiempo. " +
            "El equipo del proyecto no se hace responsable de decisiones de salud tomadas solo con la información de la app."
    ),
    TermsSection(
        "13. Cambios en estos términos",
        "Podemos actualizar la app y estos términos. Si el cambio es importante, te pediremos que los vuelvas a aceptar."
    ),
    TermsSection(
        "14. Ley aplicable y contacto",
        "Estos términos se rigen por las leyes del Perú, incluida la Ley N.° 29733 y su reglamento. " +
            "Para consultas: equipo HelpMom-Mobile-Grupo2, curso \"Aplicaciones para dispositivos móviles\", UPC."
    )
)

/**
 * Términos y condiciones. En el primer uso hay que aceptarlos (dos casillas
 * obligatorias) antes de seguir. Desde Perfil se abren con [readOnly] en true,
 * solo para leerlos, con la flecha de atrás junto al título.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermsScreen(
    readOnly: Boolean = false,
    onBack: () -> Unit = {},
    onAccepted: () -> Unit = {}
) {
    val app = LocalContext.current.applicationContext as HelpMomApp
    val scope = rememberCoroutineScope()
    var acceptTerms by rememberSaveable { mutableStateOf(false) }
    var acceptHealthData by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBar(
            title = { Text("Términos y Condiciones", fontWeight = FontWeight.Bold) },
            navigationIcon = {
                if (readOnly) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Atrás")
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    "Lee con calma. Aquí te contamos qué hace HelpMom, qué datos guarda y cómo los cuida.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            items(sections) { section ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        section.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.semantics { heading() }
                    )
                    Text(
                        section.body,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            item {
                Text(
                    "Última actualización: noviembre de 2026",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (!readOnly) {
            Surface(color = MaterialTheme.colorScheme.surface, shadowElevation = 4.dp) {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ConsentRow(
                        checked = acceptTerms,
                        text = "Leí y acepto los términos y condiciones",
                        onChange = { acceptTerms = it }
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
                    ConsentRow(
                        checked = acceptHealthData,
                        text = "Autorizo el tratamiento de mis datos de salud para el seguimiento de mi embarazo",
                        onChange = { acceptHealthData = it }
                    )
                    Button(
                        enabled = acceptTerms && acceptHealthData,
                        onClick = {
                            scope.launch {
                                app.container.sessionStore.acceptTerms(System.currentTimeMillis())
                                onAccepted()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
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

/** Fila de casilla: toda la fila es táctil (mínimo 48 dp) y se lee como un solo elemento. */
@Composable
private fun ConsentRow(checked: Boolean, text: String, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .toggleable(value = checked, role = Role.Checkbox, onValueChange = onChange),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = checked, onCheckedChange = null)
        Text(
            text,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(start = 12.dp)
        )
    }
}
