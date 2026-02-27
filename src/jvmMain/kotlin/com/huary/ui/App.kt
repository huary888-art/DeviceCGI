package com.huary.ui

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowState
import com.huary.beans.CGIType
import com.huary.manager.CGIManager
import com.huary.manager.CGIManager.TYPE_GET
import com.huary.manager.ConfigManager
import com.huary.ui.theme.NewTheme
import com.huary.ui.view.ErrorText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.io.File


// 1.  添加Tag分类
// 2.  添加Get参数
// 3.  添加Tag显示
// 4.  添加Get搜索
// 5.  添加Get格式化
// 6.  添加编辑
// 7.  添加删除
// 8.  添加打开文本
// 9.  修复GET/PUT不能点击
// 10. 去除夜间模式
// 11. 直接get无返回，显示为put


@Composable
@Preview
fun App(windowState: WindowState) {
    NewTheme {
        Scaffold {
            //配置文件
            val ip = remember { mutableStateOf(ConfigManager.getConfig("ip") ?: "192.168.3.209") }
            val isLogin = remember { mutableStateOf(ConfigManager.getBooleanConfig("isLogin")) }
            val account = remember { mutableStateOf(ConfigManager.getConfig("account") ?: "admin") }
            val pwd = remember { mutableStateOf(ConfigManager.getConfig("pwd") ?: "") }
            val listStyle = remember { mutableStateOf(ConfigManager.getBooleanConfig("listStyle")) }
            val typeStyle = remember { mutableStateOf(ConfigManager.getBooleanConfig("typeStyle", true)) }
            val cgiPath = remember { mutableStateOf("${ConfigManager.path}/cgiPath" ) }
            val isRequest = remember { mutableStateOf(ConfigManager.getBooleanConfig("request")) }//打开请求
            val isFirst = remember { mutableStateOf(ConfigManager.getBooleanConfig("isFirst", true)) }
            //UI路由
            val network = remember { mutableStateOf<CGIType.CGIBean?>(null) }
            val cgi = remember { mutableStateOf<CGIType?>(null) }
            val search = remember { mutableStateOf("") }
            val isCgiBean = remember { mutableStateOf(false) }
            val isAdd = remember { mutableStateOf(false) } //打开添加
            val addBean = remember { mutableStateOf<CGIType.CGIBean?>(null) }
            val cgiList = remember { mutableListOf<CGIType>() }
            val favorites = remember { mutableListOf<CGIType.CGIBean>() }
            val copyCGI = remember { mutableStateOf(false) }
            val saveConfig = remember { mutableStateOf(false) }
            val errorGet = remember { mutableStateOf(false) }
            val error = remember { mutableStateOf("") }

            //数据监听
            LaunchedEffect(error.value) {
                if (error.value.isNotEmpty()) {
                    withContext(Dispatchers.IO) {
                        delay(2000)
                    }
                    error.value = ""
                }
            }
            LaunchedEffect(saveConfig.value) {
                if (saveConfig.value) {
                    println("开始存储")
                    ConfigManager.saveConfig("ip", ip.value)
                    ConfigManager.saveConfig("account", account.value)
                    ConfigManager.saveConfig("pwd", pwd.value)
                    ConfigManager.saveConfig("isLogin", isLogin.value.toString())
                    ConfigManager.saveConfig("listStyle", listStyle.value.toString())
                    ConfigManager.saveConfig("typeStyle", typeStyle.value.toString())
                    ConfigManager.saveConfig("cgiPath", cgiPath.value)
                    ConfigManager.saveConfig("request", isRequest.value.toString())
                    saveConfig.value = false
                    error.value = "保存成功"
                }
            }
            LaunchedEffect(null) {
                if (isFirst.value) {
                    val dir = File(cgiPath.value)
                    dir.mkdirs()
                    CGIManager.copy(dir)
                    isFirst.value = false
                    ConfigManager.saveConfig("isFirst", "false")
                    error.value = "CGI初始化完成"
                }
            }
            LaunchedEffect(copyCGI.value) {
                if (copyCGI.value) {
                    val dir = File(cgiPath.value)
                    dir.mkdirs()
                    CGIManager.copy(dir)
                    copyCGI.value = false
                    error.value = "复制完成"
                }
            }
            //加载数据
            cgiList.clear()
            if (typeStyle.value) {
                cgiList.addAll(CGIManager.getCgiTypeList(cgiPath.value))
            } else {
                cgiList.addAll(CGIManager.getCgiTagList(cgiPath.value))
            }
            favorites.clear()
            favorites.addAll(CGIManager.getFavorites(cgiPath.value, cgiList))
            cgiList.add(0, CGIType("Favorite", favorites))
            //绘制UI
            if (errorGet.value) {
                ErrorGetContent(errorGet)
            } else {
                Column(modifier = Modifier.fillMaxWidth().fillMaxHeight().padding(10.dp)) {
                    FileAddress(cgiPath, isAdd, addBean, windowState, copyCGI)
                    TopInput(
                        ip,
                        search,
                        isLogin,
                        isCgiBean,
                        windowState,
                        listStyle,
                        typeStyle,
                        saveConfig,
                        errorGet,
                        isRequest
                    )
                    if (isLogin.value) {
                        AccountContent(windowState, account, pwd)
                    }
                    if (error.value.isNotEmpty()) {
                        ErrorText(
                            error.value,
                            modifier = Modifier.wrapContentWidth().wrapContentHeight().padding(20.dp, 0.dp)
                        )
                    }
                    if (!isCgiBean.value) {
                        if (isRequest.value) {
                            RequestContent(network, windowState)
                        }
                        TypeContent(cgi, isCgiBean, cgiList)
                    } else {
                        CgiContent(cgi, search, network, listStyle, favorites, cgiPath, isAdd, addBean)
                    }
                }
                //弹出页面
                if (isAdd.value) {
                    AddContent(isAdd, cgiPath, windowState, addBean, isCgiBean, error)
                }
                network.value?.let {
                    val token = ConfigManager.getToken(account.value, pwd.value)
                    if (it.call == TYPE_GET) {
                        GET_UI(network, ip, windowState, token, isAdd, addBean)
                    } else {
                        PUT_UI(network, ip, windowState, token, isAdd, addBean)
                    }
                }
            }
        }
    }
}







