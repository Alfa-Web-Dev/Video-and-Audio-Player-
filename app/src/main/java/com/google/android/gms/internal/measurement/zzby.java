package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzby extends SQLiteOpenHelper {
    public zzby(Context r3, String r4, SQLiteDatabase.CursorFactory r5, int r6) {
        int r7 = zzca.zzb;
        zzbv.zza();
        if (true != r4.equals("")) goto L5;
        r4 = null;
    L5:
        super(r3, r4, null, 1);
    }
}
