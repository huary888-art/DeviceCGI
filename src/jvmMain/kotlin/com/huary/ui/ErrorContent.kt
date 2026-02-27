package com.huary.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.Checkbox
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.huary.beans.Bean
import com.huary.beans.InfoBean
import com.huary.manager.CGIManager
import com.huary.manager.ConfigManager
import com.huary.ui.theme.themeColor
import com.huary.ui.view.*
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import kotlinx.coroutines.delay
import java.awt.Toolkit
import java.awt.datatransfer.Clipboard
import java.awt.datatransfer.StringSelection
import java.text.SimpleDateFormat
import java.util.TreeMap


@Composable
fun ErrorGetContent(errorGet: MutableState<Boolean>) {
    val errorQuest = remember { mutableStateOf(false) }
    val account = remember { mutableStateOf(ConfigManager.getConfig("errorAccount") ?: "") }
    val did = remember { mutableStateOf(ConfigManager.getConfig("errorDid") ?: "") }
    val errorResult = remember { mutableStateOf("") }
    val check = remember { mutableStateOf(CGIManager.api1) }
    val checkPp = remember { mutableStateOf(0) }
    val check0 = remember { mutableStateOf(true) }
    val check1 = remember { mutableStateOf(false) }
    val check2 = remember { mutableStateOf(false) }
    val check3 = remember { mutableStateOf(false) }

    val check4 = remember { mutableStateOf(false) }
    val check5 = remember { mutableStateOf(false) }
    val check6 = remember { mutableStateOf(false) }
    val check7 = remember { mutableStateOf(false) }

    val checkAll = remember { mutableStateOf(true) }
    val checkAndroid = remember { mutableStateOf(false) }
    val checkIos = remember { mutableStateOf(false) }

    val bean = remember { mutableMapOf<Long, String>() }
    val start = remember { mutableStateOf("") }
    val end = remember { mutableStateOf("") }

    val serviceState = remember { mutableStateOf(false) }
    val keyState = remember { mutableStateOf("") }
    val jsonState = remember { mutableStateOf("") }

    val infoState = remember { mutableStateListOf<InfoBean>() }

    val toastState = remember { mutableStateOf("") }
    LaunchedEffect(toastState.value) {
        if (toastState.value.trim().isNotEmpty()) {
            delay(1000)
            toastState.value = ""
        }
    }
    LaunchedEffect(errorQuest.value) {
        if (errorQuest.value) {
            if (account.value.trim().isNotEmpty() /*&& did.value.isNotEmpty()*/) {
                try {
                    val url = if (did.value.trim()
                            .isNotEmpty()
                    ) "${check.value}?sn=4BED294759948BF1AF0F15AF3F09687C&account=${account.value.trim()}&did=${did.value.trim()}"
                    else "${check.value.trim()}?sn=4BED294759948BF1AF0F15AF3F09687C&account=${account.value.trim()}"
                    println(url)
                    val response = HttpClient().use {
                        it.get(url)
                    }

                    val result: String = response.body()
                    println(result)
                    jsonState.value = result
                    val moshi = Moshi.Builder().addLast(KotlinJsonAdapterFactory()).build()
                    val jsonAdapter = moshi.adapter(Bean::class.java)
                    val json = jsonAdapter.fromJson(result)
                    if (json?.code == 200) {
                        if (json.data == null || json.data.entries.isEmpty()) {
                            errorQuest.value = false
                            errorResult.value = ""
                            toastState.value = "无数据"
                        } else {
                            ConfigManager.saveConfig("errorAccount", account.value)
                            ConfigManager.saveConfig("errorDid", did.value)
                            saveAllData(account, did, json, bean, errorResult)
                            errorQuest.value = false
                            saixuan(checkPp, start, end, account, did, keyState, bean, errorResult, infoState)
                        }
                    } else {
                        errorQuest.value = false
                        errorResult.value = ""
                        toastState.value = json?.error ?: json?.message ?: "解析错误"
                    }
                } catch (e: Exception) {
                    errorQuest.value = false
                    errorResult.value = ""
                    toastState.value = e.message ?: "请求错误"
                }
            } else {
                errorQuest.value = false
                toastState.value = "请填写拉取错误信息的账号"
            }
        }
    }
    Box {
        Column(
            Modifier.fillMaxWidth().fillMaxHeight().background(Color.White, RoundedCornerShape(10.dp)).padding(10.dp)
        ) {
            TitleBlackCenterText(
                "错误信息拉取",
                modifier = Modifier.fillMaxWidth().wrapContentHeight().padding(5.dp, 0.dp).background(Color.Transparent)
                    .padding(5.dp)
            )
            Column {
                Row(
                    Modifier.fillMaxWidth().wrapContentHeight(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    NormalText(
                        "当前服务器：${
                            when {
                                check0.value -> "国内测试服"
                                check1.value -> "国内正式服"
                                check2.value -> "国际测试服"
                                check3.value -> "国际正式服"
                                check4.value -> "欧洲测试服"
                                check5.value -> "欧洲正式服"
                                check6.value -> "美洲测试服"
                                check7.value -> "美洲正式服"
                                else -> "无"
                            }
                        }"
                    )
                    Spacer(Modifier.width(20.dp))
                    Checkbox(serviceState.value, onCheckedChange = { serviceState.value = !serviceState.value })
                    NormalText("选择")
                }
                if (serviceState.value) {
                    Row(
                        Modifier.fillMaxWidth().wrapContentHeight(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Checkbox(
                            check0.value,
                            onCheckedChange = {
                                if (check0.value) return@Checkbox
                                check0.value = true

                                check1.value = false
                                check2.value = false
                                check3.value = false
                                check4.value = false
                                check5.value = false
                                check6.value = false
                                check7.value = false
                                check.value = CGIManager.api1
                                serviceState.value = false
                            },
                        )
                        TitleBlackText("国内测试服")
                        Checkbox(
                            check1.value,
                            onCheckedChange = {
                                if (check1.value) return@Checkbox
                                check1.value = true

                                check0.value = false
                                check2.value = false
                                check3.value = false
                                check4.value = false
                                check5.value = false
                                check6.value = false
                                check7.value = false
                                check.value = CGIManager.api2
                                serviceState.value = false
                            },
                        )
                        TitleBlackText("国内正式服")
                        Checkbox(
                            check2.value,
                            onCheckedChange = {
                                if (check2.value) return@Checkbox
                                check2.value = true

                                check0.value = false
                                check1.value = false
                                check3.value = false
                                check4.value = false
                                check5.value = false
                                check6.value = false
                                check7.value = false
                                check.value = CGIManager.api3
                                serviceState.value = false
                            },
                        )
                        TitleBlackText("国际测试服")
                        Checkbox(
                            check3.value,
                            onCheckedChange = {
                                if (check3.value) return@Checkbox
                                check3.value = true

                                check0.value = false
                                check1.value = false
                                check2.value = false
                                check4.value = false
                                check5.value = false
                                check6.value = false
                                check7.value = false
                                check.value = CGIManager.api4
                                serviceState.value = false
                            },
                        )
                        TitleBlackText("国际正式服")
                    }

                    Row(
                        Modifier.fillMaxWidth().wrapContentHeight(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Checkbox(
                            check4.value,
                            onCheckedChange = {
                                if (check4.value) return@Checkbox
                                check4.value = true

                                check0.value = false
                                check1.value = false
                                check2.value = false
                                check3.value = false
                                check5.value = false
                                check6.value = false
                                check7.value = false
                                check.value = CGIManager.api5
                                serviceState.value = false
                            },
                        )
                        TitleBlackText("欧洲测试服")
                        Checkbox(
                            check5.value,
                            onCheckedChange = {
                                if (check5.value) return@Checkbox
                                check5.value = true

                                check0.value = false
                                check1.value = false
                                check2.value = false
                                check3.value = false
                                check4.value = false
                                check6.value = false
                                check7.value = false
                                check.value = CGIManager.api6
                                serviceState.value = false
                            },
                        )
                        TitleBlackText("欧洲正式服")
                        Checkbox(
                            check6.value,
                            onCheckedChange = {
                                if (check6.value) return@Checkbox
                                check6.value = true

                                check0.value = false
                                check1.value = false
                                check2.value = false
                                check3.value = false
                                check4.value = false
                                check5.value = false
                                check7.value = false
                                check.value = CGIManager.api7
                                serviceState.value = false
                            },
                        )
                        TitleBlackText("美洲测试服")
                        Checkbox(
                            check7.value,
                            onCheckedChange = {
                                if (check7.value) return@Checkbox
                                check7.value = true

                                check0.value = false
                                check1.value = false
                                check2.value = false
                                check3.value = false
                                check4.value = false
                                check5.value = false
                                check6.value = false
                                check.value = CGIManager.api8
                                serviceState.value = false
                            },
                        )
                        TitleBlackText("美洲正式服")
                    }
                }
            }

            Row(
                Modifier.fillMaxWidth().wrapContentHeight(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                SubTitleBlackText(
                    "账号:", modifier = Modifier.padding(10.dp, 0.dp).background(Color.Transparent).padding(5.dp)
                )
                Box {
                    BasicTextField(
                        value = account.value,
                        modifier = Modifier.padding(10.dp).width(250.dp)
                            .background(color = Color.White, shape = RoundedCornerShape(10.dp)).border(
                                1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                            ).padding(10.dp).fillMaxWidth(),
                        onValueChange = {
                            account.value = it
                        },
                        singleLine = true
                    )
                    if (account.value.isEmpty()) {
                        NormalText(
                            "必填",
                            modifier = Modifier.padding(20.dp, 20.dp, 0.dp, 0.dp).wrapContentWidth(),
                            color = Color.Red
                        )
                    }
                }
                SubTitleBlackText(
                    "DID:", modifier = Modifier.padding(10.dp, 0.dp).background(Color.Transparent).padding(5.dp)
                )
                BasicTextField(
                    value = did.value,
                    modifier = Modifier.padding(10.dp).width(250.dp)
                        .background(color = Color.White, shape = RoundedCornerShape(10.dp)).border(
                            1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                        ).padding(10.dp).fillMaxWidth(),
                    onValueChange = {
                        did.value = it
                    },
                    singleLine = true
                )
            }
            Row(
                Modifier.fillMaxWidth().wrapContentHeight(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                ThemeButton({
                    errorQuest.value = true
                }, "拉取")
                Spacer(Modifier.size(20.dp))
                ThemeButton({
                    errorGet.value = false
                }, "取消")
                val copyText = remember { mutableStateOf("复制") }
                if (bean.isNotEmpty()) {
                    Spacer(Modifier.size(20.dp))
                    ThemeButton({
                        val clipboard: Clipboard = Toolkit.getDefaultToolkit().systemClipboard
                        val text = StringBuffer()
                        text.append(errorResult.value)
                        infoState.forEach { text.append("${it.time}\n");text.append("${it.error}\n") }
                        clipboard.setContents(StringSelection(text.toString()), null)
                        toastState.value = "复制成功"
                    }, copyText.value)
                    Spacer(Modifier.size(20.dp))
                    Checkbox(
                        checkAll.value,
                        onCheckedChange = {
                            if (checkPp.value == 0) return@Checkbox
                            checkAll.value = true
                            checkAndroid.value = false
                            checkIos.value = false
                            checkPp.value = 0
                            saixuan(checkPp, start, end, account, did, keyState, bean, errorResult, infoState)
                        },
                    )
                    TitleBlackText("全部")
                    Spacer(Modifier.size(20.dp))
                    Checkbox(
                        checkAndroid.value,
                        onCheckedChange = {
                            if (checkPp.value == 1) return@Checkbox
                            checkAll.value = false
                            checkAndroid.value = true
                            checkIos.value = false
                            checkPp.value = 1
                            saixuan(checkPp, start, end, account, did, keyState, bean, errorResult, infoState)
                        },
                    )
                    TitleBlackText("Android")
                    Checkbox(
                        checkIos.value,
                        onCheckedChange = {
                            if (checkPp.value == 2) return@Checkbox
                            checkAll.value = false
                            checkAndroid.value = false
                            checkIos.value = true
                            checkPp.value = 2
                            saixuan(checkPp, start, end, account, did, keyState, bean, errorResult, infoState)
                        },
                    )
                    TitleBlackText("IOS")
                    Spacer(Modifier.size(20.dp))
                    ThemeButton(onClick = {
                        errorResult.value = jsonState.value
                    }, "Json")
                }
            }
            if (bean.isNotEmpty()) {
                Row(
                    Modifier.fillMaxWidth().wrapContentHeight(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Box {
                        BasicTextField(
                            value = start.value,
                            modifier = Modifier.padding(5.dp).width(200.dp)
                                .background(color = Color.White, shape = RoundedCornerShape(10.dp)).border(
                                    1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                                ).padding(10.dp).fillMaxWidth(),
                            onValueChange = {
                                start.value = it
                            },
                            singleLine = true,
                        )
                        if (start.value.isEmpty()) {
                            NormalText(
                                "开始:yyyy-MM-dd HH:mm",
                                modifier = Modifier.padding(20.dp, 14.dp, 0.dp, 0.dp).wrapContentWidth(),
                                color = Color.Gray
                            )
                        }
                    }
                    Spacer(Modifier.size(5.dp))
                    NormalText("至")
                    Spacer(Modifier.size(5.dp))
                    Box {
                        BasicTextField(
                            value = end.value,
                            modifier = Modifier.padding(5.dp).width(200.dp)
                                .background(color = Color.White, shape = RoundedCornerShape(10.dp)).border(
                                    1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                                ).padding(10.dp).fillMaxWidth(),
                            onValueChange = {
                                end.value = it
                            },
                            singleLine = true
                        )
                        if (end.value.isEmpty()) {
                            NormalText(
                                "结束:yyyy-MM-dd HH:mm",
                                modifier = Modifier.padding(20.dp, 15.dp, 0.dp, 0.dp).wrapContentWidth(),
                                color = Color.Gray
                            )
                        }
                    }
                    Spacer(Modifier.size(5.dp))
                    Box {
                        BasicTextField(
                            value = keyState.value,
                            modifier = Modifier.padding(5.dp).width(200.dp)
                                .background(color = Color.White, shape = RoundedCornerShape(10.dp)).border(
                                    1.dp, themeColor, shape = RoundedCornerShape(10.dp)
                                ).padding(10.dp).fillMaxWidth(),
                            onValueChange = {
                                keyState.value = it
                            },
                            singleLine = true
                        )
                        if (keyState.value.isEmpty()) {
                            NormalText(
                                "过滤 空格隔开",
                                modifier = Modifier.padding(20.dp, 15.dp, 0.dp, 0.dp).wrapContentWidth(),
                                color = Color.Gray
                            )
                        }
                    }
                    Spacer(Modifier.size(5.dp))
                    ThemeButton({
                        saixuan(checkPp, start, end, account, did, keyState, bean, errorResult, infoState)
                    }, "筛选")
                }
            }
            if (errorResult.value.isNotEmpty()) {
                Row(Modifier.padding(10.dp,0.dp)) {
                    SelectionContainer(
                        modifier = Modifier.verticalScroll(rememberScrollState()).wrapContentHeight().wrapContentWidth()
                    ) {
                        NormalText(
                            text = errorResult.value,
                            modifier = Modifier.wrapContentWidth().padding(10.dp, 0.dp)
                        )
                    }
                    Spacer(Modifier.width(20.dp))
                    Icon(
                        Icons.Rounded.KeyboardArrowDown, "", tint = Color.Black, modifier = Modifier.clickable {
                            infoState.forEach { it.status.value = true }
                        })
                    Spacer(Modifier.width(20.dp))
                    Icon(
                        Icons.Rounded.KeyboardArrowUp, "", tint = Color.Black, modifier = Modifier.clickable {
                            infoState.forEach { it.status.value = false }
                        })

                }
                if (infoState.isNotEmpty()) {
                    val scrollState = rememberScrollState(0)
                    Row {
                        VerticalScrollbar(
                            modifier = Modifier.align(Alignment.CenterVertically).fillMaxHeight().width(10.dp),
                            adapter = rememberScrollbarAdapter(scrollState)
                        )
                        SelectionContainer(modifier = Modifier.verticalScroll(scrollState).fillMaxSize()) {
                            Column {
                                infoState.forEach { bean ->
                                    Column(
                                        Modifier.padding(10.dp).background(
                                            Color(0xffF3F4F5), shape = RoundedCornerShape(10.dp)
                                        ).padding(10.dp,5.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            NormalText(text = bean.time, modifier = Modifier.padding(10.dp, 0.dp))
                                            Spacer(Modifier.width(20.dp))
                                            Icon(if (bean.status.value) {
                                                Icons.Rounded.KeyboardArrowDown
                                            } else {
                                                Icons.Rounded.KeyboardArrowUp
                                            }, "", tint = Color.Black, modifier = Modifier.clickable {
                                                bean.status.value = !bean.status.value
                                            })
                                            Spacer(Modifier.width(20.dp))
                                            Icon(Icons.Rounded.PlayArrow,
                                                "",
                                                tint = Color.Black,
                                                modifier = Modifier.clickable {
                                                    val clipboard: Clipboard =
                                                        Toolkit.getDefaultToolkit().systemClipboard
                                                    val text = StringBuffer()
                                                    text.append("${bean.time}\n");text.append("${bean.error}\n")
                                                    clipboard.setContents(StringSelection(text.toString()), null)
                                                    toastState.value = "复制成功"
                                                })
                                        }
                                        if (bean.status.value) NormalText(
                                            text = bean.error, modifier = Modifier.padding(10.dp, 0.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Spacer(Modifier.size(20.dp))
                }
            }
        }
        if (toastState.value.isNotEmpty()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize().padding(50.dp)
            ) {
                ErrorText(
                    toastState.value,
                    modifier = Modifier.wrapContentSize().padding(10.dp, 0.dp)
                        .background(Color(0x99000000), shape = RoundedCornerShape(10.dp)).padding(20.dp, 10.dp)
                )
            }

        }
    }
}


private fun saixuan(
    saixuan: MutableState<Int>,
    start: MutableState<String>,
    end: MutableState<String>,
    account: MutableState<String>,
    did: MutableState<String>,
    keyState: MutableState<String>,
    bean: MutableMap<Long, String>,
    errorResult: MutableState<String>,
    infoState: SnapshotStateList<InfoBean>
) {
    infoState.clear()
    val dataFormat = SimpleDateFormat("yyyy-MM-dd HH:mm")
    val longStart = try {
        dataFormat.parse(start.value).time
    } catch (e: Exception) {
        0L
    }
    val longEnd = try {
        dataFormat.parse(end.value).time
    } catch (e: Exception) {
        0L
    }
    val format = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
    val parse = StringBuffer()
    val keyBean = TreeMap<Long, String>(Comparator.reverseOrder())
    when (keyState.value) {
        "" -> {
            keyBean.putAll(bean)
        }

        else -> {
            val keys = keyState.value.split(" ")
            keyBean.putAll(bean.filter {
                isConnect(it.value, keys)
            })
        }
    }
    val copyBean = TreeMap<Long, String>(Comparator.reverseOrder())
    when (saixuan.value) {
        1 -> {
            copyBean.putAll(keyBean.filter { it.value.contains("Android") })
        }

        2 -> {
            copyBean.putAll(keyBean.filter { !it.value.contains("Android") })
        }

        else -> {
            copyBean.putAll(keyBean)
        }
    }
    when {
        longStart == 0L && longEnd == 0L -> {
            //两个为0 不过滤
            if (did.value.isNotEmpty()) parse.append("${account.value}-${did.value}")
            else parse.append(account.value)
            parse.append("共${copyBean.size}条数据\n\n")
            copyBean.forEach { (time, error) ->
                infoState.add(
                    InfoBean(
                        format.format(time),
                        "\n${error}\n",
                        mutableStateOf(true)
                    )
                )
//                parse.append(format.format(time))
//                parse.append("\n")
//                parse.append(error)
//                parse.append("\n\n")
            }
        }

        longEnd == 0L -> {
            val result = copyBean.filter { it.key > longStart }
            parse.append("${account.value}-${did.value} 筛选 ${start.value}开始")
            parse.append("共${result.size}条数据\n\n")
            //结束为0，不判断
            result.forEach { (time, error) ->
                infoState.add(
                    InfoBean(
                        format.format(time),
                        "\n${error}\n",
                        mutableStateOf(true)
                    )
                )
//                parse.append(format.format(time))
//                parse.append("\n")
//                parse.append(error)
//                parse.append("\n\n")
            }
        }

        else -> {
            val result = copyBean.filter { it.key in longStart..longEnd }
            parse.append("${account.value}-${did.value} 筛选 ${start.value}到${end.value}")
            parse.append("共${result.size}条数据\n\n")
            result.forEach { (time, error) ->
                infoState.add(
                    InfoBean(
                        format.format(time),
                        "${error}\n\n",
                        mutableStateOf(true)
                    )
                )
//                parse.append(format.format(time))
//                parse.append("\n")
//                parse.append(error.replace("\t", ""))
//                parse.append("\n\n")
            }
        }
    }
    errorResult.value = parse.toString()
}

fun isConnect(value: String, keys: List<String>): Boolean {
    keys.forEach {
        if (!value.contains(it, true)) {
            return false
        }
    }
    return true
}

private fun saveAllData(
    account: MutableState<String>,
    did: MutableState<String>,
    json: Bean,
    bean: MutableMap<Long, String>,
    errorResult: MutableState<String>
) {
    bean.clear()
    val dataformat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
    val parse = StringBuffer()
    if (did.value.isNotEmpty()) parse.append("${account.value}-${did.value}")
    else parse.append(account.value)
    parse.append("共${json.data!!.entries.size}条数据\n\n")
    json.data.entries.forEach {
        var longTime = try {
            it.createTime.toLong()
        } catch (e: Exception) {
            try {
                SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").parse(it.createTime).time
            } catch (e: Exception) {
                0L
            }
        }
        println("longTime1=$longTime")
        println("createTime=${it.createTime}")
        if (longTime == 0L) {
            longTime = try {
                SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(it.createTime).time
            } catch (e: Exception) {
                0L
            }
        }
        //13518580569  IOTDAA-933878-CRYTZ
        bean[longTime] = it.error?.replace("\t", "") ?: ""
        parse.append(dataformat.format(longTime))
        parse.append("\n")
        parse.append(it.error?.replace("\t", ""))
        parse.append("\n\n")
    }
    errorResult.value = parse.toString()
}

