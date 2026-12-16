package com.bytedance.sdk.component.no.qam.qam.qam;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.no.qam.no;
import com.bytedance.sdk.component.no.qam.qam.qam.qam.wc;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class sh extends SQLiteOpenHelper {
    final Context qam;

    public sh(Context r4) {
        super(r4, "ttadlog.db", null, 1);
        this.qam = r4;
    }

    private ArrayList<String> lej(SQLiteDatabase r4) {
        ArrayList<String> r3 = new ArrayList();
        Cursor r5 = r4.rawQuery("select name from sqlite_master where type='table' order by name", null);     // Catch: Exception -> L14
        if (r5 == null) goto L13;
    L6:
        if (r5.moveToNext() == false) goto L12;
        String r6 = r5.getString(0);     // Catch: Exception -> L14
        if (r6.equals("android_metadata") == true) goto L6;
        if (r6.equals("sqlite_sequence") == true) goto L6;
        r3.add(r6);     // Catch: Exception -> L14
        goto L6
    L12:
        r5.close();     // Catch: Exception -> L14
    L13:
        return r3;
    }

    private void nf(SQLiteDatabase r4) {
        ArrayList<String> r3 = lej(r4);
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

    private void qam(SQLiteDatabase r3) {
        r3.execSQL(com.bytedance.sdk.component.no.qam.qam.qam.qam.qam.nf(no.wc().lej().nf()));
        r3.execSQL(com.bytedance.sdk.component.no.qam.qam.qam.qam.sh.lej(no.wc().lej().qam()));
        r3.execSQL(com.bytedance.sdk.component.no.qam.qam.qam.qam.no.lej(no.wc().lej().sh()));
        r3.execSQL(wc.qam(no.wc().lej().jdl()));
        r3.execSQL(com.bytedance.sdk.component.no.qam.wc.wc.nf());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r3) {
        qam(r3);     // Catch: Throwable -> L4
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
        if (r4 <= r5) goto L5;
        nf(r3);     // Catch: Throwable -> L7
        qam(r3);     // Catch: Throwable -> L7
        return;
    L5:
        qam(r3);     // Catch: Throwable -> L7
        return;
    }
}
