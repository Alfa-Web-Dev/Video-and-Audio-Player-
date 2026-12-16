package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaw {
    @WorkerThread
    static void zza(zzgu r10, SQLiteDatabase r11, String r12, String r13, String r14, String[] r15) throws SQLiteException {
        if (r10 == null) goto L57;
        Cursor r3 = null;
        SQLiteDatabase r4 = r11;
        Cursor r16 = r4.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{r12}, null, null, null);     // Catch: Throwable -> L15 SQLiteException -> L17
        boolean r5 = r16.moveToFirst();     // Catch: Throwable -> L11 SQLiteException -> L13
        r16.close();
        if (r5 == true) goto L60;
    L25:
        r4.execSQL(r13);
    L60:
        HashSet r6 = new HashSet();     // Catch: SQLiteException -> L35
        StringBuilder r7 = new StringBuilder(r12.length() + 22);     // Catch: SQLiteException -> L35
        r7.append("SELECT * FROM ");     // Catch: SQLiteException -> L35
        r7.append(r12);     // Catch: SQLiteException -> L35
        r7.append(" LIMIT 0");     // Catch: SQLiteException -> L35
        Cursor r8 = r4.rawQuery(r7.toString(), null);     // Catch: SQLiteException -> L35
        Collections.addAll(r6, r8.getColumnNames());     // Catch: Throwable -> L48
        r8.close();     // Catch: SQLiteException -> L35
        String[] r17 = r14.split(",");     // Catch: SQLiteException -> L35
        int r9 = r17.length;     // Catch: SQLiteException -> L35
        int r18 = 0;
        int r19 = 0;
    L29:
        if (r19 >= r9) goto L37;
        String r20 = r17[r19];     // Catch: SQLiteException -> L35
        if (r6.remove(r20) == false) goto L33;
        r19 = r19 + 1;     // Catch: SQLiteException -> L35
        goto L29
    L33:
        StringBuilder r21 = new StringBuilder((r12.length() + 35) + String.valueOf(r20).length());     // Catch: SQLiteException -> L35
        r21.append("Table ");     // Catch: SQLiteException -> L35
        r21.append(r12);     // Catch: SQLiteException -> L35
        r21.append(" is missing required column: ");     // Catch: SQLiteException -> L35
        r21.append(r20);     // Catch: SQLiteException -> L35
        throw new SQLiteException(r21.toString());     // Catch: SQLiteException -> L35
    L37:
        if (r15 == null) goto L45;
    L39:
        if (r18 >= r15.length) goto L45;
        if (r6.remove(r15[r18]) == true) goto L43;
        r4.execSQL(r15[r18 + 1]);     // Catch: SQLiteException -> L35
    L43:
        r18 = r18 + 2;     // Catch: SQLiteException -> L35
    L45:
        if (r6.isEmpty() == true) goto L73;
        r10.zze().zzc("Table has extra columns. table, columns", r12, TextUtils.join(", ", r6));     // Catch: SQLiteException -> L35
        return;
    L73:
        return;
    L48:
        th = move-exception;
        r8.close();     // Catch: SQLiteException -> L35
        throw th;     // Catch: SQLiteException -> L35
    L35:
        e = move-exception;
        r10.zzb().zzb("Failed to verify columns on table that was just created", r12);
        throw e;
    L13:
        e = e;
    L22:
        r10.zze().zzc("Error querying for table", r12, e);     // Catch: Throwable -> L11
        if (r16 == null) goto L25;
        r16.close();
    L11:
        th = move-exception;
        Throwable r110 = th;
        r3 = r16;
    L53:
        if (r3 == null) goto L74;
        r3.close();
        throw r110;
    L74:
        throw r110;
    L17:
        e = e;
    L21:
        r16 = null;
    L15:
        th = move-exception;
        r110 = th;
    L19:
        e = e;
        r4 = r11;
        goto L21
    L57:
        throw new IllegalArgumentException("Monitor must not be null");
    }

    static void zzb(zzgu r3, SQLiteDatabase r4) {
        if (r3 == null) goto L17;
        com.google.android.gms.internal.measurement.zzbv.zza();
        String r5 = r4.getPath();
        int r6 = com.google.android.gms.internal.measurement.zzca.zzb;
        File r7 = new File(r5);
        if (r7.setReadable(false, false) == true) goto L7;
        r3.zze().zza("Failed to turn off database read permission");
    L7:
        if (r7.setWritable(false, false) == true) goto L10;
        r3.zze().zza("Failed to turn off database write permission");
    L10:
        if (r7.setReadable(true, true) == true) goto L13;
        r3.zze().zza("Failed to turn on database read permission for owner");
    L13:
        if (r7.setWritable(true, true) == true) goto L18;
        r3.zze().zza("Failed to turn on database write permission for owner");
        return;
    L18:
        return;
    L17:
        throw new IllegalArgumentException("Monitor must not be null");
    }
}
