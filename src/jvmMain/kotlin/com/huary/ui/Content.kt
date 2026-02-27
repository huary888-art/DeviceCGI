package com.huary.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.Card
import androidx.compose.material.Checkbox
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.huary.beans.CGIType
import com.huary.manager.CGIManager
import com.huary.manager.CGIManager.TYPE_ADD
import com.huary.manager.CGIManager.TYPE_EDIT
import com.huary.manager.CGIManager.TYPE_GET
import com.huary.manager.CGIManager.TYPE_PUT
import com.huary.manager.CGIManager.TYPE_REMOVE
import com.huary.ui.theme.themeColor
import com.huary.ui.view.*
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import java.awt.Toolkit
import java.awt.datatransfer.Clipboard
import java.awt.datatransfer.StringSelection
import java.text.SimpleDateFormat
import kotlin.collections.ArrayList


@Composable
fun CgiContent(
    cgi: MutableState<CGIType?>,
    search: MutableState<String>,
    network: MutableState<CGIType.CGIBean?>,
    listStyle: MutableState<Boolean>,
    favorites: MutableList<CGIType.CGIBean>,
    cgiPath: MutableState<String>,
    isAdd: MutableState<Boolean>,
    addBean: MutableState<CGIType.CGIBean?>
) {
    val list = ArrayList<CGIType.CGIBean>()
    cgi.value?.cgiList?.let {
        it.forEach { bean ->
            if (bean.name?.lowercase()?.contains(search.value.lowercase()) == true || bean.cgi.lowercase()
                    .contains(search.value.lowercase())
            ) list.add(bean)
        }
    }
    if (listStyle.value) {
        ListLayout(list, network, favorites, cgiPath, isAdd, addBean)
    } else {
        GridLayout(list, network, favorites, cgiPath, isAdd, addBean)
    }
}

@Composable
fun ListLayout(
    list: java.util.ArrayList<CGIType.CGIBean>,
    network: MutableState<CGIType.CGIBean?>,
    favorites: MutableList<CGIType.CGIBean>,
    cgiPath: MutableState<String>,
    isAdd: MutableState<Boolean>,
    addBean: MutableState<CGIType.CGIBean?>
) {
    LazyColumn() {
        items(list.size) {
            Card(
                modifier = Modifier.padding(5.dp),
                shape = RoundedCornerShape(10.dp),
                elevation = 5.dp,
                contentColor = Color(0xf4, 0xf4, 0xf4),
                backgroundColor = Color(0xf4, 0xf4, 0xf4)
            ) {
                val bean = list[it]
                val isFavorite = remember { mutableStateOf(favorites.contains(bean)) }
                Box(modifier = Modifier.fillMaxWidth().wrapContentHeight(), contentAlignment = Alignment.Center) {
                    ListTable(bean, isFavorite) { type ->
                        callback(type, bean, network, isFavorite, favorites, cgiPath, isAdd, addBean)
                    }
                }
            }
        }
    }
}


private fun callback(
    type: Int,
    bean: CGIType.CGIBean,
    network: MutableState<CGIType.CGIBean?>,
    isFavorite: MutableState<Boolean>,
    favorites: MutableList<CGIType.CGIBean>,
    cgiPath: MutableState<String>,
    isAdd: MutableState<Boolean>,
    addBean: MutableState<CGIType.CGIBean?>
) {
    when (type) {
        TYPE_GET, TYPE_PUT -> {
            bean.call = type
            network.value = bean
        }

        TYPE_ADD -> {
            isFavorite.value = !isFavorite.value
            favorites.add(bean)
            CGIManager.saveFavorites(cgiPath.value, favorites)
        }

        TYPE_REMOVE -> {
            isFavorite.value = !isFavorite.value
            favorites.remove(bean)
            CGIManager.saveFavorites(cgiPath.value, favorites)
        }

        TYPE_EDIT -> {
            bean.isEdit = true
            addBean.value = bean
            isAdd.value = true
        }
    }
}

@Composable
private fun GridLayout(
    list: ArrayList<CGIType.CGIBean>,
    network: MutableState<CGIType.CGIBean?>,
    favorites: MutableList<CGIType.CGIBean>,
    cgiPath: MutableState<String>,
    isAdd: MutableState<Boolean>,
    addBean: MutableState<CGIType.CGIBean?>
) {
    LazyVerticalGrid(columns = GridCells.Adaptive(200.dp)) {
        items(list.size) {
            Card(
                modifier = Modifier.padding(20.dp),
                shape = RoundedCornerShape(10.dp),
                elevation = 5.dp,
                contentColor = Color(0xf4, 0xf4, 0xf4),
                backgroundColor = Color(0xf4, 0xf4, 0xf4)
            ) {
                val bean = list[it]
                val isFavorite = remember { mutableStateOf(favorites.contains(bean)) }
                Box(modifier = Modifier.fillMaxWidth().wrapContentHeight(), contentAlignment = Alignment.Center) {
                    GridTable(bean, isFavorite) { type ->
                        callback(type, bean, network, isFavorite, favorites, cgiPath, isAdd, addBean)
                    }
                }
            }
        }
    }
}


@Composable
fun TypeContent(
    cgi: MutableState<CGIType?>, isCgiBean: MutableState<Boolean>, list: MutableList<CGIType>
) {
    LazyVerticalGrid(columns = GridCells.Adaptive(150.dp)) {
        items(list.size) { position ->
            Card(
                modifier = Modifier.clickable {
                    cgi.value = list[position]
                    isCgiBean.value = true
                }.padding(10.dp),
                shape = RoundedCornerShape(10.dp),
                elevation = 5.dp,
                contentColor = Color(0xf4, 0xf4, 0xf4),
                backgroundColor = Color(0xf4, 0xf4, 0xf4)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    val cgiBean = list[position]
                    if (position == 0) {
                        Icon(
                            if (cgiBean.cgiList.isNotEmpty()) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = "",
                            tint = if (cgiBean.cgiList.isNotEmpty()) Color.Red else Color.Black
                        )
                    }
                    SubTitleBlackText(
                        cgiBean.name, modifier = Modifier.padding(5.dp).background(Color.Transparent).padding(10.dp)
                    )
                }
            }
        }
    }
}
