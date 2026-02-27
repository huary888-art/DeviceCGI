package com.huary.manager

import com.huary.beans.CGIType
import okio.ByteString.Companion.encode
import java.io.*
import java.nio.charset.Charset
import kotlin.collections.ArrayList

object CGIManager {
    const   val api1 = "https://test-erp-cn.p6sai.com/p6s/api/mgr/lite/v1/user-error"
    const  val api2 = "https://erp-cn.p6sai.com/p6s/api/mgr/lite/v1/user-error"
    const  val api3 = "https://test-erp-sgp.p6sai.com/p6s/api/mgr/lite/v1/user-error"
    const  val api4 = "https://erp-sgp.p6sai.com/p6s/api/mgr/lite/v1/user-error"

    const  val api5 = "https://p6storeworld-euro-test.p6sai.com:8089/p6scloud-server/api/v1/lite/user-error"
    const  val api6 = "https://p6storeworld-euro.p6sai.com:8089/p6scloud-server/api/v1/lite/user-error"

    const  val api7 = "https://p6storeworld-us-test.p6sai.com:8089/p6scloud-server/api/v1/lite/user-error"
    const  val api8 = "https://p6storeworld-us.p6sai.com:8089/p6scloud-server/api/v1/lite/user-error"


    const val DEFAULT_CGI = "AI/BreathMaskDetectCfg == 口罩检测配置&#@3&#@&#@&#@报警设置\n" +
            "AI/CryScreamDetect == 哭声叫声配置&#@3&#@&#@&#@报警设置\n" +
            "AI/FaceAlgorithmVersion == 人脸算法&#@3&#@&#@&#@报警设置\n" +
            "AI/FaceSnapshotCfg == 人脸抓拍配置&#@3&#@&#@&#@报警设置\n" +
            "AI/IntelligentTrack == 智能跟踪&#@3&#@&#@&#@报警设置\n" +
            "AI/OffDutyQuery == 离岗查询&#@3&#@&#@&#@报警设置\n" +
            "/Images/ChannelID/Scene == 指定通道场景配置&#@3&#@&#@<ChannelID>从1开始&#@设备信息\n" +
            "/Network/4GCardCfgList == 卡配置&#@3&#@&#@type:0内置卡 1外置卡     status:0没有卡 1有卡&#@4G\n" +
            "/Network/4GCardSelectCfg == 获取卡选择配置&#@3&#@&#@0-无卡或没选择 1-卡1 2-卡2    0-不切换 1-自动切换&#@4G\n" +
            "/Network/CloudStorage/BaseStatus == 云存储运行状态&#@3&#@&#@&#@云存储\n" +
            "Network/CloudStorage/BusinessInfo == 云存储套餐信息&#@3&#@&#@&#@云存储\n" +
            "Network/CloudStorage/OpenStatus == 云存储开通状态&#@3&#@&#@&#@云存储\n" +
            "Network/CloudStorage/RecordPlan == 云存储录像时间&#@3&#@&#@&#@云存储\n" +
            "/Network/CloudStorage/WorkMode == 云存工作模式&#@3&#@&#@&#@云存储\n" +
            "/Network/CloudStorage == 云存储设备ID&#@3&#@&#@&#@云存储\n" +
            "Network/Email == Email&#@3&#@&#@&#@基础配置\n" +
            "/Network/FTP == 获取FTP配置&#@3&#@&#@&#@基础配置\n" +
            "/Network/Interfaces/3/4GCardCfg == 获取3/4G卡配置&#@3&#@&#@&#@基础配置\n" +
            "/Network/Interfaces/3/4GCardInfo == 获取3/4G卡信息&#@3&#@&#@&#@基础配置\n" +
            "/Network/Interfaces == 网卡配置信息&#@3&#@&#@&#@基础配置\n" +
            "Network/P2P == P2P配置&#@3&#@&#@请不要频繁设置网络配置,建议时间间隔设置为3-5s&#@基础配置\n" +
            "Network/P2PV2 == P2P配置&#@3&#@&#@不要频繁设置网络配置&#@基础配置\n" +
            "/Network/WifiParamTest == Wifi测试&#@3&#@&#@&#@测试\n" +
            "Pictures/ChannelID/Motion == 移动侦测相关配置&#@3&#@&#@&#@报警设置\n" +
            "/Pictures/ChannelID/PeopleDetectV1 == 获取人物探测信息&#@3&#@&#@&#@报警设置\n" +
            "Record/ChannelID/RecordScheduleV2 == 录像时间&#@3&#@&#@&#@时间设置\n" +
            "/System/AICap == AI能力&#@3&#@&#@&#@设备信息\n" +
            "System/AudioAlarmConfig == 声音报警配置&#@3&#@&#@&#@报警设置\n" +
            "System/ChannelID/AudioAlarmConfigV1 == 音频报警配置&#@3&#@&#@通道从1开始&#@报警设置\n" +
            "/System/CloudUpgradeDownloadStart == 云升级开始下载&#@2&#@&#@&#@云升级\n" +
            "/System/CloudUpgradeDownloadStatus == 云升级下载状态&#@1&#@&#@&#@云升级\n" +
            "/System/CloudUpgradeFirmwareList == 云升级固件列表&#@1&#@&#@&#@云升级\n" +
            "/System/CloudUpgradeResult == 获取升级结果&#@1&#@&#@&#@云升级\n" +
            "/System/CloudUpgradeServerInfo == 设置云升级服务器&#@2&#@&#@&#@云升级\n" +
            "/System/CloudUpgradeStartUpgrade == 云升级开始升级&#@2&#@&#@&#@云升级\n" +
            "System/CrossBorderDetectCfgEx == 越界侦测拓展配置&#@3&#@&#@&#@报警设置\n" +
            "System/CrossBorderDetectUIDesignInfo == 越界侦测信息&#@3&#@&#@&#@报警设置\n" +
            "/System/DeviceBindConfig == 设备绑定配置&#@3&#@&#@SCodeValid此字段在Put的时候不要填写&#@设备信息\n" +
            "/System/DeviceCap == 获取设备能力&#@1&#@&#@&#@设备信息\n" +
            "/System/DeviceConfigFile == 获取设备配置文件&#@3&#@&#@&#@基础配置\n" +
            "/System/DeviceInfo == 设备信息&#@3&#@&#@可以设置<DeviceName>和<ActiveCode>。不设置其他&#@设备信息\n" +
            "/System/DeviceSleepControl == 睡眠模式控制&#@3&#@&#@&#@设备信息\n" +
            "System/DeviceSleepInfo == 设备睡眠信息&#@3&#@&#@&#@设备信息\n" +
            "/System/DeviceStatus/ChannelID == 指定通道状态&#@3&#@&#@&#@设备信息\n" +
            "/System/DeviceStatus == 所有通道状态&#@1&#@&#@&#@设备信息\n" +
            "System/ElectronicDenceCfgEx == 电子围栏拓展配置&#@3&#@&#@&#@报警设置\n" +
            "System/ElectronicDenceUIDesignCfg == 电子围栏&#@3&#@&#@&#@报警设置\n" +
            "/System/FactoryDefault == 恢复出厂&#@2&#@&#@&#@命令\n" +
            "/System/FactoryDefaultV2 == 恢复出厂V2&#@2&#@&#@&#@命令\n" +
            "/System/Language == 系统语言&#@3&#@&#@&#@设备信息\n" +
            "/System/Logging == 获取日志信息&#@1&#@&#@&#@调试\n" +
            "/System/LightCap == 灯板能力&#@1&#@&#@&#@设备信息\n" +
            "/System/PTZCap == PTZ能力&#@1&#@&#@&#@设备信息\n" +
            "System/OffDutyDetectCfgEx == 离岗侦测拓展配置&#@3&#@&#@&#@报警设置\n" +
            "System/OffDutyDetectUIDesignCfg == 离岗检测&#@3&#@&#@&#@报警设置\n" +
            "System/PassengerFlowStaticsExCfg == 客流统计拓展配置&#@3&#@&#@&#@报警设置\n" +
            "System/PassengerFlowStatisticsUIDesignCfg == 客流统计界面信息&#@3&#@&#@&#@报警设置\n" +
            "System/PowerConfig == 电源配置&#@3&#@&#@&#@设备信息\n" +
            "/System/Reboot == 重启设备&#@2&#@&#@&#@命令\n" +
            "/System/RecoveryAdminPassword == 密码恢复&#@2&#@&#@&#@命令\n" +
            "/System/SendTestEmail == 发送邮件测试&#@3&#@&#@&#@测试\n" +
            "/System/SendTestFTP == 发送FTP测试&#@3&#@&#@&#@测试\n" +
            "System/Time == 设备时间&#@3&#@&#@&#@设备信息\n" +
            "/System/TransparentChannel/WriteOnce == 向设备发送数据&#@2&#@&#@&#@调试\n" +
            "/System/TryListenAlarmAudio == 试听报警音频&#@3&#@&#@&#@测试\n" +
            "/System/Users == 获取用户信息&#@1&#@&#@&#@调试"

