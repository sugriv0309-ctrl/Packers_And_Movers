package com.packersmovers.app.ui.common

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.packersmovers.app.BuildConfig

private val ALL_DOCS = listOf(
    "receipt" to "Receipt",
    "quotation" to "Quotation",
    "consignment-note" to "Consignment Note",
    "packing-list" to "Packing List",
    "invoice" to "Invoice",
    "money-receipt" to "Payment Receipt",
)

/**
 * Row of "open in browser" links for a booking's printable documents. Auth is
 * passed as a ?token= query param (see backend authMiddleware) since a plain
 * browser Intent can't carry a custom Authorization header.
 */
@Composable
fun DocumentDownloadRow(
    bookingId: String,
    docs: List<Pair<String, String>> = ALL_DOCS,
    viewModel: DocumentLinksViewModel = hiltViewModel()
) {
    val token by viewModel.token.collectAsState()
    val context = LocalContext.current

    Column {
        SectionLabel("Documents")
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            docs.forEach { (path, label) ->
                OutlinedButton(onClick = {
                    val t = token ?: return@OutlinedButton
                    val base = BuildConfig.BASE_URL.trimEnd('/')
                    val url = "$base/api/documents/booking/$bookingId/$path?token=${Uri.encode(t)}"
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                }) {
                    Text(label, style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
