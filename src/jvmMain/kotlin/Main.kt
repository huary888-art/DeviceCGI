import androidx.compose.material.Icon
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.FrameWindowScope
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.huary.ui.App
import compose.icons.FeatherIcons
import compose.icons.feathericons.Code
import java.awt.Dimension


fun main() = application {
    val windowState = rememberWindowState()
    windowState.size = DpSize(width = 800.dp, height = 600.dp)
    Window(
        onCloseRequest = ::exitApplication,
        title = "DeviceCGI",
        resizable = true,
        state = windowState,
        icon = painterResource("codio.svg")
    ) {
        setMinSize()
        App(windowState)
    }
}

fun FrameWindowScope.setMinSize() {
    window.minimumSize = Dimension(800, 600)
}