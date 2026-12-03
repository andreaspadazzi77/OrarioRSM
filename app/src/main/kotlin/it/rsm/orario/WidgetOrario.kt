package it.rsm.orario

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.RemoteViews
import it.rsm.orario.core.Calcolo
import it.rsm.orario.core.Modalita
import it.rsm.orario.core.Regole
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

/** Widget della schermata Home: ridimensionabile, con sfondo bianco o semitrasparente (scelto per ogni widget). */
class WidgetOrario : AppWidgetProvider() {
    override fun onUpdate(context: Context, m: AppWidgetManager, ids: IntArray) = ids.forEach { aggiorna(context, m, it) }

    override fun onAppWidgetOptionsChanged(context: Context, m: AppWidgetManager, id: Int, nuove: android.os.Bundle) =
        aggiorna(context, m, id)

    override fun onDeleted(context: Context, ids: IntArray) {
        val e = prefs(context).edit(); ids.forEach { e.remove("sfondo_$it") }; e.apply()
    }

    companion object {
        const val BIANCO = "bianco"
        const val TRASPARENTE = "trasparente"

        private fun prefs(c: Context) = c.getSharedPreferences("widget_rsm", Context.MODE_PRIVATE)
        fun sfondo(c: Context, id: Int): String = prefs(c).getString("sfondo_$id", BIANCO) ?: BIANCO
        fun salvaSfondo(c: Context, id: Int, v: String) = prefs(c).edit().putString("sfondo_$id", v).apply()

        fun aggiornaTutti(context: Context) {
            val c = context.applicationContext
            val m = AppWidgetManager.getInstance(c)
            m.getAppWidgetIds(ComponentName(c, WidgetOrario::class.java)).forEach { aggiorna(c, m, it) }
        }

        fun aggiorna(context: Context, m: AppWidgetManager, id: Int) {
            val opts = m.getAppWidgetOptions(id)
            val larghezza = opts.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH, 250)
            val altezza = opts.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT, 110)
            val corto = larghezza < 250

            val oggi = LocalDate.now()
            val venerdi = oggi.dayOfWeek == DayOfWeek.FRIDAY
            val archivio = Archivio(context)
            val stato = archivio.carica(venerdi)
            val r = Calcolo.calcola(stato)

            fun sveglia(rif: Int?) = rif?.let { Calcolo.fmt(it - Regole.MINUTI_SVEGLIA_ANTICIPO) }
            val su = sveglia(archivio.svegliaUscita)
            val sp = sveglia(archivio.svegliaPausa)
            val perm = stato.permessoMin.takeIf { it > 0 }
            val str = if (perm == null) stato.straordinarioEffettivo.takeIf { it > 0 } else null
            val intr = stato.durataInterruzione.takeIf { it > 0 }

            // Caratteri sempre della stessa dimensione: se il widget è troppo basso per mostrare
            // tutto il contenuto del formato esteso, si passa al formato compatto (solo orari).
            val haNota = r?.uscitaAggiornata != null || r == null
            val necessaria = 104 + (if (su != null || sp != null) 30 else 0) +
                (if (perm != null || str != null || intr != null) 26 else 0) + (if (haNota) 14 else 0)
            val compatto = altezza < necessaria

            val rv = RemoteViews(context.packageName, if (compatto) R.layout.widget_orario_compatto else R.layout.widget_orario)
            rv.setInt(R.id.root, "setBackgroundResource",
                if (sfondo(context, id) == TRASPARENTE) R.drawable.widget_sfondo_trasp else R.drawable.widget_sfondo_bianco)

            rv.setTextViewText(R.id.ingresso, r?.let { Calcolo.fmt(it.ingressoMostrato) } ?: "--:--")
            rv.setTextViewText(R.id.uscita, r?.let { Calcolo.fmt(it.uscitaAggiornata ?: it.uscita) } ?: "--:--")

            if (compatto) {
                fun vis(vid: Int, on: Boolean) = rv.setViewVisibility(vid, if (on) View.VISIBLE else View.GONE)
                val haSv = su != null || sp != null
                val haEx = perm != null || str != null || intr != null
                // Due righe: sveglie (pausa e uscita affiancate), poi permesso/straordinario/interruzione.
                vis(R.id.col_badge, haSv || haEx)
                vis(R.id.r_sv, haSv)
                vis(R.id.r_ex, haEx)
                vis(R.id.b_pausa, sp != null)
                vis(R.id.b_uscita, su != null)
                val stretto = larghezza < 300
                fun badge(vid: Int, iniziale: String, durata: Int?) {
                    vis(vid, durata != null)
                    if (durata != null) rv.setTextViewText(vid, if (stretto) iniziale else "$iniziale ${Calcolo.fmtOre(durata)}")
                }
                badge(R.id.t_b_perm, "P", perm)
                badge(R.id.t_b_str, "S", str)
                badge(R.id.t_b_int, "I", intr)
            } else {
                rv.setTextViewText(R.id.titolo,
                    "Orario RSM · " + oggi.format(DateTimeFormatter.ofPattern("EEE d MMM", Locale.ITALY)))
                rv.setTextViewText(R.id.modalita, if (stato.modalita == Modalita.PRESENZA) "Presenza" else "Smart working")
                val nota = when {
                    r == null -> "Nessun orario inserito"
                    r.uscitaAggiornata != null -> "Prevista " + Calcolo.fmt(r.uscita)
                    else -> null
                }
                rv.setViewVisibility(R.id.nota, if (nota != null) View.VISIBLE else View.GONE)
                if (nota != null) rv.setTextViewText(R.id.nota, nota)

                fun chip(box: Int, txt: Int, testo: String?) {
                    rv.setViewVisibility(box, if (testo != null) View.VISIBLE else View.GONE)
                    if (testo != null) rv.setTextViewText(txt, testo)
                }
                val sv = if (corto) "" else "Sveglia "
                chip(R.id.c_sveglia_uscita, R.id.t_sveglia_uscita, su?.let { "${sv}uscita $it".replaceFirstChar { c -> c.uppercase() } })
                chip(R.id.c_sveglia_pausa, R.id.t_sveglia_pausa, sp?.let { "${sv}pausa $it".replaceFirstChar { c -> c.uppercase() } })
                rv.setViewVisibility(R.id.riga_sveglie, if (su != null || sp != null) View.VISIBLE else View.GONE)

                chip(R.id.c_permesso, R.id.t_permesso, perm?.let { "Permesso ${Calcolo.fmtOre(it)}" })
                chip(R.id.c_straordinario, R.id.t_straordinario, str?.let { (if (corto) "Straord. " else "Straordinario ") + Calcolo.fmtOre(it) })
                chip(R.id.c_interruzione, R.id.t_interruzione, intr?.let { (if (corto) "Interr. " else "Interruzione ") + Calcolo.fmtOre(it) })
                rv.setViewVisibility(R.id.riga_extra, if (perm != null || str != null || intr != null) View.VISIBLE else View.GONE)
            }

            val apri = PendingIntent.getActivity(
                context, 0, Intent(context, MainActivity::class.java),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )
            rv.setOnClickPendingIntent(R.id.root, apri)
            m.updateAppWidget(id, rv)
        }
    }
}
