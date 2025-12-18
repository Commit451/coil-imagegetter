package com.commit451.coilimagegetter

import android.graphics.Canvas
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.text.Html
import android.widget.TextView
import coil3.ImageLoader
import coil3.SingletonImageLoader
import coil3.asDrawable
import coil3.request.ImageRequest

/**
 * An [Html.ImageGetter] implementation that uses Coil to load images.
 * @param textView the [TextView] which will receive the formatted HTML
 * @param imageLoader Allows you to specify your own imageLoader
 * @param sourceModifier Allows you to modify the source (typically a URL) of the image before it
 * is loaded as a drawable. This can be used to take an image that has path references such as
 * "images/cat.png" and fully resolve the path to a URL that can be loaded successfully via Coil.
 */
open class CoilImageGetter(
    private val textView: TextView,
    private val imageLoader: ImageLoader = SingletonImageLoader.get(textView.context),
    private val sourceModifier: ((source: String) -> String)? = null
) : Html.ImageGetter {

    override fun getDrawable(source: String): Drawable {
        val finalSource = sourceModifier?.invoke(source) ?: source

        val drawablePlaceholder = DrawablePlaceHolder()
        val imageRequestBuilder = ImageRequest.Builder(textView.context)
            .data(finalSource)
            .target { drawable ->
                drawablePlaceholder.updateDrawable(drawable.asDrawable(textView.resources))
                // invalidating the drawable doesn't seem to be enough...
                textView.text = textView.text
            }
        imageLoader.enqueue(imageRequestBuilder.build())
        // Since this loads async, we return a "blank" drawable, which we update
        // later
        return drawablePlaceholder
    }

    @Suppress("DEPRECATION")
    private class DrawablePlaceHolder : BitmapDrawable() {

        private var drawable: Drawable? = null

        override fun draw(canvas: Canvas) {
            drawable?.draw(canvas)
        }

        fun updateDrawable(drawable: Drawable) {
            this.drawable = drawable
            val width = drawable.intrinsicWidth
            val height = drawable.intrinsicHeight
            drawable.setBounds(0, 0, width, height)
            setBounds(0, 0, width, height)
        }
    }
}
