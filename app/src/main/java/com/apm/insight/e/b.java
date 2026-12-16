package com.apm.insight.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends SQLiteOpenHelper {
    public b(@Nullable Context r4) {
        super(r4, "npth_log.db", null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase r3) {
        new com.apm.insight.e.a.b().a(r3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
    }
}
