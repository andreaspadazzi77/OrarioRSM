package it.rsm.orario

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/** Schermata mostrata quando si aggiunge (o si riconfigura) il widget: scelta dello sfondo. */
class WidgetConfig : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setResult(RESULT_CANCELED)
        val id = intent?.extras?.getInt(AppWidgetManager.EXTRA_APPWIDGET_ID, AppWidgetManager.INVALID_APPWIDGET_ID)
            ?: AppWidgetManager.INVALID_APPWIDGET_ID
        if (id == AppWidgetManager.INVALID_APPWIDGET_ID) { finish(); return }

        fun scegli(v: String) {
            WidgetOrario.salvaSfondo(this, id, v)
            WidgetOrario.aggiorna(this, AppWidgetManager.getInstance(this), id)
            setResult(RESULT_OK, Intent().putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, id))
            finish()
        }

        val d = resources.displayMetrics.density
        val col = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding((24 * d).toInt(), (24 * d).toInt(), (24 * d).toInt(), (24 * d).toInt())
        }
        col.addView(TextView(this).apply {
            text = "Sfondo del widget"; textSize = 20f; gravity = Gravity.START
            setPadding(0, 0, 0, (16 * d).toInt())
        })
        col.addView(Button(this).apply { text = "Bianco"; setOnClickListener { scegli(WidgetOrario.BIANCO) } })
        col.addView(Button(this).apply { text = "Semitrasparente"; setOnClickListener { scegli(WidgetOrario.TRASPARENTE) } })
        setContentView(col)
    }
}
