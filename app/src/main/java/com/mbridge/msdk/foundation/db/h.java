package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.Campaign;

/* JADX INFO: loaded from: classes5.dex */
public class h extends a<Campaign> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f53528a = "com.mbridge.msdk.foundation.db.h";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static h f53529b;

    static {
    }

    private h(f r3) {
        super(r3);
    }

    public static h a(f r3) {
        if (f53529b != null) goto L16;
        monitor-enter(h.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53529b != null) goto L11;
        f53529b = new h(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(h.class);     // Catch: Throwable -> L9
    L16:
        return f53529b;
    }

    private synchronized void c(String r5) {
        monitor-enter(this);
    L10:
        q0.c(f53528a, "resetTimeAndTimestamp error");     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    L5:
        if (getWritableDatabase() != null) goto L8;
        monitor-exit(this);
        return;
    L8:
        ContentValues r3 = new ContentValues();     // Catch: Throwable -> L10
        r3.put("first_insert_timestamp", 0);     // Catch: Throwable -> L10
        r3.put("play_time", 0);     // Catch: Throwable -> L10
        getWritableDatabase().update("dailyplaycap", r3, "unit_id = ?", new String[]{r5});     // Catch: Throwable -> L10
        goto L11
    }

    public synchronized void b(String r16) {
        monitor-enter(this);
        Cursor r3 = null;
    L19:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L17
        if (0 != 0) goto L42;
    L32:
        monitor-exit(this);
        return;
    L42:
        r3.close();     // Catch: Throwable -> L40
        goto L32
    L5:
        if (getWritableDatabase() != null) goto L8;
        monitor-exit(this);
        return;
    L8:
        ContentValues r4 = new ContentValues();     // Catch: Throwable -> L17 Exception -> L19
        long r5 = System.currentTimeMillis();     // Catch: Throwable -> L17 Exception -> L19
        if (a(r16) == false) goto L26;
        r3 = getReadableDatabase().rawQuery("SELECT * FROM dailyplaycap where unit_id = ?", new String[]{r16});     // Catch: Throwable -> L17 Exception -> L19
        if (r3 != null) goto L13;
    L21:
        long r9 = 0;
        long r11 = 0;
    L23:
        if (r9 != 0) goto L25;
        r4.put("first_insert_timestamp", Long.valueOf(r5));     // Catch: Throwable -> L17 Exception -> L19
    L25:
        r4.put("play_time", Long.valueOf(r11 + 1));     // Catch: Throwable -> L17 Exception -> L19
        getWritableDatabase().update("dailyplaycap", r4, "unit_id = ?", new String[]{r16});     // Catch: Throwable -> L17 Exception -> L19
    L27:
        if (r3 == null) goto L32;
    L13:
        if (r3.getCount() <= 0) goto L21;
        r3.moveToFirst();     // Catch: Throwable -> L17 Exception -> L19
        r9 = r3.getLong(r3.getColumnIndex("first_insert_timestamp"));     // Catch: Throwable -> L17 Exception -> L19
        r11 = r3.getInt(r3.getColumnIndex("play_time"));     // Catch: Throwable -> L17 Exception -> L19
        if ((r5 - 86400000) <= r9) goto L23;
        c(r16);     // Catch: Throwable -> L17 Exception -> L19
        r11 = 0;
        goto L23
    L26:
        r4.put("first_insert_timestamp", Long.valueOf(r5));     // Catch: Throwable -> L17 Exception -> L19
        r4.put("play_time", 1L);     // Catch: Throwable -> L17 Exception -> L19
        r4.put(MBridgeConstans.PROPERTIES_UNIT_ID, r16);     // Catch: Throwable -> L17 Exception -> L19
        getWritableDatabase().insert("dailyplaycap", null, r4);     // Catch: Throwable -> L17 Exception -> L19
    L17:
        th = move-exception;
        if (0 == 0) goto L48;
        r3.close();     // Catch: Throwable -> L41
    L48:
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        throw th;
    }

    public synchronized boolean a(String r4) {
        monitor-enter(this);
        Cursor r5 = getReadableDatabase().rawQuery("SELECT play_time FROM dailyplaycap WHERE unit_id= ?", new String[]{r4});     // Catch: Throwable -> L16
        if (r5 != null) goto L7;
    L12:
        if (r5 == null) goto L14;
        r5.close();     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return false;
    L7:
        if (r5.getCount() <= 0) goto L12;
        r5.close();     // Catch: Throwable -> L16
        monitor-exit(this);
        return true;
    L17:
        return false;
    }

    public boolean a(String r11, int r12) {
        Cursor r3 = null;
        boolean r4 = false;
        r3 = getReadableDatabase().rawQuery("SELECT * FROM dailyplaycap where unit_id = ?", new String[]{r11});     // Catch: Throwable -> L15
        if (r3 != null) goto L6;
    L21:
        if (r3 != null) goto L34;
        return r4;
    L34:
        r3.close();     // Catch: Throwable -> L32
    L27:
        return r4;
    L6:
        if (r3.getCount() <= 0) goto L21;
        if (r3.moveToFirst() == false) goto L21;
        long r5 = r3.getLong(r3.getColumnIndex("first_insert_timestamp"));     // Catch: Throwable -> L15
        long r6 = r3.getInt(r3.getColumnIndex("play_time"));     // Catch: Throwable -> L15
        if (r5 == 0) goto L21;
        if ((System.currentTimeMillis() - 86400000) <= r5) goto L17;
        c(r11);     // Catch: Throwable -> L15
        goto L21
    L17:
        if (r12 <= 0) goto L21;
        if (r6 < r12) goto L21;
        r4 = true;
    L15:
        th = move-exception;
        q0.c(f53528a, "isOverCap is error" + th);     // Catch: Throwable -> L28
        if (r3 == null) goto L27;
    L28:
        th = move-exception;
        if (r3 != null) goto L38;
    L31:
        throw th;
    L38:
        r3.close();     // Catch: Throwable -> L33
        goto L31
    }
}
