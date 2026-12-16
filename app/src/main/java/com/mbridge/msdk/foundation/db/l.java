package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class l extends a<com.mbridge.msdk.foundation.entity.h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f53534a;

    static {
    }

    private l(f r3) {
        super(r3);
    }

    public static l a(f r3) {
        if (f53534a != null) goto L16;
        monitor-enter(l.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53534a != null) goto L11;
        f53534a = new l(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(l.class);     // Catch: Throwable -> L9
    L16:
        return f53534a;
    }

    public synchronized void a(String r4) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (getWritableDatabase() == null) goto L9;
        getWritableDatabase().delete(MBridgeConstans.PROPERTIES_UNIT_ID, "unitId = ?", new String[]{r4 + ""});     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }

    public synchronized void a(String r3, String r4, int r5) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (getWritableDatabase() != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        ContentValues r6 = new ContentValues();     // Catch: Throwable -> L10
        r6.put("placement_id", r3);     // Catch: Throwable -> L10
        r6.put("unitId", r4);     // Catch: Throwable -> L10
        r6.put("ad_type", Integer.valueOf(r5));     // Catch: Throwable -> L10
        getWritableDatabase().insert(MBridgeConstans.PROPERTIES_UNIT_ID, null, r6);     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public synchronized List<com.mbridge.msdk.foundation.entity.i> a(int r6) {
        monitor-enter(this);
        Cursor r3 = null;
        ArrayList r4 = null;
        r4 = null;
        r3 = null;
        Cursor r5 = getReadableDatabase().rawQuery("select * from unit_id WHERE ad_type = ?", new String[]{String.valueOf(r6)});     // Catch: Throwable -> L24 Exception -> L26
        if (r5 != null) goto L54;
    L22:
        if (r5 != null) goto L50;
    L36:
        monitor-exit(this);
        return r4;
    L50:
        r5.close();     // Catch: Throwable -> L33 Exception -> L43
        goto L36
    L54:
    L14:
        th = th;
        r3 = r5;
    L38:
        if (r3 != null) goto L45;
    L40:
        throw th;     // Catch: Throwable -> L33
    L45:
        r3.close();     // Catch: Throwable -> L33 Exception -> L44
    L20:
        e = e;
        ArrayList r7 = null;
    L19:
        r3 = r5;
    L28:
        e.printStackTrace();     // Catch: Throwable -> L24
        if (r3 == null) goto L35;
        r5 = r3;
        r4 = r7;
        goto L50
    L35:
        r4 = r7;
        goto L36
    L8:
        if (r5.getCount() <= 0) goto L22;
        r7 = new ArrayList(r5.getCount());     // Catch: Throwable -> L14 Exception -> L20
    L47:
    L16:
        e = e;
        goto L19
    L11:
        if (r5.moveToNext() == false) goto L18;
        r7.add(new com.mbridge.msdk.foundation.entity.i(r5.getString(r5.getColumnIndex("placement_id")), r5.getString(r5.getColumnIndex("unitId")), r6));     // Catch: Throwable -> L14 Exception -> L16
    L18:
        r4 = r7;
    L33:
        th = move-exception;
        throw th;
    L26:
        e = e;
        r7 = null;
    L24:
        th = th;
        goto L38
    }
}
