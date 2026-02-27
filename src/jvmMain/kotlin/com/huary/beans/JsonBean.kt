package com.huary.beans

data class Bean(
    val code: Int,
    val `data`: Data?,
    val error: String?,
    val message:String?
)

data class Data(
    val entries: List<Entry>
)

data class Entry(
    val account: String,
    val createTime: String,
    val did: String?,
    val error: String?,
    val sn: String?,
    val updateTime: String
)