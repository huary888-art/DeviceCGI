package com.huary.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.Button
import androidx.compose.material.Checkbox
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowState
import com.huary.beans.CGIType
import com.huary.manager.CGIManager
import com.huary.ui.theme.themeColor
import com.huary.ui.view.*
import java.io.File

@Composable
fun AddContent(
    isAdd: MutableState<Boolean>,
    cgiPath: MutableState<String>,
    windowState: WindowState,
    addBean: MutableState<CGIType.CGIBean?>,
    isCgiBean: MutableState<Boolean>,
    finishError: MutableState<String>
) {
    val cgiInput = remember { mutableStateOf("") }
    val nameInput = remember { mutableStateOf("") }
    val tipsInput = remember { mutableStateOf("") }
    val tagInput = remember { mutableStateOf("") }
    val getCheck = remember { mutableStateOf(true) }
    val putCheck = remember { mutableStateOf(true) }
    val add = remember { mutableStateOf(false) }
    val del = remember { mutableStateOf(false) }
    val edit = remember { mutableStateOf(false) }
    val error = remember { mutableStateOf("") }
    val tags = CGIManager.getTags().filterNotNull().toList()
    val minWidth = windowState.size.width - 800.dp
    LaunchedEffect(null) {
        addBean.value?.let {
            edit.value = it.isEdit
            cgiInput.value = it.cgi
            nameInput.value = it.name ?: ""
            tipsInput.value = it.tips ?: ""
            tagInput.value = it.tag ?: ""
            getCheck.value = it.insType == CGIManager.TYPE_GET || it.insType == CGIManager.TYPE_ALL
            putCheck.value = it.insType == CGIManager.TYPE_PUT || it.insType == CGIManager.TYPE_ALL
        }
    }

    Row(
        Modifier.fillMaxWidth().fillMaxHeight().padding(30.dp).background(Color.White, RoundedCornerShape(10.dp))
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Column(
            Modifier.width((60 + 450 + minWidth.value).dp).fillMaxHeight().padding(10.dp)
                .border(1.dp, themeColor, RoundedCornerShape(10.dp)).padding(10.dp, 20.dp)
                .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { }
        ) {
            LaunchedEffect(del.value) {
                if (del.value) {
                    val cgi = cgiInput.value
                    val cgiText = cgiPath.value + "/" + cgi.replace("//", "/")
                    val path =
                        if (cgiText.contains("?")) {
                            cgiText.split("?")[0] + ".txt"
                        } else {
                            "$cgiText.txt"
                        }
                    val file = File(path)
                    if (file.exists() && edit.value) {
                        val isDel = file.delete()
                        if (isDel) {
                            isAdd.value = false
                            del.value = false
                            isCgiBean.value = false
                            finishError.value = "删除成功"
                        } else {
                            error.value = "删除文件失败"
                            del.value = false
                        }
                    } else {
                        error.value = "CGI文件不存在"
                        del.value = false
                    }
                }
            }
            LaunchedEffect(add.value) {
                if (add.value) {
                    val cgi = cgiInput.value
                    if (cgi.isEmpty()) {
                        error.value = "请输入cgi命令"
                        return@LaunchedEffect
                    }
                    if (!(getCheck.value || putCheck.value)) {
                        error.value = "请选择get/put"
                        return@LaunchedEffect
                    }

//                    var getParams = ""
                    val cgiText = cgiPath.value + "/" + cgi.replace("//", "/")
                    val path =
                        if (cgiText.contains("?")) {
//                            getParams = cgiText.split("?")[1]
                            cgiText.split("?")[0] + ".txt"
                        } else {
                            "$cgiText.txt"
                        }
                    val file = File(path)
                    if (file.exists() && !edit.value) {
                        error.value = "CGI已存在"
                        add.value = false
                        return@LaunchedEffect
                    }
                    CGIManager.addCgiFile(
                        file,
                        cgi,
                        nameInput.value,
                        tagInput.value,
                        tipsInput.value,
                        getCheck.value,
                        putCheck.value
//                        getParams
                    )
                    isAdd.value = false
                    if (edit.value) {
                        finishError.value = "修改成功"
                    } else {
                        finishError.value = "添加成功"
                    }
                    //                val flushPath = cgiPath.value
                    //                cgiPath.value = ""
                    //                cgiPath.value = flushPath
                }
            }
            val modifier = Modifier.width(60.dp).align(Alignment.CenterHorizontally)
            Row(
                Modifier.fillMaxWidth().wrapContentHeight().padding(5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                if (error.value.isNotEmpty()) ErrorText(error.value)
                TitleBlackText("cgi:", modifier = modifier)
                BasicTextField(value = cgiInput.value,
                    modifier = Modifier.padding(10.dp)
                        .background(color = Color.White, shape = RoundedCornerShape(10.dp))
                        .border(
                            1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                        ).padding(10.dp).width(400.dp + minWidth),
                    onValueChange = {
                        if (it.toByteArray().size != it.length) return@BasicTextField
                        cgiInput.value = it
                    })
            }
            Row {
                NormalText("多通道使用")
                SelectionContainer {
                    ErrorText("ChannelID")
                }
                NormalText("作为可变ID")
            }
            Row(
                Modifier.fillMaxWidth().wrapContentHeight().padding(5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                TitleBlackText("TAG:", modifier = modifier)
                BasicTextField(value = tagInput.value,
                    modifier = Modifier.padding(10.dp)
                        .background(color = Color.White, shape = RoundedCornerShape(10.dp))
                        .border(
                            1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                        ).padding(10.dp).width(400.dp + minWidth),
                    onValueChange = {
                        if (it.length > 10) return@BasicTextField
                        tagInput.value = it
                    })
            }
            Row {
                NormalText("首页切换")
                SelectionContainer {
                    ErrorText("TAG")
                }
                NormalText("分类显示")
            }
            Row(
                Modifier.fillMaxWidth().wrapContentHeight().padding(5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                TitleBlackText("name:", modifier = modifier)
                BasicTextField(value = nameInput.value,
                    modifier = Modifier.padding(10.dp)
                        .background(color = Color.White, shape = RoundedCornerShape(10.dp))
                        .border(
                            1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                        ).padding(10.dp).width(400.dp + minWidth),
                    onValueChange = {
                        if (it.length > 40) return@BasicTextField
                        nameInput.value = it
                    })
            }
            Row(
                Modifier.fillMaxWidth().wrapContentHeight().padding(5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                TitleBlackText("tips:", modifier = modifier)
                BasicTextField(value = tipsInput.value,
                    modifier = Modifier.padding(10.dp)
                        .background(color = Color.White, shape = RoundedCornerShape(10.dp))
                        .border(
                            1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                        ).padding(10.dp).width(400.dp + minWidth),
                    onValueChange = {
                        if (it.length > 40) return@BasicTextField
                        tipsInput.value = it
                    })
            }
            Row(
                Modifier.fillMaxWidth().wrapContentHeight().padding(5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Checkbox(checked = getCheck.value, onCheckedChange = {
                    getCheck.value = it
                })
                NormalText("GET")
                Spacer(Modifier.width(50.dp))
                Checkbox(checked = putCheck.value, onCheckedChange = {
                    putCheck.value = it
                })
                NormalText("PUT")
            }
            Row(
                Modifier.fillMaxWidth().wrapContentHeight().padding(5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                ThemeButton(onClick = {
                    add.value = true
                }, text = "确定")
                Spacer(Modifier.width(50.dp))
                BackButton(onClick = {
                    isAdd.value = false
                })
                if (edit.value) {
                    Spacer(Modifier.width(50.dp))
                    RedButton(onClick = {
                        del.value = true
                    }, text = "删除")
                    Spacer(Modifier.width(50.dp))
                    ThemeButton(onClick = {
                        //打开文件
                        val cgiText = cgiPath.value + "/" + cgiInput.value.replace("//", "/")
                        val path =
                            if (cgiText.contains("?")) {
                                cgiText.split("?")[0] + ".txt"
                            } else {
                                "$cgiText.txt"
                            }
                        val file = File(path)
                        if (file.exists()) {
                            Runtime.getRuntime().exec("notepad $path")
                        } else {
                            error.value = "文件不存在"
                        }
                    }, text = "打开")
                }
            }

        }
        Column(
            modifier = Modifier.width(200.dp).fillMaxHeight().padding(10.dp)
                .border(1.dp, themeColor, RoundedCornerShape(10.dp)).padding(10.dp, 20.dp)
        ) {
            NormalText("已有TAG：")
            LazyColumn {
                items(tags) {
                    NormalText(it, modifier = Modifier.clickable {
                        tagInput.value = it
                    })
                }
            }
        }
    }
}

