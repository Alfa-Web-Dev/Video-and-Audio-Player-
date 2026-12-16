package com.rocks.music.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes6.dex */
public class FirebaseAnalyticsUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f69176a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f69177b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f69178c = true;

    static {
    }

    public static void a(Context r3, String r4, String r5) {
        if (r3 == null) goto L11;
        if (f69178c == true) goto L12;
        FirebaseAnalytics r6 = FirebaseAnalytics.getInstance(r3);     // Catch: Exception -> L8
        Bundle r7 = new Bundle();     // Catch: Exception -> L8
        r7.putString("click_event", r4);     // Catch: Exception -> L8
        r7.putString("value", r4);     // Catch: Exception -> L8
        r7.putString("item_name", r4);     // Catch: Exception -> L8
        r6.a(r5, r7);     // Catch: Exception -> L8
        return;
    L12:
        return;
    L13:
        return;
    }

    public static void b(Activity r3, String r4) {
        if (f69176a == true) goto L11;
        if (r3 == null) goto L12;
        FirebaseAnalytics r5 = FirebaseAnalytics.getInstance(r3);     // Catch: Exception -> L8
        Bundle r6 = new Bundle();     // Catch: Exception -> L8
        r6.putString("screen_name", r4);     // Catch: Exception -> L8
        r6.putString("screen_class", r3.getClass().getName());     // Catch: Exception -> L8
        r5.a("screen_view", r6);     // Catch: Exception -> L8
        return;
    L12:
        return;
    L11:
        return;
    }

    public static void c(Context r3, String r4, String r5) {
        if (r3 == null) goto L11;
        if (f69177b == true) goto L12;
        FirebaseAnalytics.getInstance(r3).c(r4, r5);     // Catch: Exception -> L8
        return;
    L12:
        return;
    L13:
        return;
    }
}
