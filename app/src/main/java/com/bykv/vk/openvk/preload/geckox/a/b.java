package com.bykv.vk.openvk.preload.geckox.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class b extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f25677a;

    private b(Context r3, String r4, SQLiteDatabase.CursorFactory r5) {
        super(r3, r4, r5, 1);
    }

    public static b a(Context r4) {
        if (f25677a != null) goto L16;
        monitor-enter(b.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f25677a != null) goto L11;
        f25677a = new b(r4.getApplicationContext(), "geckox_clean_statistic" + com.bykv.vk.openvk.preload.geckox.utils.a.a() + ".db", null);     // Catch: Throwable -> L9
    L11:
        monitor-exit(b.class);     // Catch: Throwable -> L9
    L16:
        return f25677a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r3) {
        r3.execSQL("create table if not exists geckox_clean_statistic (id integer primary key autoincrement,access_key text,channel text,clean_type integer,status integer,pkg_id integer,err_code integer,clean_strategy integer,clean_duration integer,err_msg text)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
    }

    final void a(String r3, String r4, int r5, int r6, long r7, int r9, String r10, long r11) {
        ContentValues r8 = new ContentValues();
        r8.put("access_key", r3);
        r8.put("channel", r4);
        r8.put("clean_type", Integer.valueOf(r5));
        r8.put("status", Integer.valueOf(r6));
        r8.put("pkg_id", Long.valueOf(r7));
        r8.put("err_code", Integer.valueOf(r9));
        r8.put("err_msg", r10);
        r8.put("clean_duration", Long.valueOf(r11));
        r8.put("clean_strategy", 1);
        getWritableDatabase().insert("geckox_clean_statistic", null, r8);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        GeckoLogger.w("clean-channel", "insert failed", e);
    }

    final List<StatisticModel.PackageStatisticModel> a() {
        ArrayList r3 = new ArrayList();
        Cursor r4 = null;
        Cursor r5 = getWritableDatabase().query("geckox_clean_statistic", null, null, null, null, null, null);     // Catch: Exception -> L17
        if (r5 != null) goto L23;
        return r3;
    L23:
    L13:
        e = e;
        r4 = r5;
    L18:
        GeckoLogger.w("clean-channel", "get all statistic failed!", e);
        r5 = r4;
    L19:
        CloseableUtils.close(r5);
        return r3;
    L7:
        if (r5.moveToNext() == false) goto L15;
        String r6 = r5.getString(r5.getColumnIndex("access_key"));     // Catch: Exception -> L13
        String r7 = r5.getString(r5.getColumnIndex("channel"));     // Catch: Exception -> L13
        int r8 = r5.getInt(r5.getColumnIndex("clean_type"));     // Catch: Exception -> L13
        int r9 = r5.getInt(r5.getColumnIndex("status"));     // Catch: Exception -> L13
        long r10 = r5.getInt(r5.getColumnIndex("pkg_id"));     // Catch: Exception -> L13
        int r11 = r5.getInt(r5.getColumnIndex("err_code"));     // Catch: Exception -> L13
        String r12 = r5.getString(r5.getColumnIndex("err_msg"));     // Catch: Exception -> L13
        int r13 = r5.getInt(r5.getColumnIndex("clean_strategy"));     // Catch: Exception -> L13
        long r14 = r5.getLong(r5.getColumnIndex("clean_duration"));     // Catch: Exception -> L13
        StatisticModel.PackageStatisticModel r15 = new StatisticModel.PackageStatisticModel();     // Catch: Exception -> L13
        r15.accessKey = r6;     // Catch: Exception -> L13
        r15.channel = r7;     // Catch: Exception -> L13
        r15.statsType = Integer.valueOf(r9);     // Catch: Exception -> L13
        r15.id = Long.valueOf(r10);     // Catch: Exception -> L13
        if (r11 != 0) goto L11;
        String r16 = null;
    L12:
        r15.errCode = r16;     // Catch: Exception -> L13
        r15.errMsg = r12;     // Catch: Exception -> L13
        r15.cleanType = Integer.valueOf(r8);     // Catch: Exception -> L13
        r15.cleanDuration = Long.valueOf(r14);     // Catch: Exception -> L13
        r15.cleanStrategy = Integer.valueOf(r13);     // Catch: Exception -> L13
        r3.add(r15);     // Catch: Exception -> L13
        goto L23
    L11:
        r16 = String.valueOf(r11);     // Catch: Exception -> L13
        goto L12
    L15:
        getWritableDatabase().delete("geckox_clean_statistic", null, null);     // Catch: Exception -> L13
    L17:
        e = e;
        goto L18
    }
}
