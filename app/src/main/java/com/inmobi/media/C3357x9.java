package com.inmobi.media;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.x9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3357x9 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3029k5 f49616a;

    public C3357x9(C3029k5 r5) {
        Intrinsics.h(r5, "databaseConfig");
        super(r5.f48557a, "com.im_11.1.0.db", null, 1);
        this.f49616a = r5;
    }

    public static void a(SQLiteDatabase r3, Nj r4) {
        r3.execSQL("CREATE TABLE IF NOT EXISTS " + r4.f47161a + " " + r4.f47162b);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final String getDatabaseName() {
        this.f49616a.getClass();
        return "com.im_11.1.0.db";
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase r3) {
        super.onConfigure(r3);
        if (this.f49616a.f48559c != 2) goto L7;
        if (r3 == null) goto L8;
        r3.disableWriteAheadLogging();
        return;
    L8:
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase r3) {
        if (r3 == null) goto L7;
        Iterator r4 = this.f49616a.f48558b.iterator();
    L5:
        if (r4.hasNext() == false) goto L9;
        a(r3, (Nj) r4.next());
        goto L5
    L9:
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
    }
}
