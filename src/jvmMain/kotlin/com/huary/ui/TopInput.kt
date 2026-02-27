package com.huary.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.Checkbox
import androidx.compose.material.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowState
import com.huary.ui.theme.themeColor
import com.huary.ui.view.BackButton
import com.huary.ui.view.ThemeButton
import com.huary.ui.view.TitleBlackText
import compose.icons.FeatherIcons
import compose.icons.feathericons.Grid
import compose.icons.feathericons.List
import compose.icons.feathericons.Tag
import compose.icons.feathericons.Type

@Composable
fun TopInput(
    ip: MutableState<String>,
    search: MutableState<String>,
    isLogin: MutableState<Boolean>,
    isCgiBean: MutableState<Boolean>,
    windowState: WindowState,
    listStyle: MutableState<Boolean>,
    typeStyle: MutableState<Boolean>,
    saveConfig: MutableState<Boolean>,
    errorGet: MutableState<Boolean>,
    isRequest: MutableState<Boolean>,
) {
    val minWidth = windowState.size.width - 800.dp
    Row(
        Modifier.fillMaxWidth().wrapContentHeight().padding(5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        if (isCgiBean.value) {
            Icon(
                if (listStyle.value) FeatherIcons.List else FeatherIcons.Grid,
                contentDescription = "",
                tint = Color.Black,
                modifier = Modifier.clickable { listStyle.value = !listStyle.value }.padding(10.dp, 0.dp)
            )
        } else {
            Icon(
                if (typeStyle.value) FeatherIcons.Type else FeatherIcons.Tag,
                contentDescription = "",
                tint = Color.Black,
                modifier = Modifier.clickable { typeStyle.value = !typeStyle.value }.padding(10.dp, 0.dp)
            )
        }
        TitleBlackText("ip:")
        BasicTextField(value = ip.value,
            modifier = Modifier.padding(5.dp).background(color = Color.White, shape = RoundedCornerShape(10.dp)).border(
                1.dp, themeColor, shape = RoundedCornerShape(10.dp)
            ).padding(10.dp).width(220.dp + minWidth / 2),
            onValueChange = {
                if (it.length > 30) return@BasicTextField
                if (it.toByteArray().size != it.length) return@BasicTextField
                ip.value = it
            })
        if (isCgiBean.value) {
            Spacer(modifier = Modifier.width(20.dp))
            TitleBlackText("搜索:")
            BasicTextField(value = search.value,
                modifier = Modifier.padding(5.dp).background(color = Color.White, shape = RoundedCornerShape(10.dp))
                    .border(
                        1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                    ).padding(10.dp).width(180.dp + minWidth / 2),
                maxLines = 1,
                onValueChange = {
                    if (it.length > 15) return@BasicTextField
                    search.value = it
                })
            BackButton(onClick = { isCgiBean.value = false }, modifier = Modifier.padding(10.dp, 0.dp))
        } else {
            Spacer(modifier = Modifier.width(20.dp))
            Checkbox(
                isLogin.value,
                onCheckedChange = {
                    isLogin.value = it
                },
            )
            TitleBlackText("密码")
            Spacer(modifier = Modifier.width(20.dp))
            Checkbox(
                isRequest.value,
                onCheckedChange = {
                    isRequest.value = it
                },
            )
            TitleBlackText("请求")
            Spacer(modifier = Modifier.width(10.dp))
            ThemeButton(onClick = {
                saveConfig.value = true
            }, modifier = Modifier.padding(10.dp, 0.dp), text = "保存设置")
            ThemeButton(onClick = {
                errorGet.value = true
            }, modifier = Modifier.padding(10.dp, 0.dp), text = "错误拉取")
        }
    }

}