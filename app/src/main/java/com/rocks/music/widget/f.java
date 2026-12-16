package com.rocks.music.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.os.Bundle;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class f {
    public static /* bridge */ /* synthetic */ boolean a(AppWidgetManager r3, ComponentName r4, Bundle r5, PendingIntent r6) {
        return r3.requestPinAppWidget(r4, r5, r6);
    }
}
