package com.mbridge.msdk.config.component.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f52013b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f52014a;

    private a(Context r3) {
        this.f52014a = new b(r3);
    }

    public static synchronized a a() {
        monitor-enter(a.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f52013b != null) goto L9;
        f52013b = new a(com.mbridge.msdk.foundation.controller.c.n().d());     // Catch: Throwable -> L7
    L9:
        a r3 = f52013b;     // Catch: Throwable -> L7
        monitor-exit(a.class);
        return r3;
    }

    public Map<String, Object> b(String r7) {
        HashMap r3 = new HashMap();
        if (TextUtils.isEmpty(r7) == false) goto L12;
        r3.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), 2);
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("reason"), "SQL is null");
        return r3;
    L12:
        a(true).execSQL(r7);     // Catch: Throwable -> L9
        r3.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), 1);     // Catch: Throwable -> L9
        return r3;
    L9:
        th = move-exception;
        q0.b("ComponentDatabase", th.getMessage());
        r3.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), 2);
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("reason"), th.getMessage());
        return r3;
    }

    public Map<String, Object> c(String r7) {
        HashMap r3 = new HashMap();
        if (TextUtils.isEmpty(r7) == false) goto L11;
        r3.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), 2);
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("reason"), "SQL is null");
        return r3;
    L11:
        return b(r7);
    L8:
        th = move-exception;
        q0.b("ComponentDatabase", th.getMessage());
        r3.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), 2);
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("reason"), th.getMessage());
        return r3;
    }

    public Map<String, Object> d(String r19) {
        int r3 = 2;
        HashMap r4 = new HashMap();
        if (TextUtils.isEmpty(r19) == false) goto L6;
        r4.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), 2);
        r4.put(com.mbridge.msdk.config.component.common.util.c.b("reason"), "SQL is null");
        return r4;
    L6:
        ArrayList r5 = new ArrayList();
        int r6 = 0;
        Object r9 = null;
        Cursor r8 = a(false).rawQuery(r19, null);     // Catch: Throwable -> L42
        if (r8 != null) goto L56;
    L38:
        r4.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), 1);     // Catch: Throwable -> L30
        r4.put(com.mbridge.msdk.config.component.common.util.c.b("data"), r5);     // Catch: Throwable -> L30
        if (r8 == null) goto L44;
        r8.close();     // Catch: Throwable -> L42
        return r4;
    L44:
        return r4;
    L30:
        th = move-exception;
        if (r8 == null) goto L62;
        r8.close();     // Catch: Throwable -> L48
    L63:
        throw th;     // Catch: Throwable -> L42
    L48:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L42
        throw th;     // Catch: Throwable -> L42
    L62:
        throw th;     // Catch: Throwable -> L42
    L56:
        if (r8.getCount() <= 0) goto L38;
        String[] r11 = r8.getColumnNames();     // Catch: Throwable -> L30
    L14:
        if (r8.moveToNext() == false) goto L38;
        HashMap r12 = new HashMap();     // Catch: Throwable -> L30
        int r13 = r11.length;     // Catch: Throwable -> L30
        int r14 = r6;
    L16:
        if (r14 >= r13) goto L37;
        String r15 = r11[r14];     // Catch: Throwable -> L30
        int r7 = r8.getColumnIndex(r15);     // Catch: Throwable -> L30
        if (r7 != (-1)) goto L20;
    L19:
        Object r10 = null;
    L36:
        r14 = r14 + 1;     // Catch: Throwable -> L30
        r9 = r10;
        r3 = 2;
        goto L16
    L20:
        int r16 = r8.getType(r7);     // Catch: Throwable -> L30
        if (r16 == 0) goto L35;
        if (r16 == 1) goto L34;
        if (r16 != r3) goto L25;
        r12.put(r15, String.valueOf(r8.getFloat(r7)));     // Catch: Throwable -> L30
        goto L19
    L25:
        if (r16 != 3) goto L27;
        r12.put(r15, r8.getString(r7));     // Catch: Throwable -> L30
        goto L19
    L27:
        if (r16 != 4) goto L19;
        r12.put(r15, new String(r8.getBlob(r7)));     // Catch: Throwable -> L30
        goto L19
    L34:
        r12.put(r15, String.valueOf(r8.getLong(r7)));     // Catch: Throwable -> L30
        goto L19
    L35:
        r10 = null;
        r12.put(r15, null);     // Catch: Throwable -> L30
        goto L36
    L37:
        r5.add(r12);     // Catch: Throwable -> L30
        r9 = r9;
        r3 = 2;
        r6 = 0;
    L42:
        th = move-exception;
        q0.b("ComponentDatabase", th.getMessage());
        r4.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), 2);
        r4.put(com.mbridge.msdk.config.component.common.util.c.b("reason"), th.getMessage());
        return r4;
    }

    public SQLiteDatabase a(boolean r3) {
        if (r3 == false) goto L8;
        return this.f52014a.getWritableDatabase();
    L8:
        return this.f52014a.getReadableDatabase();
    L5:
        th = move-exception;
        q0.b("ComponentDatabase", th.getMessage());
        return null;
    }

    public Map<String, Object> a(String r7) {
        HashMap r3 = new HashMap();
        if (TextUtils.isEmpty(r7) == false) goto L15;
        r3.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), 2);
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("reason"), "SQL is null");
        return r3;
    L15:
        b(r7);     // Catch: Throwable -> L9
        if (r7.contains(c.TABLE_FILE_DB) == false) goto L11;
        new com.mbridge.msdk.config.component.database.file.a().a(r7);     // Catch: Throwable -> L9
    L11:
        r3.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), 1);     // Catch: Throwable -> L9
        return r3;
    L9:
        th = move-exception;
        q0.b("ComponentDatabase", th.getMessage());
        r3.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), 2);
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("reason"), th.getMessage());
        return r3;
    }
}
