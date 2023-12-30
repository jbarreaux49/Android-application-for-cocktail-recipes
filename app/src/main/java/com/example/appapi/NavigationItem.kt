package com.example.appapi

sealed class NavigationItem(val label: String, val iconRes: Int) {
    object Home : NavigationItem("Home", R.drawable.book)
    object Search : NavigationItem("Search", R.drawable.search)
    object Favorites : NavigationItem("Favorites", R.drawable.heart)
}