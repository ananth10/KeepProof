package com.ananth.keepproof.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator

/**
 * Navigation state with one back stack per top-level destination. Each tab keeps its history when
 * the user switches tabs.
 */
class NavigationState(
    topLevelDestination: MutableState<TopLevelDestination>,
    val backStacks: Map<TopLevelDestination, NavBackStack<NavKey>>,
) {
    val startDestination: TopLevelDestination = TopLevelDestination.Start

    var topLevelDestination: TopLevelDestination by topLevelDestination

    /** The stacks that are rendered: the start tab first, so back exits through it. */
    val activeDestinations: List<TopLevelDestination>
        get() = if (topLevelDestination == startDestination) {
            listOf(startDestination)
        } else {
            listOf(startDestination, topLevelDestination)
        }

    val currentKey: NavKey
        get() = backStacks.getValue(topLevelDestination).last()

    @Composable
    fun toDecoratedEntries(entryProvider: (NavKey) -> NavEntry<NavKey>): List<NavEntry<NavKey>> {
        val decoratedEntries = backStacks.mapValues { (_, stack) ->
            rememberDecoratedNavEntries(
                backStack = stack,
                entryDecorators = listOf(
                    rememberSaveableStateHolderNavEntryDecorator(),
                    rememberViewModelStoreNavEntryDecorator(),
                ),
                entryProvider = entryProvider,
            )
        }
        return activeDestinations.flatMap { decoratedEntries.getValue(it) }
    }

    companion object {
        /** Creates an unsaved state, for tests and previews. */
        fun create(): NavigationState = NavigationState(
            topLevelDestination = mutableStateOf(TopLevelDestination.Start),
            backStacks = TopLevelDestination.entries.associateWith { NavBackStack(it.key) },
        )
    }
}

@Composable
fun rememberNavigationState(): NavigationState {
    val topLevelDestination = rememberSaveable { mutableStateOf(TopLevelDestination.Start) }
    val backStacks = TopLevelDestination.entries.associateWith { destination ->
        rememberNavBackStack(KeepProofSavedStateConfiguration, destination.key)
    }
    return remember(topLevelDestination, backStacks) {
        NavigationState(topLevelDestination, backStacks)
    }
}

class Navigator(val state: NavigationState) {

    fun navigate(key: NavKey) {
        val destination = TopLevelDestination.forKey(key)
        if (destination != null) {
            state.topLevelDestination = destination
        } else {
            state.backStacks.getValue(state.topLevelDestination).add(key)
        }
    }

    fun selectTab(destination: TopLevelDestination) {
        state.topLevelDestination = destination
    }

    /**
     * Pops the current tab's stack. At the root of a non-start tab, returns to the start tab.
     * Returns `false` when there is nowhere to go back to, so the platform can close the app.
     */
    fun goBack(): Boolean {
        val stack = state.backStacks.getValue(state.topLevelDestination)
        return when {
            stack.size > 1 -> {
                stack.removeAt(stack.lastIndex)
                true
            }
            state.topLevelDestination != state.startDestination -> {
                state.topLevelDestination = state.startDestination
                true
            }
            else -> false
        }
    }
}
