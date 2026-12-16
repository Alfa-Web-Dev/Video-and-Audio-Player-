package com.mbridge.msdk.foundation.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f53525a;

    private class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f53526a;

        public a(f r3, Context r4, String r5, int r6) {
            this.f53526a = r3;
            super(r4, r5, null, r6);
            if (MBridgeConstans.DEBUG == false) goto L6;
            q0.a("DatabaseOpenHelper", "数据库： name :" + r5 + "  " + r6);
            return;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase r3) {
            if (MBridgeConstans.DEBUG == false) goto L5;
            q0.a("DatabaseOpenHelper", "数据库创建了");
        L5:
            this.f53526a.a(r3);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
            this.f53526a.a(r3, r4, r5);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
            if (MBridgeConstans.DEBUG == false) goto L5;
            q0.a("DatabaseOpenHelper", "数据库升级了");
        L5:
            this.f53526a.b(r3, r4, r5);
        }
    }

    public f(Context r4) {
        this.f53525a = new a(this, r4, a(), b());
    }

    protected abstract String a();

    protected abstract void a(SQLiteDatabase r3);

    protected abstract void a(SQLiteDatabase r3, int r4, int r5);

    protected abstract int b();

    protected abstract void b(SQLiteDatabase r3, int r4, int r5);

    public SQLiteDatabase c() {
        return this.f53525a.getReadableDatabase();
    }

    public synchronized SQLiteDatabase d() {
        monitor-enter(this);
        SQLiteDatabase r3 = this.f53525a.getWritableDatabase();     // Catch: Throwable -> L5 Exception -> L8
    L9:
        monitor-exit(this);
        return r3;
    L8:
        r3 = null;
    L5:
        th = move-exception;
        throw th;
    }
}
