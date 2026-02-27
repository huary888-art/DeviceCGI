package com.huary.beans

import androidx.compose.runtime.MutableState

data class InfoBean(val time:String,val error:String,var status:MutableState<Boolean>)