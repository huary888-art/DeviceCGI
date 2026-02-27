package com.huary.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.WindowState
import com.huary.beans.CGIType
import com.huary.ui.theme.themeColor
import com.huary.ui.view.BackButton
import com.huary.ui.view.NormalWhiteText
import com.huary.ui.view.SubTitleBlackText
import com.huary.ui.view.ThemeButton
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.BodyProgress.Plugin.install
import io.ktor.client.plugins.websocket.*
import io.ktor.client.request.*
import java.awt.Toolkit
import java.awt.datatransfer.Clipboard
import java.awt.datatransfer.StringSelection
import java.net.http.WebSocket


@Composable
fun GET_UI(
    bean: MutableState<CGIType.CGIBean?>,
    ip: MutableState<String>,
    windowState: WindowState,
    token: String,
    isAdd: MutableState<Boolean>,
    addBean: MutableState<CGIType.CGIBean?>
) {
    val minHeight = windowState.size.height - 600.dp
    if (ip.value.isEmpty()) {
        NoIP(bean)
    } else {
        val result = remember { mutableStateOf("") }
        val search = remember { mutableStateOf("") }
        val address: String = getAddress(bean.value!!, ip.value)
        LaunchedEffect(bean.value) {
            println(address)
            try {
                val response = HttpClient().use {
                    it.get(address) {
                        header("authorization", token)
                    }
                }
                result.value = response.body()
            } catch (e: Exception) {
                result.value = e.message ?: "${e.javaClass}"
            }
        }
        Column(
            Modifier.fillMaxWidth().fillMaxHeight().padding(40.dp)
                .background(Color.White, RoundedCornerShape(10.dp))
                .border(1.dp, themeColor, RoundedCornerShape(10.dp)).padding(10.dp)
        ) {
            BasicTextField(
                value = search.value,
                modifier = Modifier.padding(10.dp)
                    .background(color = Color.White, shape = RoundedCornerShape(10.dp))
                    .border(
                        1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                    ).padding(10.dp).fillMaxWidth(),
                onValueChange = {
                    search.value = it
                }, singleLine = true
            )
            SubTitleBlackText(
                "GET $address",
                modifier = Modifier.padding(10.dp, 0.dp).background(Color.Transparent).padding(5.dp)
            )
            SelectionContainer {
                if (search.value.isEmpty()) {
                    Text(
                        result.value,
                        modifier = Modifier.fillMaxWidth().height(300.dp + minHeight).padding(5.dp)
                            .verticalScroll(rememberScrollState())
                    )
                } else {
                    val array = result.value.split(search.value)
                    if (array.size > 1) {
                        Text(
                            text = buildAnnotatedString {
                                append(array[0])
                                for (i in 1 until array.size) {
                                    withStyle(
                                        style = SpanStyle(
                                            color = Color.Red,
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    ) {
                                        append(search.value)
                                    }
                                    append(array[i])
                                }
                            }, modifier = Modifier.fillMaxWidth().height(300.dp + minHeight).padding(5.dp)
                                .verticalScroll(rememberScrollState())
                        )
                    } else {
                        Text(
                            result.value,
                            modifier = Modifier.fillMaxWidth().height(300.dp + minHeight).padding(5.dp)
                                .verticalScroll(rememberScrollState())
                        )
                    }
                }
            }
            Row {
                ThemeButton(onClick = {
                    val clipboard: Clipboard = Toolkit.getDefaultToolkit().systemClipboard
                    clipboard.setContents(StringSelection(result.value), null)
                }, modifier = Modifier.padding(20.dp, 0.dp), text = "复制")
//                ThemeButton(onClick = {
//
////                    Runtime.getRuntime().exec("notepad ${result.value}")
//                }, modifier = Modifier.padding(20.dp, 0.dp), text = "打开")
                BackButton(onClick = {
                    bean.value = null
                }, modifier = Modifier.padding(20.dp, 0.dp))
                if (bean.value!!.isAdd) {
                    ThemeButton(onClick = {
                        addBean.value = bean.value!!
                        bean.value = null
                        isAdd.value = true
                    }, modifier = Modifier.padding(20.dp, 0.dp), text = "新增")
                }
                if (result.value.isNotEmpty()) {
                    ThemeButton(onClick = {
                        val xml =
                            result.value.replace(" ", "").replace("\n", "").replace("\r", "").replace("\t", "").replace("\n", "").replace("><", ">\n<")
                        val format = xml.split("\n")
                        val sb = StringBuffer()
                        var index = 0
                        format.forEach {
                            when {
                                it.contains("xmlversion") -> {
                                    sb.append(it).append("\n")
                                }

                                it.indexOf("<") == it.lastIndexOf("<") -> { //只有一个
                                    if (it.contains("</")) {
                                        index--
                                        for (i in 0 until index) {
                                            sb.append("    ")
                                        }
                                        sb.append(it).append("\n")
                                    } else {
                                        for (i in 0 until index) {
                                            sb.append("    ")
                                        }
                                        index++
                                        sb.append(it).append("\n")
                                    }
                                }
                                else -> {
                                    for (i in 0 until index) {
                                        sb.append("    ")
                                    }
                                    sb.append(it).append("\n")
                                }
                            }
                        }
                        result.value = sb.toString()
                    }, modifier = Modifier.padding(20.dp, 0.dp), text = "格式化")
                }
//                if (result.value.isNotEmpty()) {
//                    Button(onClick = {
//                        val map = XmlUtil.multilayerXmlToMap(result.value)
//                        result.value = map.toString()
//                    }, modifier = Modifier.padding(20.dp, 0.dp)) {
//                        Text("toMap")
//                    }
//                }
            }
        }
    }
}

fun getAddress(bean: CGIType.CGIBean, ip: String): String {
    var address = ""
    address += bean.cgi
    address = address.replace("ChannelID", bean.channelID?.toString() ?: "0", true)
        .replace("//", "/")
    if (address.startsWith("/")) {
        address = address.substring(1)
    }
    var http = if (ip.startsWith("http"))
        ip
    else
        "http://${ip}"
    if (!http.endsWith("/")) {
        http += "/"
    }
    address = http + address
    return address
}

@Composable
fun PUT_UI(
    bean: MutableState<CGIType.CGIBean?>,
    ip: MutableState<String>,
    windowState: WindowState,
    token: String,
    isAdd: MutableState<Boolean>,
    addBean: MutableState<CGIType.CGIBean?>
) {
    val minHeight = windowState.size.height - 600.dp
    if (ip.value.isEmpty()) {
        NoIP(bean)
    } else {
        val result = remember { mutableStateOf("") }
        val putParams = remember { mutableStateOf(bean.value!!.putParams) }
        val request = remember { mutableStateOf(0) }
        val address = getAddress(bean.value!!, ip.value)
        LaunchedEffect(request.value) {
            if (request.value != 0) {
                try {
                    val httpClient = HttpClient()
                    val response = httpClient.put {
                        url(address)
                        header("authorization", token)
                        setBody(putParams.value)
                    }
                    result.value = response.body()
                } catch (e: Exception) {
                    result.value = e.message ?: "${e.javaClass}"
                }
            }
        }
        Column(
            Modifier.fillMaxWidth().fillMaxHeight().padding(40.dp)
                .background(Color.White, RoundedCornerShape(10.dp))
                .border(1.dp, themeColor, RoundedCornerShape(10.dp)).padding(10.dp)
        ) {
            SubTitleBlackText(
                "PUT $address",
                modifier = Modifier.padding(10.dp, 0.dp).background(Color.Transparent).padding(5.dp)
            )
            if (request.value != 0) {
                SelectionContainer {
                    Text(
                        result.value,
                        modifier = Modifier.fillMaxWidth().height(300.dp + minHeight).padding(5.dp)
                            .verticalScroll(rememberScrollState())
                    )
                }
            } else {
                BasicTextField(
                    value = putParams.value,
                    onValueChange = {
                        putParams.value = it
                    },
                    modifier = Modifier.fillMaxWidth().height(300.dp).padding(5.dp)
                        .verticalScroll(rememberScrollState())
                )
            }
            Row {
                ThemeButton(onClick = {
                    request.value++
                }, modifier = Modifier.padding(20.dp, 0.dp), text = "请求")
                BackButton(onClick = {
                    if (request.value != 0) {
                        request.value = 0
                    } else {
                        bean.value = null
                    }
                }, modifier = Modifier.padding(20.dp, 0.dp))
                if (bean.value!!.isAdd) {
                    ThemeButton(onClick = {
                        addBean.value = bean.value!!
                        bean.value = null
                        isAdd.value = true
                    }, modifier = Modifier.padding(20.dp, 0.dp), text = "新增")
                }
//                if (result.value.isNotEmpty()) {
//                    Button(onClick = {
//                        val map = XmlUtil.multilayerXmlToMap(result.value)
//                        result.value = map.toString()
//                    }, modifier = Modifier.padding(20.dp, 0.dp)) {
//                        Text("toMap")
//                    }
//                }
            }
        }
    }
}


@Composable
fun NoIP(bean: MutableState<CGIType.CGIBean?>) {
    Column(
        Modifier.fillMaxWidth().fillMaxHeight().padding(50.dp).background(Color.White, RoundedCornerShape(10.dp))
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        SubTitleBlackText(
            "输入设备IP",
            modifier = Modifier.padding(10.dp, 0.dp).background(Color.Transparent).padding(5.dp)
        )
        BackButton(onClick = {
            bean.value = null
        })
    }
}


