package com.mbridge.msdk.config.component.common.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b f52010c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f52011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Object> f52012b;

    private b(Context r3, String r4) {
        this.f52012b = new ConcurrentHashMap();
        if (r3 == null) goto L10;
        if (TextUtils.isEmpty(r4) == false) goto L7;
        r4 = "mbridge_component_sp";
    L7:
        this.f52011a = r3.getSharedPreferences(r4, 0);
        return;
    L10:
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static b a(Context r3) {
        if (f52010c != null) goto L16;
        monitor-enter(b.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f52010c != null) goto L11;
        f52010c = new b(r3, "mbridge_component_sp");     // Catch: Throwable -> L9
    L11:
        monitor-exit(b.class);     // Catch: Throwable -> L9
    L16:
        return f52010c;
    }

    public void b(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        SharedPreferences.Editor r5 = this.f52011a.edit();
        r5.putString(r3, r4);
        r5.apply();
        a(r3, r4);
    }

    public void b(String r3, int r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        SharedPreferences.Editor r5 = this.f52011a.edit();
        r5.putInt(r3, r4);
        r5.apply();
        a(r3, Integer.valueOf(r4));
    }

    public String a(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r4;
    L5:
        Object r5 = a(r3);
        if ((r5 instanceof String) == true) goto L8;
        String r6 = this.f52011a.getString(r3, r4);
        a(r3, r6);
        return r6;
    L8:
        return (String) r5;
    }

    public int a(String r3, int r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r4;
    L5:
        Object r5 = a(r3);
        if ((r5 instanceof Integer) == true) goto L8;
        int r6 = this.f52011a.getInt(r3, r4);
        a(r3, Integer.valueOf(r6));
        return r6;
    L8:
        return ((Integer) r5).intValue();
    }

    public long a(String r3, long r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r4;
    L5:
        Object r5 = a(r3);
        if ((r5 instanceof Long) == true) goto L8;
        long r6 = this.f52011a.getLong(r3, r4);
        a(r3, Long.valueOf(r6));
        return r6;
    L8:
        return ((Long) r5).longValue();
    }

    public float a(String r3, float r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r4;
    L5:
        Object r5 = a(r3);
        if ((r5 instanceof Float) == true) goto L8;
        float r6 = this.f52011a.getFloat(r3, r4);
        a(r3, Float.valueOf(r6));
        return r6;
    L8:
        return ((Float) r5).floatValue();
    }

    public boolean a(String r3, boolean r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r4;
    L5:
        Object r5 = a(r3);
        if ((r5 instanceof Boolean) == true) goto L8;
        boolean r6 = this.f52011a.getBoolean(r3, r4);
        a(r3, Boolean.valueOf(r6));
        return r6;
    L8:
        return ((Boolean) r5).booleanValue();
    }

    private Object a(String r3) {
        return this.f52012b.get(r3);
    }

    private void a(String r3, Object r4) {
        if (TextUtils.isEmpty(r3) == true) goto L8;
        if (r4 == null) goto L9;
        this.f52012b.put(r3, r4);
        return;
    L9:
        return;
    }
}
