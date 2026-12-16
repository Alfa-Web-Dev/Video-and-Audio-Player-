package com.apm.insight.e.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a<com.apm.insight.d.a> {
    public b() {
        super("duplicatelog");
    }

    @Override // com.apm.insight.e.a.a
    protected final /* synthetic */ ContentValues a(com.apm.insight.d.a r4) {
        com.apm.insight.d.a r5 = r4;
        ContentValues r3 = new ContentValues();
        r3.put("path", r5.f23933a);
        r3.put("insert_time", Long.valueOf(r5.f23934b));
        return r3;
    }

    @Override // com.apm.insight.e.a.a
    public final /* bridge */ /* synthetic */ void a(SQLiteDatabase r3, com.apm.insight.d.a r4) {
        a2(r3, r4);
    }

    public final boolean a(SQLiteDatabase r11, String r12) {
        if (r11 != null) goto L5;
    L18:
        return false;
    L5:
        if (TextUtils.isEmpty(r12) == true) goto L18;
        Cursor r13 = r11.query(this.f23965a, null, "path=?", new String[]{r12}, null, null, null);     // Catch: Throwable -> L12
        int r14 = r13.getCount();     // Catch: Throwable -> L12
        r13.close();     // Catch: Throwable -> L10
    L15:
        if (r14 <= 0) goto L18;
        return true;
    L10:
        th = move-exception;
        Throwable r15 = th;
    L14:
        com.apm.insight.a.b(r15);
    L12:
        th = move-exception;
        r15 = th;
        r14 = 0;
        goto L14
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public final void a2(SQLiteDatabase r3, com.apm.insight.d.a r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (a(r3, r4.f23933a) == true) goto L15;
        super.a(r3, r4);
        r3.execSQL("delete from " + this.f23965a + " where _id in (select _id from " + this.f23965a + " order by insert_time desc limit 1000 offset 500)");     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        com.apm.insight.a.b(e);
        return;
    }

    @Override // com.apm.insight.e.a.a
    protected final HashMap<String, String> a() {
        HashMap<String, String> r3 = new HashMap();
        r3.put("path", "TEXT");
        r3.put("insert_time", "INTEGER");
        r3.put("ext1", "TEXT");
        r3.put("ext2", "TEXT");
        return r3;
    }
}
