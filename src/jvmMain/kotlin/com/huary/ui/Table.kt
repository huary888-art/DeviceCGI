package com.huary.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.rounded.KeyboardArrowRight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.huary.beans.CGIType
import com.huary.manager.CGIManager
import com.huary.ui.view.GetTextButton
import com.huary.ui.view.NormalText
import com.huary.ui.view.PutTextButton
import com.huary.ui.view.SubTitleBlackText

@Composable
fun GridTable(
    bean: CGIType.CGIBean,
    isFavorite: MutableState<Boolean>,
    callback: (Int) -> Unit
) {
    Box() {
        Column(
            Modifier.fillMaxWidth().wrapContentHeight().padding(5.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val cId = remember { mutableStateOf(0) }
            bean.name?.let {
                SubTitleBlackText(
                    bean.name, modifier = Modifier.padding(10.dp, 0.dp).background(Color.Transparent).padding(5.dp)
                )
            }
            NormalText(
                bean.cgi,
                modifier = Modifier.padding(10.dp, 0.dp).background(Color.Transparent).padding(5.dp)
            )
            bean.tips?.let {
                NormalText(it, modifier = Modifier.padding(10.dp, 0.dp).background(Color.Transparent).padding(5.dp))
            }
            if (bean.cgi.lowercase().contains("ChannelID".lowercase())) {
                Row(
                    Modifier.fillMaxWidth().wrapContentHeight(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Icon(Icons.Rounded.KeyboardArrowLeft, "", tint = Color.Black, modifier = Modifier.clickable {
                        if (cId.value > 0) {
                            cId.value--
                        }
                    })
                    NormalText("${cId.value}")
                    Icon(Icons.Rounded.KeyboardArrowRight, "", tint = Color.Black, modifier = Modifier.clickable {
                        if (cId.value < 16) {
                            cId.value++
                        }
                    })
                }
            }
            val modifier = Modifier.padding(5.dp)
            if (bean.insType == CGIManager.TYPE_ALL) {
                Row {
                    GetTextButton(onClick = {
                        bean.channelID = cId.value
                        callback(CGIManager.TYPE_GET)
                    }, modifier)
                    PutTextButton(onClick = {
                        bean.channelID = cId.value
                        callback(CGIManager.TYPE_PUT)
                    }, modifier)
                }
            } else {
                if (bean.insType == CGIManager.TYPE_GET) {
                    GetTextButton(onClick = {
                        bean.channelID = cId.value
                        callback(CGIManager.TYPE_GET)
                    }, modifier)
                } else {
                    PutTextButton(onClick = {
                        bean.channelID = cId.value
                        callback(CGIManager.TYPE_PUT)
                    }, modifier)
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth().wrapContentHeight(), horizontalArrangement = Arrangement.SpaceBetween) {
            Icon(Icons.Rounded.Favorite, contentDescription = "", modifier = Modifier.clickable {
                if (isFavorite.value) {
                    callback(CGIManager.TYPE_REMOVE)
                } else {
                    callback(CGIManager.TYPE_ADD)
                }
            }.padding(10.dp), tint = if (isFavorite.value) Color.Red else Color.White)

            Icon(Icons.Rounded.Edit, contentDescription = "", modifier = Modifier.clickable {
                callback(CGIManager.TYPE_EDIT)
            }.padding(10.dp), tint = Color.Black)
        }

    }
}

@Composable
fun ListTable(
    bean: CGIType.CGIBean,
    isFavorite: MutableState<Boolean>,
    callback: (Int) -> Unit
) {
    Row(
        Modifier.fillMaxWidth().wrapContentHeight().padding(5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        val cId = remember { mutableStateOf(0) }
        Icon(Icons.Rounded.Favorite, contentDescription = "", modifier = Modifier.clickable {
            if (isFavorite.value) {
                callback(CGIManager.TYPE_REMOVE)
            } else {
                callback(CGIManager.TYPE_ADD)
            }
        }.padding(5.dp, 0.dp), tint = if (isFavorite.value) Color.Red else Color.White)

        Icon(Icons.Rounded.Edit, contentDescription = "", modifier = Modifier.clickable {
            callback(CGIManager.TYPE_EDIT)
        }.padding(5.dp, 0.dp), tint = Color.Black)

        if (bean.name?.isNotEmpty() == true) {
            SubTitleBlackText(
                bean.name, modifier = Modifier.padding(10.dp, 0.dp).background(Color.Transparent).padding(5.dp)
            )
        } else {
            NormalText(
                bean.cgi,
                modifier = Modifier.padding(10.dp, 0.dp).background(Color.Transparent).padding(5.dp)
            )
        }
        if (bean.cgi.lowercase().contains("ChannelID".lowercase())) {
            Row(
                Modifier.width(200.dp).wrapContentHeight(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Icon(Icons.Rounded.KeyboardArrowLeft, "", tint = Color.Black, modifier = Modifier.clickable {
                    if (cId.value > 0) {
                        cId.value--
                    }
                })
                NormalText("${cId.value}")
                Icon(Icons.Rounded.KeyboardArrowRight, "", tint = Color.Black, modifier = Modifier.clickable {
                    if (cId.value < 16) {
                        cId.value++
                    }
                })
            }
        }
        val modifier = Modifier.padding(5.dp)
        if (bean.insType == CGIManager.TYPE_ALL) {
            Row {
                GetTextButton(onClick = {
                    bean.channelID = cId.value
                    callback(CGIManager.TYPE_GET)
                }, modifier)
                PutTextButton(onClick = {
                    bean.channelID = cId.value
                    callback(CGIManager.TYPE_PUT)
                }, modifier)
            }
        } else {
            if (bean.insType == CGIManager.TYPE_GET) {
                GetTextButton(onClick = {
                    bean.channelID = cId.value
                    callback(CGIManager.TYPE_GET)
                }, modifier)
            } else {
                PutTextButton(onClick = {
                    bean.channelID = cId.value
                    callback(CGIManager.TYPE_PUT)
                }, modifier)
            }
        }
    }
}