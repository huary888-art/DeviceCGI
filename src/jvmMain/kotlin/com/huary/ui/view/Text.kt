package com.huary.ui.view

import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import com.huary.ui.theme.BaseSize
import com.huary.ui.theme.Red500
import com.huary.ui.theme.SubTitleSize
import com.huary.ui.theme.TitleSize


@Composable
fun NormalText(
    text: String,
    color: Color = Color.Black,
    modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()
) {
    Text(text, modifier, fontSize = BaseSize, color = color)
}

@Composable
fun TitleText(
    text: String,
    color: Color = Color.White,
    modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()
) {
    Text(text, modifier, fontSize = TitleSize, color = color)
}

@Composable
fun SubTitleText(
    text: String,
    color: Color = Color.White,
    modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()
) {
    Text(text, modifier, fontSize = SubTitleSize, color = color)
}

@Composable
fun NormalWhiteText(text: String, modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()) {
    NormalText(text, Color.White, modifier)
}

@Composable
fun TitleBlackText(text: String, modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()) {
    TitleText(text, Color.Black, modifier)
}
@Composable
fun TitleBlackCenterText(text: String, modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()) {
    Text(text, modifier, fontSize = TitleSize, color = Color.Black, textAlign = TextAlign.Center)
}

@Composable
fun SubTitleBlackText(text: String, modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()) {
    SubTitleText(text, color = Color.Black, modifier)
}

@Composable
fun ErrorText(text: String, modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()) {
    SubTitleText(text, color = Red500, modifier)
}