    const val TYPE_GET = 1
    const val TYPE_PUT = 2
    const val TYPE_ALL = 3
    const val TYPE_ADD = 4
    const val TYPE_REMOVE = 5
    const val TYPE_EDIT = 6

    val tagSet = HashSet<String?>()

    fun saveFavorites(cgiPath: String, cgis: MutableList<CGIType.CGIBean>) {
        try {
            val file = File(cgiPath, "favorites.txt")
            val list = cgis.map { it.cgi }.toList()
            file.writer().use { os ->
                list.forEach { os.write(it + "\n") }
                os.flush()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getFavorites(cgiPath: String, typeList: MutableList<CGIType>): ArrayList<CGIType.CGIBean> {
        try {
            val file = File(cgiPath, "favorites.txt")
            val list = arrayListOf<String>()
            if (file.exists()) {
                file.reader().forEachLine {
                    list.add(it)
                }
                val cgiList = ArrayList<CGIType.CGIBean>()
                typeList.forEach { type ->
                    type.cgiList.forEach { bean ->
                        if (bean.cgi in list) {
                            cgiList.add(bean)
                        }
                    }
                }
                return cgiList
            } else {
                return ArrayList()
            }
        } catch (e: Exception) {
            return ArrayList()
        }
    }

    fun getCgiTypeList(cgiPath: String): ArrayList<CGIType> {
        tagSet.clear()
        try {
            val file = File(cgiPath)
            val dirList = file.listFiles()
            return if (dirList == null)
                arrayListOf()
            else {
                val list = ArrayList<CGIType>()
                //第一层文件夹不读取命令
                for (dir in dirList) {
                    val fileList = dir.listFiles() ?: continue
                    val cgiBeans = ArrayList<CGIType.CGIBean>()
                    addBeans(fileList, cgiBeans)
                    if (cgiBeans.isNotEmpty()) {
                        list.add(CGIType(dir.name, cgiBeans))
                    }
                }
                list
            }
        } catch (e: Exception) {
            return ArrayList()
        }
    }

    fun getCgiTagList(cgiPath: String): ArrayList<CGIType> {
        tagSet.clear()
        val cgiType = ArrayList<CGIType>()
        try {
            val file = File(cgiPath)
            val dirList = file.listFiles()
            if (dirList != null) {
                //从文件全部取出
                val list = ArrayList<CGIType.CGIBean>()
                for (dir in dirList) {
                    val fileList = dir.listFiles() ?: continue
                    addBeans(fileList, list)
                }
//                saveTemplate(list)
                //通过map转换tag-value
                val map = HashMap<String, ArrayList<CGIType.CGIBean>>()
                list.forEach {
                    val tag = it.tag ?: "未分类"
                    val tagList = map[tag] ?: arrayListOf()
                    tagList.add(it)
                    map[tag] = tagList
                }
                //添加到和type类型相同
                map.keys.forEach {
                    cgiType.add(CGIType(it, map[it] ?: arrayListOf()))
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return cgiType
    }

    private fun saveTemplate(list: java.util.ArrayList<CGIType.CGIBean>) {
        val file = File("d:/test.txt")
        file.writer().use { os ->
            list.forEach { bean ->
                val text = bean.toString().replace("&#@null&#@", "&#@&#@").replace("\n", "")
                os.write(text + "\n")
                os.flush()
            }
        }
    }

    private fun addBeans(
        fileList: Array<File>,
        cgiBeans: ArrayList<CGIType.CGIBean>
    ) {
        for (cgiFile in fileList) { //二层
            if (cgiFile.isFile) {
                val bean = getCgiBean(cgiFile)
                cgiBeans.add(bean)
                tagSet.add(bean.tag)
            } else {
                val cgiList2 = cgiFile.listFiles() ?: continue
                addBeans(cgiList2, cgiBeans)
            }
        }
    }

    private fun getCgiBean(file: File): CGIType.CGIBean {
        var cgi = ""
        var name: String? = null
        var mode = TYPE_ALL
        var tips: String? = null
        var tag: String? = null
        val params = StringBuffer()
        file.reader().forEachLine {
            if (it.startsWith("cgi")) {
                val index = it.indexOf("=")
                cgi = it.substring(index + 1).trim()
            } else if (it.startsWith("name")) {
                name = it.split("=")[1].trim()
            } else if (it.startsWith("tips")) {
                tips = it.split("=")[1].trim()
            } else if (it.startsWith("mode")) {
                val modeArray = it.split("=")[1].trim().split("/");
                mode = if (modeArray.size == 2) {
                    TYPE_ALL
                } else {
                    if (modeArray[0] == "get") {
                        TYPE_GET
                    } else {
                        TYPE_PUT
                    }
                }
            } else if (it.startsWith("tag")) {
                tag = it.split("=")[1].trim()
            } else {
                params.append(it).append("\n")
            }
        }
        return CGIType.CGIBean(cgi, name, mode, params.toString(), tips, tag)
    }

    fun getTags(): HashSet<String?> {
        return tagSet
    }


    fun copy(dir: File) {
        DEFAULT_CGI.split("\n").forEach {
            val array = it.replace(" ", "").split("==")
            if (array.size == 2) {
                val name = array[0]
                val params = array[1]
                val path = "$dir/${array[0]}.txt".replace("//", "/")
                val file = File(path)
                file.parentFile.mkdirs()
                val paramsArray = params.split("&#@")
                if (paramsArray.size == 5) {
                    addCgiFile(
                        file,
                        name,
                        paramsArray[0],
                        paramsArray[4],
                        paramsArray[3],
                        isCheck(paramsArray[1], TYPE_GET),
                        isCheck(paramsArray[1], TYPE_PUT)
                    )
                } else {
                    println("!=5: $it")
                }
            } else {
                println("!=2: $it")
            }
        }
    }

    private fun isCheck(s: String, check: Int): Boolean {
        return try {
            s.toInt() == check || s.toInt() == TYPE_ALL
        } catch (e: Exception) {
            false
        }
    }

    fun addCgiFile(
        file: File,
        cgi: String,
        nameInput: String,
        tagInput: String,
        tipsInput: String,
        getCheck: Boolean,
        putCheck: Boolean,
    ) {
        file.parentFile.mkdirs()
        file.bufferedWriter().use {
            it.write("cgi = $cgi\n")
            if (nameInput.isNotEmpty()) {
                it.write("name = ${nameInput}\n")
            }
            if (tagInput.isNotEmpty()) {
                it.write("tag = ${tagInput}\n")
            }
            if (tipsInput.isNotEmpty()) {
                it.write("tips = ${tipsInput}\n")
            }
            if (getCheck && putCheck) {
                it.write("mode = get/put\n")
            } else if (getCheck) {
                it.write("mode = get\n")
            } else {
                it.write("mode = put\n")
            }
            it.flush()
        }
    }



}