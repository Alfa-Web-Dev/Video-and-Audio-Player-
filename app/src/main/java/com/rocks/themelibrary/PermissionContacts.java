package com.rocks.themelibrary;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class PermissionContacts {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f74846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String[] f74847b;

    static {
        f74847b = new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    public static void a(Context r3) {
        f74846a = r3;
    }
}
