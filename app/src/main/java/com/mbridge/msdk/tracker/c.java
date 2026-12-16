package com.mbridge.msdk.tracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f56956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f56957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f56958c;

    public c(b r3, String r4) {
        this.f56958c = new Object();
        this.f56956a = r3;
        this.f56957b = r4;
    }

    private static boolean c(SQLiteDatabase r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.isOpen() == true) goto L6;
        return true;
    L6:
        if (r3.isReadOnly() == true) goto L13;
        return false;
    L13:
        return true;
    }

    private static void d(SQLiteDatabase r3) {
        if (y.b(r3) == true) goto L15;
        r3.setTransactionSuccessful();     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        if (a.f56954a == false) goto L14;
        Log.e("TrackManager", "transactionSuccess: ", e);
        return;
    L14:
        return;
    }

    public long a(i r11) {
        Object r3 = this.f56958c;
        monitor-enter(r3);
        long r4 = -1;
        if (y.b(this.f56956a) == false) goto L40;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return -1;
    L40:
        SQLiteDatabase r5 = this.f56956a.getWritableDatabase();     // Catch: Throwable -> L8 Exception -> L13
    L19:
        if (c(r5) == false) goto L38;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return -1;
    L38:
        a(r5);     // Catch: Throwable -> L25 Exception -> L27
        ContentValues r6 = new ContentValues(16);     // Catch: Throwable -> L25 Exception -> L27
        e r7 = r11.d();     // Catch: Throwable -> L25 Exception -> L27
        r6.put("name", r7.g());     // Catch: Throwable -> L25 Exception -> L27
        r6.put("type", Integer.valueOf(r7.m()));     // Catch: Throwable -> L25 Exception -> L27
        r6.put("time_stamp", Long.valueOf(r7.l()));     // Catch: Throwable -> L25 Exception -> L27
        r6.put("properties", r7.i().toString());     // Catch: Throwable -> L25 Exception -> L27
        r6.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(r7.h()));     // Catch: Throwable -> L25 Exception -> L27
        r6.put("state", Integer.valueOf(r11.j()));     // Catch: Throwable -> L25 Exception -> L27
        r6.put("report_count", Integer.valueOf(r11.h()));     // Catch: Throwable -> L25 Exception -> L27
        r6.put("uuid", r7.n());     // Catch: Throwable -> L25 Exception -> L27
        r6.put("ignore_max_timeout", Integer.valueOf(!r7.p() ? 1 : 0));     // Catch: Throwable -> L25 Exception -> L27
        r6.put("ignore_max_retry_times", Integer.valueOf(!r7.o() ? 1 : 0));     // Catch: Throwable -> L25 Exception -> L27
        r6.put("invalid_time", Long.valueOf(r11.g()));     // Catch: Throwable -> L25 Exception -> L27
        r4 = r5.insert(this.f56957b, null, r6);     // Catch: Throwable -> L25 Exception -> L27
        d(r5);     // Catch: Throwable -> L25 Exception -> L27
        b(r5);     // Catch: Throwable -> L8
    L32:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return r4;
    L27:
        e = move-exception;
        if (a.f56954a == false) goto L31;
        Log.e("TrackManager", "insert: " + e.getMessage());     // Catch: Throwable -> L25
    L31:
        b(r5);     // Catch: Throwable -> L8
    L25:
        th = move-exception;
        b(r5);     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    L13:
        e = move-exception;
        if (a.f56954a == false) goto L17;
        Log.e("TrackManager", "insert getWritableDatabase: " + e.getMessage());     // Catch: Throwable -> L8
    L17:
        r5 = null;
    L8:
        th = move-exception;
        throw th;
    }

    public int b() {
        Object r3 = this.f56958c;
        monitor-enter(r3);
        int r4 = 0;
        if (y.b(this.f56956a) == false) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return 0;
    L10:
        Cursor r5 = null;
        SQLiteDatabase r6 = this.f56956a.getWritableDatabase();     // Catch: Throwable -> L8 Exception -> L13
    L44:
        if (c(r6) == false) goto L47;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return 0;
    L47:
        a(r6);     // Catch: Throwable -> L27 Exception -> L29
        r5 = r6.query(this.f56957b, null, "state = ? OR state = ?", new String[]{String.valueOf(3), String.valueOf(0)}, null, null, null, null);     // Catch: Throwable -> L27 Exception -> L29
        if (r5 != null) goto L25;
    L31:
        d(r6);     // Catch: Throwable -> L27 Exception -> L29
        b(r6);     // Catch: Throwable -> L8
        y.a(r5);     // Catch: Throwable -> L8
    L38:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return r4;
    L25:
        if (r5.moveToNext() == false) goto L31;
        r4 = Math.max(r5.getCount(), 0);     // Catch: Throwable -> L27 Exception -> L29
    L29:
        e = move-exception;
        if (a.f56954a == false) goto L37;
        Log.e("TrackManager", "getAvailableCount: " + e.getMessage());     // Catch: Throwable -> L27
    L37:
        b(r6);     // Catch: Throwable -> L8
        y.a(r5);     // Catch: Throwable -> L8
    L27:
        th = move-exception;
        b(r6);     // Catch: Throwable -> L8
        y.a(r5);     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    L13:
        e = move-exception;
        if (a.f56954a == false) goto L17;
        Log.e("TrackManager", "getAvailableCount getWritableDatabase: " + e.getMessage());     // Catch: Throwable -> L8
    L17:
        r6 = null;
    L8:
        th = move-exception;
        throw th;
    }

    public void c(List<i> r7) {
        Object r3 = this.f56958c;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (y.b(this.f56956a) == false) goto L7;
    L41:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L7:
        if (y.b(r7) == true) goto L41;
        SQLiteDatabase r4 = this.f56956a.getWritableDatabase();     // Catch: Throwable -> L11 Exception -> L13
    L19:
        if (c(r4) == false) goto L47;
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L47:
        a(r4);     // Catch: Throwable -> L26 Exception -> L28
        Iterator<i> r8 = r7.iterator();     // Catch: Throwable -> L26 Exception -> L28
    L24:
        if (r8.hasNext() == false) goto L30;
        i r5 = r8.next();     // Catch: Throwable -> L26 Exception -> L28
        ContentValues r6 = new ContentValues();     // Catch: Throwable -> L26 Exception -> L28
        r6.put("state", 2);     // Catch: Throwable -> L26 Exception -> L28
        r4.update(this.f56957b, r6, "uuid = ?", new String[]{r5.k()});     // Catch: Throwable -> L26 Exception -> L28
        goto L24
    L30:
        d(r4);     // Catch: Throwable -> L26 Exception -> L28
        b(r4);     // Catch: Throwable -> L11
    L37:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L28:
        e = move-exception;
        if (a.f56954a == false) goto L36;
        Log.e("TrackManager", "updateReportStateSuccess: " + e.getMessage());     // Catch: Throwable -> L26
    L36:
        b(r4);     // Catch: Throwable -> L11
    L26:
        th = move-exception;
        b(r4);     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L13:
        e = move-exception;
        if (a.f56954a == false) goto L17;
        Log.e("TrackManager", "updateReportStateSuccess getWritableDatabase: " + e.getMessage());     // Catch: Throwable -> L11
    L17:
        r4 = null;
        goto L19
    }

    public void c() {
        Object r3 = this.f56958c;
        monitor-enter(r3);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (y.b(this.f56956a) == false) goto L37;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L37:
        SQLiteDatabase r4 = this.f56956a.getWritableDatabase();     // Catch: Throwable -> L8 Exception -> L12
    L18:
        if (c(r4) == false) goto L40;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L40:
        a(r4);     // Catch: Throwable -> L24 Exception -> L26
        ContentValues r5 = new ContentValues();     // Catch: Throwable -> L24 Exception -> L26
        r5.put("state", 3);     // Catch: Throwable -> L24 Exception -> L26
        r5.put("report_error_message", "update from reporting");     // Catch: Throwable -> L24 Exception -> L26
        r4.update(this.f56957b, r5, "state = ?", new String[]{String.valueOf(1)});     // Catch: Throwable -> L24 Exception -> L26
        d(r4);     // Catch: Throwable -> L24 Exception -> L26
        b(r4);     // Catch: Throwable -> L8
    L31:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L26:
        e = move-exception;
        if (a.f56954a == false) goto L30;
        Log.e("TrackManager", "updateReportStateForReporting: " + e.getMessage());     // Catch: Throwable -> L24
    L30:
        b(r4);     // Catch: Throwable -> L8
    L24:
        th = move-exception;
        b(r4);     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    L12:
        e = move-exception;
        if (a.f56954a == false) goto L16;
        Log.e("TrackManager", "updateReportStateForReporting getWritableDatabase: " + e.getMessage());     // Catch: Throwable -> L8
    L16:
        r4 = null;
        goto L18
    }

    public void b(List<i> r7) {
        Object r3 = this.f56958c;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (y.b(this.f56956a) == false) goto L7;
    L41:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L7:
        if (y.b(r7) == true) goto L41;
        SQLiteDatabase r4 = this.f56956a.getWritableDatabase();     // Catch: Throwable -> L11 Exception -> L13
    L19:
        if (c(r4) == false) goto L47;
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L47:
        a(r4);     // Catch: Throwable -> L26 Exception -> L28
        Iterator<i> r8 = r7.iterator();     // Catch: Throwable -> L26 Exception -> L28
    L24:
        if (r8.hasNext() == false) goto L30;
        i r5 = r8.next();     // Catch: Throwable -> L26 Exception -> L28
        ContentValues r6 = new ContentValues();     // Catch: Throwable -> L26 Exception -> L28
        r6.put("state", 1);     // Catch: Throwable -> L26 Exception -> L28
        r4.update(this.f56957b, r6, "uuid = ?", new String[]{r5.k()});     // Catch: Throwable -> L26 Exception -> L28
        goto L24
    L30:
        d(r4);     // Catch: Throwable -> L26 Exception -> L28
        b(r4);     // Catch: Throwable -> L11
    L37:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L28:
        e = move-exception;
        if (a.f56954a == false) goto L36;
        Log.e("TrackManager", "updateReportStateReporting: " + e.getMessage());     // Catch: Throwable -> L26
    L36:
        b(r4);     // Catch: Throwable -> L11
    L26:
        th = move-exception;
        b(r4);     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L13:
        e = move-exception;
        if (a.f56954a == false) goto L17;
        Log.e("TrackManager", "updateReportStateReporting getWritableDatabase: " + e.getMessage());     // Catch: Throwable -> L11
    L17:
        r4 = null;
        goto L19
    }

    public List<i> a(int r14) {
        Object r3 = this.f56958c;
        monitor-enter(r3);
        Cursor r4 = null;
        List<i> r5 = null;
        r4 = null;
        if (y.b(this.f56956a) == false) goto L45;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return null;
    L45:
        SQLiteDatabase r6 = this.f56956a.getWritableDatabase();     // Catch: Throwable -> L8 Exception -> L12
    L18:
        if (c(r6) == false) goto L43;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return null;
    L43:
        a(r6);     // Catch: Throwable -> L29 Exception -> L31
        Cursor r15 = r6.query(this.f56957b, null, "state = ? OR state = ?", new String[]{String.valueOf(0), String.valueOf(3)}, null, null, "priority DESC", String.valueOf(r14));     // Catch: Throwable -> L29 Exception -> L31
        r5 = y.b(r15);     // Catch: Throwable -> L25 Exception -> L27
        d(r6);     // Catch: Throwable -> L25 Exception -> L27
        b(r6);     // Catch: Throwable -> L8
        y.a(r15);     // Catch: Throwable -> L8
    L37:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return r5;
    L27:
        e = e;
        List<i> r12 = r5;
        r4 = r15;
        List<i> r16 = r12;
    L34:
        if (a.f56954a == false) goto L36;
        Log.e("TrackManager", "getAvailable: " + e.getMessage());     // Catch: Throwable -> L29
    L36:
        b(r6);     // Catch: Throwable -> L8
        y.a(r4);     // Catch: Throwable -> L8
        r5 = r16;
    L25:
        th = th;
        r4 = r15;
    L39:
        b(r6);     // Catch: Throwable -> L8
        y.a(r4);     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    L31:
        e = e;
        r16 = null;
    L29:
        th = th;
        goto L39
    L12:
        e = move-exception;
        if (a.f56954a == false) goto L16;
        Log.e("TrackManager", "getAvailable getWritableDatabase: " + e.getMessage());     // Catch: Throwable -> L8
    L16:
        r6 = null;
    L8:
        th = move-exception;
        throw th;
    }

    private static void b(SQLiteDatabase r3) {
        if (y.b(r3) == false) goto L5;
        return;
    L5:
        if (r3.inTransaction() == false) goto L18;
        r3.endTransaction();     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        if (a.f56954a == false) goto L17;
        Log.e("TrackManager", "endTransaction: ", e);
        return;
    L17:
        return;
    }

    public void a(List<i> r7) {
        Object r3 = this.f56958c;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (y.b(this.f56956a) == false) goto L7;
    L44:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L7:
        if (y.b(r7) == true) goto L44;
        SQLiteDatabase r4 = this.f56956a.getWritableDatabase();     // Catch: Throwable -> L11 Exception -> L13
    L19:
        if (c(r4) == false) goto L50;
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L50:
        a(r4);     // Catch: Throwable -> L28 Exception -> L30
        Iterator<i> r8 = r7.iterator();     // Catch: Throwable -> L28 Exception -> L30
    L24:
        if (r8.hasNext() == false) goto L33;
        i r5 = r8.next();     // Catch: Throwable -> L28 Exception -> L30
        ContentValues r6 = new ContentValues();     // Catch: Throwable -> L28 Exception -> L30
        r6.put("state", Integer.valueOf(r5.j()));     // Catch: Throwable -> L28 Exception -> L30
        r6.put("report_count", Integer.valueOf(r5.h()));     // Catch: Throwable -> L28 Exception -> L30
        String r9 = r5.i();     // Catch: Throwable -> L28 Exception -> L30
        if (TextUtils.isEmpty(r9) == true) goto L32;
        r6.put("report_error_message", r9);     // Catch: Throwable -> L28 Exception -> L30
    L32:
        r4.update(this.f56957b, r6, "uuid = ?", new String[]{r5.k()});     // Catch: Throwable -> L28 Exception -> L30
        goto L24
    L33:
        d(r4);     // Catch: Throwable -> L28 Exception -> L30
        b(r4);     // Catch: Throwable -> L11
    L40:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L30:
        e = move-exception;
        if (a.f56954a == false) goto L39;
        Log.e("TrackManager", "updateReportStateFailed: " + e.getMessage());     // Catch: Throwable -> L28
    L39:
        b(r4);     // Catch: Throwable -> L11
    L28:
        th = move-exception;
        b(r4);     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L13:
        e = move-exception;
        if (a.f56954a == false) goto L17;
        Log.e("TrackManager", "updateReportStateFailed getWritableDatabase: " + e.getMessage());     // Catch: Throwable -> L11
    L17:
        r4 = null;
        goto L19
    }

    public int a() {
        Object r3 = this.f56958c;
        monitor-enter(r3);
        int r4 = -1;
        if (y.b(this.f56956a) == false) goto L37;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return -1;
    L37:
        SQLiteDatabase r5 = this.f56956a.getWritableDatabase();     // Catch: Throwable -> L8 Exception -> L12
    L18:
        if (c(r5) == false) goto L40;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return -1;
    L40:
        a(r5);     // Catch: Throwable -> L24 Exception -> L26
        r4 = r5.delete(this.f56957b, "state = ? OR state = ?", new String[]{String.valueOf(-1), String.valueOf(2)});     // Catch: Throwable -> L24 Exception -> L26
        d(r5);     // Catch: Throwable -> L24 Exception -> L26
        b(r5);     // Catch: Throwable -> L8
    L31:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return r4;
    L26:
        e = move-exception;
        if (a.f56954a == false) goto L30;
        Log.e("TrackManager", "deleteInvalidEvents: " + e.getMessage());     // Catch: Throwable -> L24
    L30:
        b(r5);     // Catch: Throwable -> L8
    L24:
        th = move-exception;
        b(r5);     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    L12:
        e = move-exception;
        if (a.f56954a == false) goto L16;
        Log.e("TrackManager", "deleteInvalidEvents getWritableDatabase: " + e.getMessage());     // Catch: Throwable -> L8
    L16:
        r5 = null;
    L8:
        th = move-exception;
        throw th;
    }

    private static void a(SQLiteDatabase r3) {
        if (y.b(r3) == true) goto L15;
        r3.beginTransaction();     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        if (a.f56954a == false) goto L14;
        Log.e("TrackManager", "beginTransaction: ", e);
        return;
    L14:
        return;
    }
}
