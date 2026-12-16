package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;

/* JADX INFO: loaded from: classes5.dex */
public class j extends a<com.mbridge.msdk.foundation.entity.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static j f53531a;

    private j(f r3) {
        super(r3);
    }

    public static j a(f r3) {
        if (f53531a != null) goto L16;
        monitor-enter(j.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53531a != null) goto L11;
        f53531a = new j(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(j.class);     // Catch: Throwable -> L9
    L16:
        return f53531a;
    }

    public synchronized void b(String r3) {
        monitor-enter(this);
        com.mbridge.msdk.foundation.db.middle.a.b().a(r3);     // Catch: Throwable -> L9
        if (a(r3) == true) goto L6;
    L11:
        monitor-exit(this);
        return;
    L6:
        if (getReadableDatabase() == null) goto L11;
        getReadableDatabase().execSQL("UPDATE frequence Set impression_count=impression_count+1 WHERE id= ?", new Object[]{r3});     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized void d() {
        monitor-enter(this);
        long r3 = System.currentTimeMillis() - 86400000;     // Catch: Throwable -> L7 Exception -> L12
        com.mbridge.msdk.foundation.db.middle.a.b().a(r3);     // Catch: Throwable -> L7 Exception -> L12
        String[] r4 = {String.valueOf(r3)};     // Catch: Throwable -> L7 Exception -> L12
        if (getWritableDatabase() == null) goto L10;
        getWritableDatabase().delete("frequence", "ts< ? ", r4);     // Catch: Throwable -> L7 Exception -> L12
    L7:
        th = move-exception;
        throw th;
    L10:
        monitor-exit(this);
    }

    public synchronized void b(com.mbridge.msdk.foundation.entity.g r3) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (a(r3.a()) == true) goto L9;
        a(r3);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }

    public synchronized boolean a(String r6) {
        monitor-enter(this);
        Cursor r3 = null;
        monitor-enter(r6);     // Catch: Throwable -> L25 Exception -> L29
        Cursor r4 = getReadableDatabase().rawQuery("SELECT id FROM frequence WHERE id= ?", new String[]{r6});     // Catch: Throwable -> L16
        if (r4 != null) goto L8;
    L18:
        monitor-exit(r6);     // Catch: Throwable -> L16
        if (r4 == null) goto L21;
        r4.close();     // Catch: Throwable -> L14
    L21:
        monitor-exit(this);
        return false;
    L8:
        if (r4.getCount() <= 0) goto L18;
        monitor-exit(r6);     // Catch: Throwable -> L16
        r4.close();     // Catch: Throwable -> L14
        monitor-exit(this);
        return true;
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25 Exception -> L29
    L14:
        th = move-exception;
        throw th;
    L29:
        if (0 == 0) goto L34;
        r3.close();     // Catch: Throwable -> L14
    L34:
        return false;
    L25:
        th = move-exception;
        if (0 == 0) goto L28;
        r3.close();     // Catch: Throwable -> L14
    L28:
        throw th;     // Catch: Throwable -> L14
    }

    private synchronized long a(com.mbridge.msdk.foundation.entity.g r7) {
        monitor-enter(this);
        com.mbridge.msdk.foundation.db.middle.a.b().a(r7);     // Catch: Throwable -> L11 Exception -> L14
        ContentValues r3 = new ContentValues();     // Catch: Throwable -> L11 Exception -> L14
        r3.put("id", r7.a());     // Catch: Throwable -> L11 Exception -> L14
        r3.put("fc_a", Integer.valueOf(r7.c()));     // Catch: Throwable -> L11 Exception -> L14
        r3.put("fc_b", Integer.valueOf(r7.d()));     // Catch: Throwable -> L11 Exception -> L14
        r3.put("ts", Long.valueOf(r7.f()));     // Catch: Throwable -> L11 Exception -> L14
        r3.put("impression_count", Integer.valueOf(r7.e()));     // Catch: Throwable -> L11 Exception -> L14
        r3.put("click_count", Integer.valueOf(r7.b()));     // Catch: Throwable -> L11 Exception -> L14
        r3.put("ts", Long.valueOf(r7.f()));     // Catch: Throwable -> L11 Exception -> L14
        if (getWritableDatabase() != null) goto L8;
        monitor-exit(this);
        return -1;
    L8:
        long r4 = getWritableDatabase().insert("frequence", null, r3);     // Catch: Throwable -> L11 Exception -> L14
        monitor-exit(this);
        return r4;
    L11:
        th = move-exception;
        throw th;
    L15:
        return -1;
    }
}
