package cl.duoc.agricol.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.agricol.model.Notificacion
import cl.duoc.agricol.ui.theme.AzulPrimario
import cl.duoc.agricol.ui.theme.AzulSuave
import cl.duoc.agricol.ui.theme.TextoSecundario
import cl.duoc.agricol.ui.theme.VerdeAgricol
import cl.duoc.agricol.ui.theme.VerdeClaroFondo

@Composable
fun PanelNotificaciones(
    expandido: Boolean,
    notificaciones: List<Notificacion>,
    onCerrar: () -> Unit
) {
    DropdownMenu(
        expanded = expandido,
        onDismissRequest = onCerrar,
        modifier = Modifier
            .width(300.dp)
            .background(Color.White)
    ) {
        Text(
            text = "Notificaciones",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = AzulPrimario,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        HorizontalDivider(color = AzulSuave)

        if (notificaciones.isEmpty()) {
            Text(
                text = "No tienes notificaciones",
                fontSize = 13.sp,
                color = TextoSecundario,
                modifier = Modifier.padding(16.dp)
            )
        }

        notificaciones.forEach { notificacion ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.Top
            ) {
                // Círculo verde con la campanita
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(VerdeClaroFondo),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Notifications,
                        contentDescription = null,
                        tint = VerdeAgricol,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = notificacion.titulo,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = notificacion.detalle,
                        fontSize = 13.sp,
                        color = TextoSecundario
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = notificacion.hora,
                    fontSize = 11.sp,
                    color = TextoSecundario
                )
            }
            HorizontalDivider(color = AzulSuave)
        }
    }
}