package com.github.jetbrains.rssreader.app

import com.github.jetbrains.rssreader.app.FeedStore
import com.github.jetbrains.rssreader.core.wrap

//Этот файл создаёт extension-функции для FeedStore, которые делают работу с потоками (Flow / StateFlow) проще.
//Он нужен, чтобы UI мог подписываться на состояние и эффекты Store удобным образом.

fun FeedStore.watchState() = observeState().wrap()
fun FeedStore.watchSideEffect() = observeSideEffect().wrap()