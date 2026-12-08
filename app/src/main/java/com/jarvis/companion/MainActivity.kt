
package com.jarvis.companion

import android.app.Activity
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import android.content.Intent

class MainActivity : Activity() {

    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        webView = WebView(this)
        setContentView(webView)

        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true

        webView.addJavascriptInterface(
            AndroidBridge(), "AndroidBridge"
        )

        webView.webViewClient = WebViewClient()

        webView.loadUrl(
            "https://ais-dev-7w2ce2i2wkfifhhkqmaeob-815096561622.asia-southeast1.run.app"
        )
    }

    inner class AndroidBridge {

        @JavascriptInterface
        fun launchApp(packageName: String): Boolean {
            val allowedApps = setOf(
                "com.instagram.android",
                "com.google.android.youtube",
                "com.android.chrome"
            )

            if (packageName !in allowedApps) return false

            return try {
                val intent = packageManager
                    .getLaunchIntentForPackage(packageName)

                if (intent != null) {
                    startActivity(intent)
                    true
                } else {
                    false
                }
            } catch (e: Exception) {
                false
            }
        }
    }
}
