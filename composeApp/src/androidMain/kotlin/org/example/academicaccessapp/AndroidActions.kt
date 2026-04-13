package org.example.academicaccessapp


import android.content.Context
import android.content.Intent
import android.net.Uri

class AndroidActions(private val context: Context) {

    fun dial(phone: String) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
        context.startActivity(intent)
    }

    fun email(email: String, subject: String = "Academic Access App Inquiry") {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$email")
            putExtra(Intent.EXTRA_SUBJECT, subject)
        }
        context.startActivity(intent)
    }

    fun openAdmissions() {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.ucc.edu.jm/apply")))
    }

    fun openWebView(title: String, url: String) {
        val intent = Intent(context, WebViewActivity::class.java).apply {
            putExtra("title", title)
            putExtra("url", url)
        }
        context.startActivity(intent)
    }
}