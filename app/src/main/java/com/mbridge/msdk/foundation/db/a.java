package com.mbridge.msdk.foundation.db;

import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class a<T> {
    protected f mHelper;

    public a(f r3) {
        this.mHelper = r3;
    }

    protected synchronized SQLiteDatabase getReadableDatabase() {
        monitor-enter(this);
        SQLiteDatabase r3 = this.mHelper.c();     // Catch: Throwable -> L6 Exception -> L8
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    L9:
        if (MBridgeConstans.DEBUG == false) goto L19;
        q0.a("BaseDao", "getReadableDatabase error");     // Catch: Throwable -> L6
        return null;
    L19:
        return null;
    }

    protected synchronized SQLiteDatabase getWritableDatabase() {
        monitor-enter(this);
        SQLiteDatabase r3 = this.mHelper.d();     // Catch: Throwable -> L6 Exception -> L8
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    L9:
        if (MBridgeConstans.DEBUG == false) goto L19;
        q0.a("BaseDao", "getWritableDatabase error");     // Catch: Throwable -> L6
        return null;
    L19:
        return null;
    }
}
