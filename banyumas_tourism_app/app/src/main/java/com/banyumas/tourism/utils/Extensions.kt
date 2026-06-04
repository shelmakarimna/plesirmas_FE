package com.banyumas.tourism.utils

import android.content.Context
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch

// View Extensions
fun View.visible() {
    visibility = View.VISIBLE
}

fun View.gone() {
    visibility = View.GONE
}

fun View.invisible() {
    visibility = View.INVISIBLE
}

fun View.isVisible(): Boolean = visibility == View.VISIBLE

fun View.toggle() {
    visibility = if (visibility == View.VISIBLE) View.GONE else View.VISIBLE
}

// Fragment Extensions
fun <T> Fragment.getArgumentsNotNull(key: String): T {
    return requireArguments().get(key) as T
}

fun Fragment.collectWhenStarted(block: suspend () -> Unit) {
    viewLifecycleOwner.lifecycleScope.launch {
        viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            block()
        }
    }
}

// String Extensions
fun String.capitalize(): String {
    return this.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
}

fun String.isValidEmail(): Boolean {
    val pattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+"
    return this.matches(pattern.toRegex())
}

fun String.truncate(maxLength: Int = 100): String {
    return if (this.length > maxLength) {
        this.substring(0, maxLength) + "..."
    } else {
        this
    }
}

// Number Extensions
fun Int.formatPrice(): String {
    return String.format("%,d", this)
}

fun Float.formatRating(): String {
    return String.format("%.1f", this)
}

// Context Extensions
fun Context.dpToPx(dp: Int): Int {
    return (dp * resources.displayMetrics.density).toInt()
}

fun Context.pxToDp(px: Int): Int {
    return (px / resources.displayMetrics.density).toInt()
}

// Collection Extensions
fun <T> List<T>.isNotNullOrEmpty(): Boolean {
    return this.isNotEmpty()
}

inline fun <T> List<T>.forEachSafe(action: (T) -> Unit) {
    try {
        this.forEach(action)
    } catch (e: Exception) {
        e.printStackTrace()
    }
}
