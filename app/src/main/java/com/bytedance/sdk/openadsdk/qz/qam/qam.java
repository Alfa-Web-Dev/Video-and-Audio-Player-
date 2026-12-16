package com.bytedance.sdk.openadsdk.qz.qam;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.component.utils.jgs;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.gow.lej;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class qam extends SQLiteOpenHelper {
    private static volatile qam nf;
    final Context qam;

    static {
    }

    private qam(Context r3, String r4) {
        super(r3, r4, null, 2);
        this.qam = r3;
    }

    private static qam lej() {
        if (nf != null) goto L19;
        monitor-enter(qam.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (nf == null) goto L9;
    L14:
        monitor-exit(qam.class);     // Catch: Throwable -> L11
        goto L19
    L9:
        if (jgs.qam(com.bytedance.sdk.openadsdk.qz.qam.qam()) == false) goto L13;
        nf = new qam(com.bytedance.sdk.openadsdk.qz.qam.qam(), "pag_monitor.db");     // Catch: Throwable -> L11
        goto L14
    L13:
        nf = new qam(com.bytedance.sdk.openadsdk.qz.qam.qam(), "pag_monitor_" + jgs.lej(com.bytedance.sdk.openadsdk.qz.qam.qam()) + ".db");     // Catch: Throwable -> L11
    L19:
        return nf;
    }

    public static SQLiteDatabase nf() {
        qam r3 = lej();     // Catch: Throwable -> L7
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
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXs=", "XOs5uAyyYNOPWOVYjRWhKlfrCZQXvWvGk08=", 91);
        Log.i("MonitorSQLiteOpenHelper", th.getMessage());
        return null;
    }

    public static SQLiteDatabase qam() {
        qam r3 = lej();     // Catch: Throwable -> L7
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
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXs=", "XOs5uAyyYNOPWOBPhQWhKlfrCZQXvWvGk08=", 75);
        Log.i("MonitorSQLiteOpenHelper", th.getMessage());
        return null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r5) {
        r5.execSQL(new StringBuilder("CREATE TABLE IF NOT EXISTS monitor_table (_id INTEGER PRIMARY KEY AUTOINCREMENT,sdk_version TEXT ,scene TEXT ,start_count INTEGER default 0 , success_count INTEGER default 0  , fail_count INTEGER default 0  , rit TEXT  , tag TEXT  , label TEXT  , timestamp INTEGER default 0 ,mediation TEXT  , is_init INTEGER , extra TEXT )").toString());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXs=", "VOAOhwa9fcI=", Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        Log.e("MonitorSQLiteOpenHelper", th.getMessage());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
        if (r4 <= r5) goto L7;
        qam(r3);     // Catch: Throwable -> L5
        onCreate(r3);     // Catch: Throwable -> L5
        return;
    L7:
        onCreate(r3);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXs=", "VOAJmhSybtWBTtI=", 147);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
    }

    private ArrayList<String> nf(SQLiteDatabase r6) {
        ArrayList<String> r3 = new ArrayList();
        Cursor r7 = r6.rawQuery("select name from sqlite_master where type='table' order by name", null);     // Catch: Exception -> L12
        if (r7 != null) goto L6;
    L15:
        return r3;
    L6:
        if (r7.moveToNext() == false) goto L14;
        String r4 = r7.getString(0);     // Catch: Exception -> L12
        if (r4.equals("android_metadata") == true) goto L6;
        if (r4.equals("sqlite_sequence") == true) goto L6;
        r3.add(r4);     // Catch: Exception -> L12
        goto L6
    L14:
        r7.close();     // Catch: Exception -> L12
    L12:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXs=", "V+c+gSeeXcaCRtJO", WebmConstants.MkvEbmlElement.CUE_TIME);
        vpf.lej("MonitorSQLiteOpenHelper", e.getMessage());
        return r3;
    }

    private void qam(SQLiteDatabase r4) {
        ArrayList<String> r3 = nf(r4);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.size() <= 0) goto L12;
        Iterator<String> r5 = r3.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        r4.execSQL(String.format("DROP TABLE IF EXISTS %s ;", new Object[]{r5.next()}));
        goto L8
    L13:
        return;
    }
}
