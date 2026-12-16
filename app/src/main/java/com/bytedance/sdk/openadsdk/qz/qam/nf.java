package com.bytedance.sdk.openadsdk.qz.qam;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.bytedance.sdk.openadsdk.gow.lej;

/* JADX INFO: loaded from: classes3.dex */
public class nf extends com.bytedance.sdk.component.sh.qam {
    private static volatile nf qam;

    static {
    }

    private nf(Context r3) {
        super(r3);
    }

    public static nf qgq() {
        if (qam != null) goto L16;
        monitor-enter(nf.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new nf(com.bytedance.sdk.openadsdk.qz.qam.qam());     // Catch: Throwable -> L9
    L11:
        monitor-exit(nf.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    @Override // com.bytedance.sdk.component.sh.qam
    protected String nf() {
        return "pag_monitor";
    }

    public SQLiteDatabase nih() {
        SQLiteOpenHelper r3 = no();     // Catch: Throwable -> L7
        if (r3 == null) goto L13;
        SQLiteDatabase r4 = r3.getReadableDatabase();     // Catch: Throwable -> L7
        if (r4.isOpen() == false) goto L14;
        return r4;
    L14:
        return null;
    L13:
        return null;
    L7:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXvx0g==", "XOs5uAyyYNOPWOVYjRWhKlfrCZQXvWvGk08=", 109);
        Log.i("MonitorSQLiteOpenHelper", th.getMessage());
        return null;
    }

    @Override // com.bytedance.sdk.component.sh.qam
    protected void qam(SQLiteDatabase r3, int r4, int r5) {
    }

    @Override // com.bytedance.sdk.component.sh.qam
    protected int sh() {
        return 2;
    }

    public SQLiteDatabase xi() {
        SQLiteOpenHelper r3 = no();     // Catch: Throwable -> L7
        if (r3 == null) goto L13;
        SQLiteDatabase r4 = r3.getWritableDatabase();     // Catch: Throwable -> L7
        if (r4.isOpen() == false) goto L14;
        return r4;
    L14:
        return null;
    L13:
        return null;
    L7:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXvx0g==", "XOs5uAyyYNOPWOBPhQWhKlfrCZQXvWvGk08=", 93);
        Log.i("MonitorSQLiteOpenHelper", th.getMessage());
        return null;
    }

    @Override // com.bytedance.sdk.component.sh.qam
    protected void nf(SQLiteDatabase r3) {
        r3.execSQL(new StringBuilder("CREATE TABLE IF NOT EXISTS monitor_table (_id INTEGER PRIMARY KEY AUTOINCREMENT,sdk_version TEXT ,scene TEXT ,start_count INTEGER default 0 , success_count INTEGER default 0  , fail_count INTEGER default 0  , rit TEXT  , tag TEXT  , label TEXT  , timestamp INTEGER default 0 ,mediation TEXT  , is_init INTEGER , extra TEXT )").toString());
    }

    @Override // com.bytedance.sdk.component.sh.qam
    protected String qam() {
        return "MonitorSQLiteOpenHelper";
    }
}
