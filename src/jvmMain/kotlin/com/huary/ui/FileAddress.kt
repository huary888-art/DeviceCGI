package com.huary.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowState
import com.huary.beans.CGIType
import com.huary.ui.theme.themeColor
import com.huary.ui.view.NormalText
import com.huary.ui.view.NormalWhiteText
import com.huary.ui.view.ThemeButton
import java.io.File

@Composable
fun FileAddress(
    cgiPath: MutableState<String>,
    isAdd: MutableState<Boolean>,
    addBean: MutableState<CGIType.CGIBean?>,
    windowState: WindowState,
    copyCGI: MutableState<Boolean>
) {
    Row {
        NormalText(
            cgiPath.value,
            modifier = Modifier.width(windowState.size.width - 200.dp).wrapContentHeight().padding(5.dp)
                .background(color = Color.White, shape = RoundedCornerShape(10.dp)).border(
                    1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                ).padding(10.dp)
        )
        val file = File(cgiPath.value)
        val hasCgi = !file.exists() || file.listFiles() == null || file.listFiles()?.isEmpty() == true
        if (hasCgi) {
            ThemeButton(onClick = {
                copyCGI.value = true
            }, modifier = Modifier.padding(10.dp, 0.dp).width(180.dp), text = "导入原始CGI")
        } else {
            ThemeButton(onClick = {
                addBean.value = null
                isAdd.value = true
            }, modifier = Modifier.padding(10.dp, 0.dp).width(180.dp), text = "添加CGI")
        }
    }
}