package com.huary.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowState
import com.huary.ui.theme.themeColor
import com.huary.ui.view.TitleBlackText
import com.huary.ui.view.TitleText


@Composable
fun AccountContent(
    windowState: WindowState,
    account: MutableState<String>,
    pwd: MutableState<String>
) {
    val minWidth = windowState.size.width - 800.dp
    val modifier = Modifier.padding(5.dp).background(color = Color.White, shape = RoundedCornerShape(10.dp)).border(
        1.dp, themeColor, shape = RoundedCornerShape(10.dp)
    ).padding(10.dp).width(250.dp + minWidth / 2)
    Row(
        Modifier.fillMaxWidth().wrapContentHeight().padding(5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        TitleBlackText("账号:")
        BasicTextField(value = account.value,
            modifier = modifier,
            onValueChange = {
                if (it.length > 30) return@BasicTextField
                if (it.toByteArray().size != it.length) return@BasicTextField
                account.value = it
            })
        Spacer(modifier = Modifier.width(30.dp))
        TitleBlackText("密码:")
        BasicTextField(value = pwd.value,
            modifier = modifier,
            maxLines = 1,
            onValueChange = {
                if (it.length > 15) return@BasicTextField
                pwd.value = it
            })
    }


}