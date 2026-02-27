package com.huary.ui.view

import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.huary.ui.theme.Red
import com.huary.ui.theme.Red500
import com.huary.ui.theme.stressColor
import com.huary.ui.theme.varColor

@Composable
fun ThemeButton(
    onClick: () -> Unit,
    text: String,
    modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()
) {
    Button(onClick = { onClick() }, modifier = modifier) {
        NormalText(text)
    }
}


@Composable
fun BackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth(),
    text: String = "返回"
) {
    Button(onClick = { onClick() }, modifier = modifier) {
        NormalWhiteText(text)
    }
}

@Composable
fun GetTextButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()
) {
    Button(onClick = { onClick() }, modifier = modifier, colors = ButtonDefaults.buttonColors(backgroundColor = stressColor)) {
        NormalWhiteText("GET")
    }
}

@Composable
fun PutTextButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()
) {
    Button(onClick = { onClick() }, modifier = modifier, colors = ButtonDefaults.buttonColors(backgroundColor = stressColor)) {
        NormalWhiteText("PUT")
    }
}

@Composable
fun RedButton(
    onClick: () -> Unit,
    text: String,
    modifier: Modifier = Modifier.wrapContentHeight().wrapContentWidth()
) {
    Button(
        onClick = { onClick() },
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(backgroundColor = Red)
    ) {
        NormalWhiteText(text)
    }
}