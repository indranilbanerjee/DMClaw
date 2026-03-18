package ai.dmclaw.app.ui

import androidx.compose.runtime.Composable
import ai.dmclaw.app.MainViewModel
import ai.dmclaw.app.ui.chat.ChatSheetContent

@Composable
fun ChatSheet(viewModel: MainViewModel) {
  ChatSheetContent(viewModel = viewModel)
}
