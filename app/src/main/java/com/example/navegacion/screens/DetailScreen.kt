package com.example.navegacion.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navegacion.ui.theme.NavegacionTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del artículo") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Título del blog (mismo que HomeScreen)
            Text(
                text = "El Futuro de la Inteligencia Artificial",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            HorizontalDivider()

            // Descripción completa (componente diferente a la descripción breve)
            Text(
                text = """
La inteligencia artificial está transformando cada aspecto de nuestra vida cotidiana. Desde los asistentes virtuales que nos ayudan a organizar el día, hasta los sistemas de diagnóstico médico que salvan vidas, la IA avanza a un ritmo sin precedentes.

 Aplicaciones en la medicina

Los algoritmos de aprendizaje profundo ahora pueden detectar enfermedades como el cáncer de piel con una precisión superior a la de muchos especialistas humanos. Los hospitales utilizan modelos predictivos para anticipar el deterioro de pacientes y actuar antes de que ocurra una crisis.

Impacto en el trabajo

Según diversos estudios, cerca del 40% de los empleos actuales podrían ser automatizados en los próximos 20 años. Sin embargo, la IA también está creando nuevas profesiones: ingenieros de prompts, auditores de algoritmos y especialistas en ética de datos son solo algunos ejemplos.

 Transformación educativa

Las plataformas de aprendizaje adaptativo ajustan el contenido en tiempo real según el progreso de cada estudiante. Esto permite experiencias personalizadas que antes solo eran posibles con tutores privados.

 Desafíos y responsabilidad

Con gran poder viene gran responsabilidad. Los sesgos algorítmicos, la privacidad de datos y el uso ético de la IA son debates que la sociedad debe afrontar hoy. Gobiernos y empresas trabajan en marcos regulatorios que buscan equilibrar innovación y protección ciudadana.

El futuro de la IA no está escrito, pero una cosa es clara: quienes comprendan esta tecnología tendrán una enorme ventaja en el mundo que viene.
                """.trimIndent(),
                fontSize = 15.sp,
                lineHeight = 24.sp,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Botón de regresar al final
            OutlinedButton(
                onClick = onBackClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("← Volver al inicio")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailScreenPreview() {
    NavegacionTheme {
        DetailScreen(onBackClick = {})
    }
}
