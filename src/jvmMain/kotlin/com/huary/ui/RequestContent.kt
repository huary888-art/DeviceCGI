package com.huary.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowState
import com.huary.beans.CGIType
import com.huary.manager.CGIManager
import com.huary.ui.theme.themeColor
import com.huary.ui.view.GetTextButton
import com.huary.ui.view.PutTextButton


@Composable
fun RequestContent(
    network: MutableState<CGIType.CGIBean?>,
    windowState: WindowState
) {
    val width = windowState.size.width - 800.dp
    val cgi = remember { mutableStateOf("") }
    Row {
        BasicTextField(value = cgi.value,
            modifier = Modifier.padding(5.dp).background(color = Color.White, shape = RoundedCornerShape(10.dp))
                .border(
                    1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                ).padding(10.dp).width(400.dp + width),
            maxLines = 1,
            onValueChange = {
                cgi.value = it
            })
        GetTextButton(onClick = {
            network.value =
                CGIType.CGIBean(
                    cgi.value,
                    null,
                    CGIManager.TYPE_ALL,
                    "",
                    "",
                    "",
                    CGIManager.TYPE_GET,
                    null,
                    isAdd = true
                )
        }, modifier = Modifier.padding(10.dp, 0.dp))
        PutTextButton(onClick = {
            network.value =
                CGIType.CGIBean(
                    cgi.value,
                    null,
                    CGIManager.TYPE_ALL,
                    "",
                    "",
                    "",
                    CGIManager.TYPE_PUT,
                    null,
                    isAdd = true
                )
        }, modifier = Modifier.padding(10.dp, 0.dp))
    }

}