package com.iab.omid.library.mmadbridge;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class Omid {
    private static b INSTANCE;

    static {
        INSTANCE = new b();
    }

    private Omid() {
    }

    public static void activate(Context r3) {
        INSTANCE.a(r3.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.a();
    }

    public static boolean isActive() {
        return INSTANCE.b();
    }

    public static void updateLastActivity() {
        INSTANCE.c();
    }
}
