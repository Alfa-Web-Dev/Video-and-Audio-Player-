package com.bytedance.qam.qam;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class lej extends SQLiteOpenHelper implements xi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap f25980b;

    public lej(Context r4, nf r5, com.bytedance.qam.lej.jdl r6) {
        super(r4, b("events_" + r6.sh()), null, 2);
        this.f25979a = r4;
        this.f25980b = r5.e();
        setWriteAheadLoggingEnabled(r6.no());
    }

    private void a(SQLiteDatabase r4) {
        Iterator r3 = this.f25980b.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        r4.execSQL("DROP TABLE IF EXISTS ".concat(String.valueOf(((qgq) r3.next()).C())));     // Catch: Exception -> L9
        goto L4
    }

    private static String b(String r3) {
        return r3 + "_" + com.bytedance.qam.qam.nf.nf.c();
    }

    private void c(SQLiteDatabase r3) {
        g(r3, this.f25980b);
    }

    static String d(String r3) {
        return b("events_".concat(String.valueOf(r3)));
    }

    static void e(SQLiteDatabase r3) {
        if (r3.isWriteAheadLoggingEnabled() == false) goto L9;
        r3.execSQL("PRAGMA synchronous = NORMAL;");     // Catch: Exception -> L6
        return;
    L9:
        return;
    }

    static void g(SQLiteDatabase r6, ConcurrentHashMap r7) {
        Iterator r8 = r7.values().iterator();
    L4:
        if (r8.hasNext() == false) goto L8;
        qgq r3 = (qgq) r8.next();
        r6.execSQL(r3.o());     // Catch: Exception -> L9
        String r4 = r3.C();     // Catch: Exception -> L9
        String r5 = "CREATE INDEX IF NOT EXISTS idx_" + r4 + "_data_id ON " + r4 + " (data_id);";     // Catch: Exception -> L9
        String r9 = "CREATE INDEX IF NOT EXISTS idx_" + r4 + "_create_time ON " + r4 + " (create_time);";     // Catch: Exception -> L9
        r6.execSQL(r5);     // Catch: Exception -> L9
        r6.execSQL(r9);     // Catch: Exception -> L9
        r6.execSQL("CREATE INDEX IF NOT EXISTS idx_" + r4 + "_priority ON " + r4 + " (priority);");     // Catch: Exception -> L9
        goto L4
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase r3) {
        super.onConfigure(r3);
        e(r3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r3) {
        c(r3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
        if (r4 <= r5) goto L5;
        a(r3);
        c(r3);
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
        if (r4 <= r5) goto L5;
        a(r3);
    L13:
        c(r3);
        return;
    L5:
        if (r4 != 1) goto L13;
        Iterator r6 = this.f25980b.values().iterator();     // Catch: Exception -> L12
    L9:
        if (r6.hasNext() == false) goto L13;
        r3.execSQL("ALTER TABLE " + ((qgq) r6.next()).C() + " ADD COLUMN cypher_type INTEGER DEFAULT 0;");     // Catch: Exception -> L12
    L12:
        a(r3);
        goto L13
    }
}
