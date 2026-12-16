package com.afollestad.materialdialogs.util;

import android.content.Context;
import android.graphics.Typeface;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: classes2.dex */
public class TypefaceHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SimpleArrayMap f22365a = null;

    static {
        f22365a = new SimpleArrayMap();
    }

    public static Typeface a(Context r3, String r4) {
        SimpleArrayMap r5 = f22365a;
        monitor-enter(r5);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r5.containsKey(r4) == false) goto L20;
        Typeface r6 = (Typeface) r5.get(r4);     // Catch: Throwable -> L9
        monitor-exit(r5);     // Catch: Throwable -> L9
        return r6;
    L20:
        Typeface r7 = Typeface.createFromAsset(r3.getAssets(), String.format("fonts/%s", new Object[]{r4}));     // Catch: Throwable -> L9 RuntimeException -> L11
        r5.put(r4, r7);     // Catch: Throwable -> L9 RuntimeException -> L11
        monitor-exit(r5);     // Catch: Throwable -> L9
        return r7;
    L12:
        return null;
    }
}
