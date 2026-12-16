package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.same.report.BatchReportMessage;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class BatchReportDao extends a<BatchReportMessage> implements Serializable, NoProGuard {
    private static volatile BatchReportDao instance;
    private final Object lock;

    protected BatchReportDao(f r3) {
        super(r3);
        this.lock = new Object();
    }

    public static BatchReportDao getInstance(f r3) {
        if (instance != null) goto L16;
        monitor-enter(BatchReportDao.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L11;
        instance = new BatchReportDao(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(BatchReportDao.class);     // Catch: Throwable -> L9
    L16:
        return instance;
    }

    public void addReportMessage(String r7, int r8) {
        SQLiteDatabase r3 = getWritableDatabase();
        if (com.mbridge.msdk.util.d.a(r3) == true) goto L18;
        return;
    L18:
        Object r4 = this.lock;     // Catch: Exception -> L13
        monitor-enter(r4);     // Catch: Exception -> L13
        ContentValues r5 = new ContentValues();     // Catch: Throwable -> L10
        r5.put("report_message", r7);     // Catch: Throwable -> L10
        r5.put("time", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L10
        r5.put("uuid", UUID.randomUUID().toString().replace("-", ""));     // Catch: Throwable -> L10
        r5.put("report_state", 0);     // Catch: Throwable -> L10
        r5.put("type", Integer.valueOf(r8));     // Catch: Throwable -> L10
        r3.insert("batch_report", null, r5);     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;     // Catch: Exception -> L13
    L13:
        e = move-exception;
        e.printStackTrace();
    }

    public void deleteBatchReportMessagesByTimestamp(long r4) {
        SQLiteDatabase r3 = getWritableDatabase();
        if (com.mbridge.msdk.util.d.a(r3) == true) goto L17;
        return;
    L17:
        Object r5 = this.lock;     // Catch: Exception -> L14
        monitor-enter(r5);     // Catch: Exception -> L14
        r3.execSQL("delete from batch_report where time <= ?", new Object[]{Long.valueOf(r4)});     // Catch: Throwable -> L11
        monitor-exit(r5);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;     // Catch: Exception -> L14
    L14:
        e = move-exception;
        e.printStackTrace();
    }

    public ArrayList<BatchReportMessage> getBatchReportMessages(long r10, int r12) {
        SQLiteDatabase r3 = getWritableDatabase();
        Cursor r4 = null;
        if (com.mbridge.msdk.util.d.a(r3) == true) goto L5;
        return null;
    L5:
        ArrayList<BatchReportMessage> r5 = new ArrayList();
        Object r6 = this.lock;
        monitor-enter(r6);
        Cursor r13 = r3.rawQuery("SELECT * FROM batch_report WHERE time <= ? AND report_state = 0 AND type = ? ORDER BY time ASC ", new String[]{String.valueOf(r10), String.valueOf(r12)});     // Catch: Exception -> L15 Throwable -> L22
        if (r13 != null) goto L45;
    L17:
        if (r13 == null) goto L43;
        r13.close();     // Catch: Throwable -> L20 Exception -> L37
    L43:
        ContentValues r14 = new ContentValues();     // Catch: Throwable -> L20 Exception -> L27
        r14.put("report_state", 1);     // Catch: Throwable -> L20 Exception -> L27
        r3.update("batch_report", r14, "time <= ?", new String[]{String.valueOf(r10)});     // Catch: Throwable -> L20 Exception -> L27
    L29:
        monitor-exit(r6);     // Catch: Throwable -> L20
        return r5;
    L27:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L20
    L45:
    L13:
        th = th;
        r4 = r13;
    L31:
        if (r4 != null) goto L46;
    L33:
        throw th;     // Catch: Throwable -> L20
    L46:
        r4.close();     // Catch: Throwable -> L20 Exception -> L36
        goto L33
    L10:
        if (r13.moveToNext() == false) goto L17;
        r5.add(new BatchReportMessage(r13.getString(r13.getColumnIndex("uuid")), r13.getString(r13.getColumnIndex("report_message")), r13.getLong(r13.getColumnIndex("time"))));     // Catch: Throwable -> L13 Exception -> L15
    L20:
        th = move-exception;
        throw th;
    L15:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L22
    L22:
        th = th;
        goto L31
    }

    public void updateMessagesReportState(ArrayList<BatchReportMessage> r7) {
        SQLiteDatabase r3 = getWritableDatabase();
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.size() != 0) goto L7;
        return;
    L7:
        if (com.mbridge.msdk.util.d.a(r3) == false) goto L35;
        Iterator<BatchReportMessage> r8 = r7.iterator();
    L11:
        if (r8.hasNext() == false) goto L36;
        BatchReportMessage r4 = r8.next();
        Object r5 = this.lock;     // Catch: Exception -> L21
        monitor-enter(r5);     // Catch: Exception -> L21
        ContentValues r6 = new ContentValues();     // Catch: Throwable -> L18
        r6.put("report_state", 0);     // Catch: Throwable -> L18
        r3.update("batch_report", r6, "uuid = ?", new String[]{r4.getUuid()});     // Catch: Throwable -> L18
        monitor-exit(r5);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;     // Catch: Exception -> L21
    L21:
        e = move-exception;
        e.printStackTrace();
        goto L11
    L36:
        return;
    }

    public static BatchReportDao getInstance(Context r3) {
        if (instance != null) goto L16;
        monitor-enter(BatchReportDao.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L11;
        instance = new BatchReportDao(g.a(r3));     // Catch: Throwable -> L9
    L11:
        monitor-exit(BatchReportDao.class);     // Catch: Throwable -> L9
    L16:
        return instance;
    }
}
