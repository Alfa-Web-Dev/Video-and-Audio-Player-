package com.mbridge.msdk.tracker;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
class b extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56955a;

    public b(Context r3, String r4, String r5) {
        super(r3, r4, null, 2);
        this.f56955a = r5;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r3) {
        if (y.b(r3) == true) goto L15;
        r3.execSQL(String.format(i.f56974i, new Object[]{this.f56955a}));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        if (a.f56954a == false) goto L14;
        Log.e("TrackManager", "create table error", e);
        return;
    L14:
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
        if (y.b(r3) == true) goto L15;
        r3.execSQL(String.format(i.f56975j, new Object[]{this.f56955a}));     // Catch: Exception -> L7
        r3.execSQL(String.format(i.f56974i, new Object[]{this.f56955a}));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        if (a.f56954a == false) goto L14;
        Log.e("TrackManager", "downgrade table error", e);
        return;
    L14:
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
        if (y.b(r3) == true) goto L15;
        r3.execSQL(String.format(i.f56975j, new Object[]{this.f56955a}));     // Catch: Exception -> L7
        r3.execSQL(String.format(i.f56974i, new Object[]{this.f56955a}));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        if (a.f56954a == false) goto L14;
        Log.e("TrackManager", "upgrade table error", e);
        return;
    L14:
        return;
    }
}
