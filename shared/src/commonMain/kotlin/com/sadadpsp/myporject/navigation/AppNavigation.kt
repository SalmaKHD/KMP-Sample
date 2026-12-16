package com.sadadpsp.myporject.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import com.sadadpsp.myporject.todopresentation.TodoScreen

@Composable
fun AppNavigation() {
    val backStack = rememberAppBackStack()

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<AppRoute.TodoList> {
                TodoScreen()
            }
        }
    )
}