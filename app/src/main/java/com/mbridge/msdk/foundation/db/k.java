package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class k extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f53532a = "ReplaceTempDao";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static k f53533b;

    static {
    }

    private k(f r3) {
        super(r3);
    }

    public static k a(f r3) {
        if (f53533b != null) goto L16;
        monitor-enter(e.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53533b != null) goto L11;
        f53533b = new k(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(e.class);     // Catch: Throwable -> L9
    L16:
        return f53533b;
    }

    public JSONObject b(String r4) {
        JSONObject r3 = null;
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return null;
    L5:
        SQLiteDatabase r5 = getReadableDatabase();
        Cursor r6 = r5.rawQuery("SELECT * FROM c_replace_temp WHERE d_key = ? ", new String[]{r4});
        if (r6 != null) goto L38;
    L16:
        if (r6 != null) goto L34;
    L26:
        if (r6 != null) goto L32;
    L28:
        return r3;
    L32:
        r6.close();     // Catch: Exception -> L30
        goto L28
    L34:
        r6.close();     // Catch: Throwable -> L14 Exception -> L29
        goto L26
    L38:
    L14:
        th = move-exception;
        q0.b(f53532a, th.getMessage());     // Catch: Throwable -> L22
        if (r6 == null) goto L28;
    L22:
        th = move-exception;
        if (r6 != null) goto L36;
    L25:
        throw th;
    L36:
        r6.close();     // Catch: Exception -> L31
        goto L25
    L8:
        if (r6.getCount() <= 0) goto L16;
        r3 = new JSONObject();     // Catch: Throwable -> L14
    L11:
        if (r6.moveToNext() == false) goto L26;
        r3 = new JSONObject(r6.getString(r6.getColumnIndex("d_value")));     // Catch: Throwable -> L14
        goto L11
    }

    public JSONObject d() {
        a(7);
        JSONObject r3 = null;
        Cursor r4 = getReadableDatabase().rawQuery("SELECT * FROM c_replace_temp", null);
        if (r4 != null) goto L36;
    L16:
        if (r4 == null) goto L27;
        r4.close();     // Catch: Throwable -> L14
    L27:
        if (r4 == null) goto L31;
        JSONObject r5 = r3;
    L38:
        r4.close();     // Catch: Exception -> L32
    L30:
        return r5;
    L31:
        return r3;
    L14:
        th = move-exception;
        JSONObject r6 = r3;
        th = th;
        r5 = r6;
    L40:
        q0.b(f53532a, th.getMessage());     // Catch: Throwable -> L23
        if (r4 == null) goto L30;
    L23:
        th = move-exception;
        if (r4 != null) goto L34;
    L26:
        throw th;
    L34:
        r4.close();     // Catch: Exception -> L33
        goto L26
    L36:
        if (r4.getCount() <= 0) goto L16;
        r5 = new JSONObject();     // Catch: Throwable -> L14
    L42:
    L11:
        th = th;
        goto L40
    L8:
        if (r4.moveToNext() == false) goto L13;
        r5.put(r4.getString(r4.getColumnIndex("d_key")), new JSONObject(r4.getString(r4.getColumnIndex("d_value"))));     // Catch: Throwable -> L11
        goto L42
    L13:
        r3 = r5;
        goto L27
    }

    public void a(String r4, JSONObject r5) {
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (getWritableDatabase() != null) goto L5;
        return;
    L5:
        ContentValues r3 = new ContentValues();     // Catch: Exception -> L10
        r3.put("d_key", r4);     // Catch: Exception -> L10
        r3.put("d_value", r5.toString());     // Catch: Exception -> L10
        r3.put("time", Long.valueOf(System.currentTimeMillis()));     // Catch: Exception -> L10
        if (a(r4) == true) goto L12;
        getWritableDatabase().insert("c_replace_temp", null, r3);     // Catch: Exception -> L10
        return;
    L12:
        SQLiteDatabase r6 = getWritableDatabase();     // Catch: Exception -> L10
        r6.update("c_replace_temp", r3, "d_key = ? ", new String[]{r4});     // Catch: Exception -> L10
    }

    public boolean a(String r3) {
        SQLiteDatabase r4 = getReadableDatabase();
        Cursor r5 = r4.rawQuery("SELECT d_value FROM c_replace_temp WHERE d_key= ? ", new String[]{r3});
        if (r5 != null) goto L5;
    L9:
        if (r5 == null) goto L20;
        r5.close();     // Catch: Exception -> L14
        return false;
    L21:
        return false;
    L20:
        return false;
    L5:
        if (r5.getCount() <= 0) goto L9;
        r5.close();     // Catch: Exception -> L13
        return true;
    L19:
        return true;
    }

    public void a(int r5) {
        long r3 = System.currentTimeMillis();
        long r4 = r3 - ((long) (r5 * 86400000));
    L8:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (getWritableDatabase() != null) goto L6;
        return;
    L6:
        getWritableDatabase().delete("c_replace_temp", "time<?", new String[]{String.valueOf(r4)});     // Catch: Exception -> L8
    }
}
