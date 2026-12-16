package com.sadadpsp.myporject.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.savedstate.compose.serialization.serializers.SnapshotStateListSerializer

@Composable
fun rememberAppBackStack() =
    rememberSerializable(
        serializer = SnapshotStateListSerializer<AppRoute>()
    ) {
        mutableStateListOf<AppRoute>(AppRoute.TodoList)
    }