package com.banyumas.tourism.utils

import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.banyumas.tourism.R

object ImageLoader {

    /**
     * Load image dengan placeholder dan error handling
     */
    fun loadImage(
        imageView: ImageView,
        url: String?,
        placeholderId: Int = R.drawable.placeholder,
        errorId: Int = R.drawable.placeholder
    ) {
        if (url.isNullOrEmpty()) {
            imageView.setImageResource(errorId)
            return
        }

        Glide.with(imageView.context)
            .load(url)
            .placeholder(placeholderId)
            .error(errorId)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .transition(DrawableTransitionOptions.withCrossFade())
            .into(imageView)
    }

    /**
     * Load image dengan custom size
     */
    fun loadImageWithSize(
        imageView: ImageView,
        url: String?,
        width: Int,
        height: Int,
        placeholderId: Int = R.drawable.placeholder
    ) {
        if (url.isNullOrEmpty()) {
            imageView.setImageResource(placeholderId)
            return
        }

        Glide.with(imageView.context)
            .load(url)
            .placeholder(placeholderId)
            .override(width, height)
            .centerCrop()
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(imageView)
    }

    /**
     * Load image untuk thumbnail
     */
    fun loadThumbnail(
        imageView: ImageView,
        url: String?,
        placeholderId: Int = R.drawable.placeholder
    ) {
        loadImageWithSize(
            imageView,
            url,
            AppConstants.THUMB_WIDTH,
            AppConstants.THUMB_HEIGHT,
            placeholderId
        )
    }

    /**
     * Load image dengan circular crop
     */
    fun loadCircularImage(
        imageView: ImageView,
        url: String?,
        placeholderId: Int = R.drawable.placeholder
    ) {
        if (url.isNullOrEmpty()) {
            imageView.setImageResource(placeholderId)
            return
        }

        Glide.with(imageView.context)
            .load(url)
            .placeholder(placeholderId)
            .circleCrop()
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(imageView)
    }

    /**
     * Clear image cache
     */
    fun clearCache(context: android.content.Context) {
        Glide.get(context).clearDiskCache()
        Glide.get(context).clearMemory()
    }

    /**
     * Pause requests (saat list scrolling)
     */
    fun pauseRequests(context: android.content.Context) {
        Glide.with(context).pauseRequests()
    }

    /**
     * Resume requests
     */
    fun resumeRequests(context: android.content.Context) {
        Glide.with(context).resumeRequests()
    }
}

// Extension function untuk ImageView
fun ImageView.loadImage(url: String?) {
    ImageLoader.loadImage(this, url)
}

fun ImageView.loadImageWithSize(url: String?, width: Int, height: Int) {
    ImageLoader.loadImageWithSize(this, url, width, height)
}

fun ImageView.loadThumbnail(url: String?) {
    ImageLoader.loadThumbnail(this, url)
}

fun ImageView.loadCircular(url: String?) {
    ImageLoader.loadCircularImage(this, url)
}
