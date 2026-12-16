package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class HomeWatcherReceiver extends BroadcastReceiver {
    private qam qam;

    public interface qam {
    }

    public HomeWatcherReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r6, Intent r7) {
        if (r7 == null) goto L26;
        String r3 = r7.getAction();     // Catch: Throwable -> L11
        Log.i("HomeReceiver", "onReceive: action: ".concat(String.valueOf(r3)));     // Catch: Throwable -> L11
        if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(r3) == false) goto L24;
        String r8 = r7.getStringExtra("reason");     // Catch: Throwable -> L11
        Log.i("HomeReceiver", "reason: ".concat(String.valueOf(r8)));     // Catch: Throwable -> L11
        if ("homekey".equals(r8) == false) goto L14;
        Log.i("HomeReceiver", "homekey");     // Catch: Throwable -> L11
        return;
    L14:
        if ("recentapps".equals(r8) == false) goto L18;
        Log.i("HomeReceiver", "long press home key or activity switch");     // Catch: Throwable -> L11
        return;
    L18:
        if ("assist".equals(r8) == false) goto L25;
        Log.i("HomeReceiver", "assist");     // Catch: Throwable -> L11
        return;
    L25:
        return;
    L24:
        return;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "c+EgkDS9fcSIT8VviRKlIU3rPw==", "VOAfkAC5YNGF", 50);
        return;
    }
}
