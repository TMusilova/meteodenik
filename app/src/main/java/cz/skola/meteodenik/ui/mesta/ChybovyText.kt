package cz.skola.meteodenik.ui.mesta

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cz.skola.meteodenik.R

@Composable
fun ChybovyText(
    hlaskaId: Int,
    onZkusitZnovu: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(hlaskaId),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error
        )

        Button(onClick = onZkusitZnovu) {
            Text(stringResource(R.string.akce_zkusit_znovu))
        }
    }
}