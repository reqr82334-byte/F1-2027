package com.flowlae.f1glass

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

private fun createWidgetViews(context: Context, layoutId: Int, wide: Boolean): RemoteViews {
    val views = RemoteViews(context.packageName, layoutId)
    val intent = Intent(context, MainActivity::class.java)
    val pendingIntent = PendingIntent.getActivity(
        context, if (wide) 2027 else 16, intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )
    views.setOnClickPendingIntent(R.id.f1_widget_root, pendingIntent)
    views.setTextViewText(R.id.widget_driver_name, "CHARLES LECLERC")
    views.setTextViewText(R.id.widget_driver_number, "16")
    views.setTextViewText(R.id.widget_points, "—")
    views.setTextViewText(R.id.widget_position, "—")
    views.setTextViewText(
        R.id.widget_footer,
        if (wide) "КАЛЕНДАРЬ СЕЗОНА 2027 · ОЖИДАЕМ ПОДТВЕРЖДЕНИЯ FIA"
        else "F1 2027 · ОЖИДАЕМ КАЛЕНДАРЬ"
    )
    return views
}

class F1CompactWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { manager.updateAppWidget(it, createWidgetViews(context, R.layout.widget_f1_compact, false)) }
    }
}

class F1WideWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { manager.updateAppWidget(it, createWidgetViews(context, R.layout.widget_f1_wide, true)) }
    }
}