package com.example.navegacion.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navegacion.ui.theme.NavegacionTheme

@Composable
fun HomeScreen(onVerMasClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        // Título del blog
        Text(
            text = "El Futuro de la Inteligencia Artificial",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        // Imagen (Box como placeholder)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    color = Color(0xFF90CAF9),
                    shape = RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🤖",
                fontSize = 64.sp
            )
        }

        // Breve descripción con maxLines y Ellipsis
        Text(
            text = "La inteligencia artificial está transformando cada aspecto de nuestra vida cotidiana. " +
                    "Desde los asistentes virtuales que nos ayudan a organizar el día, hasta los sistemas " +
                    "de diagnóstico médico que salvan vidas, la IA avanza a un ritmo sin precedentes. " +
                    "En este artículo exploramos las tendencias más relevantes y el impacto que tendrán " +
                    "en el trabajo, la educación y la sociedad en los próximos años. "
                    ,
            fontSize = 15.sp,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 10,
            overflow = TextOverflow.Ellipsis,
            lineHeight = 22.sp
        )

        // Botón "Ver más"
        Button(
            onClick = onVerMasClick,
            modifier = Modifier.align(Alignment.End),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(text = "Ver más")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    NavegacionTheme {
        HomeScreen(onVerMasClick = {})
    }
}
