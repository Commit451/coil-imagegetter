package com.commit451.coilimagegetter.sample

import android.os.Bundle
import android.text.Spanned
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.parseAsHtml
import androidx.lifecycle.lifecycleScope
import com.commit451.coilimagegetter.CoilImageGetter
import com.commit451.coilimagegetter.sample.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.coroutines.executeAsync
import org.commonmark.parser.Parser
import org.commonmark.renderer.html.HtmlRenderer

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val client = OkHttpClient.Builder()
        .build()
    private val renderer: HtmlRenderer = HtmlRenderer.builder()
        .build()
    private val parser: Parser = Parser.builder()
        .build()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        lifecycleScope.launch {
            val deferred = async(Dispatchers.IO) {
                loadReadmeAsSpanned()
            }
            binding.textView.text = deferred.await()
        }
    }

    private suspend fun loadReadmeAsHtml(): String {
        val request = Request.Builder()
            .url("https://raw.githubusercontent.com/Jawnnypoo/open-meh/master/README.md")
            .build()
        val result = client.newCall(request).executeAsync()
        val markdown = result.body.string()

        val document = parser.parse(markdown)
        return renderer.render(document)
    }

    private suspend fun loadReadmeAsSpanned(): Spanned {
        val html = loadReadmeAsHtml()
        val getter = CoilImageGetter(
            textView = binding.textView,
            sourceModifier = { source ->
                if (source.startsWith("http")) {
                    source
                } else {
                    "https://raw.githubusercontent.com/Jawnnypoo/open-meh/master/$source"
                }
            }
        )

        return html.parseAsHtml(imageGetter = getter, tagHandler = null)
    }
}
