package com.huary.beans

data class CGIType(val name: String, val cgiList: MutableList<CGIBean>) {
    data class CGIBean(
        val cgi: String,
        val name: String?,
        val insType: Int,
        val putParams: String,
        val tips: String?,
        val tag: String?,
        var call: Int? = null,
        var channelID: Int? = null,
        val isAdd: Boolean = false,
        var isEdit: Boolean = false
    ) {

        override fun toString(): String {
            return "$cgi == $name&#@$insType&#@$putParams&#@$tips&#@$tag"
        }
    }

}