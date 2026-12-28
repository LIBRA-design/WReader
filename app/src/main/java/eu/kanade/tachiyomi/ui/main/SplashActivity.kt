package eu.kanade.tachiyomi.ui.main

import android.annotation.SuppressLint
import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.WindowManager
import android.webkit.JavascriptInterface
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout

/**
 * Plays the bundled WReader logo animation once, then opens the existing MainActivity.
 * The animation is a local asset; network access is disabled in its WebView.
 */
class SplashActivity : Activity() {

    private var webView: WebView? = null
    private var hasNavigated = false
    private val handler = Handler(Looper.getMainLooper())
    private val fallback = Runnable { openMainActivity() }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
        )
        window.statusBarColor = Color.BLACK
        window.navigationBarColor = Color.BLACK

        val view = WebView(this).apply {
            setBackgroundColor(Color.BLACK)
            isVerticalScrollBarEnabled = false
            isHorizontalScrollBarEnabled = false
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = false
            settings.allowFileAccess = true
            settings.allowContentAccess = false
            settings.allowFileAccessFromFileURLs = false
            settings.allowUniversalAccessFromFileURLs = false
            settings.blockNetworkLoads = true
            settings.setSupportZoom(false)
            addJavascriptInterface(SplashBridge(), "WReaderSplash")
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView?,
                    request: WebResourceRequest?,
                ): Boolean = true

                override fun onReceivedError(
                    view: WebView?,
                    request: WebResourceRequest?,
                    error: android.webkit.WebResourceError?,
                ) {
                    if (request?.isForMainFrame == true) openMainActivity()
                }
            }
        }
        webView = view
        setContentView(
            view,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT,
            ),
        )

        // Safety fallback: never leave the user on the splash if WebView fails.
        handler.postDelayed(fallback, 8_000L)
        view.loadUrl("file:///android_asset/wreader_splash.html")
    }

    private inner class SplashBridge {
        @JavascriptInterface
        fun finished() {
            runOnUiThread { openMainActivity() }
        }
    }

    private fun openMainActivity() {
        if (hasNavigated || isFinishing) return
        hasNavigated = true
        handler.removeCallbacks(fallback)
        startActivity(intentForMainActivity())
        finish()
    }

    private fun intentForMainActivity() =
        android.content.Intent(this, MainActivity::class.java).apply {
            action = android.content.Intent.ACTION_MAIN
        }

    override fun onDestroy() {
        handler.removeCallbacks(fallback)
        webView?.apply {
            stopLoading()
            removeJavascriptInterface("WReaderSplash")
            destroy()
        }
        webView = null
        super.onDestroy()
    }
}
