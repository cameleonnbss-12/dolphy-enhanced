package com.droid.dolphy.com.droid.dolphy.network

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.droid.dolphy.R
import com.droid.dolphy.SectionTopBar

/**
 * Spectrum Analyzer — scaffolded by tools/new-module.py.
 *
 * Route: other/spectrum_analyzer
 * Strings: spectrum_analyzer_title, spectrum_analyzer_desc
 */
@Composable
fun SpectrumAnalyzerScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize()) {
        SectionTopBar(
            title = stringResource(R.string.spectrum_analyzer_title),
            onBack = { navController.popBackStack() },
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = stringResource(R.string.spectrum_analyzer_desc),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            // TODO: implement the module.
        }
    }
}
