package com.apm.insight.e.a;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.c;
import com.apm.insight.runtime.j;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f23965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23966b;

    protected a(String r3) {
        this.f23966b = "_id";
        this.f23965a = r3;
    }

    protected abstract ContentValues a(T r3);

    protected abstract HashMap<String, String> a();

    public final void a(SQLiteDatabase r6) {
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L6
        r3.append("CREATE TABLE ");     // Catch: Throwable -> L6
        r3.append(this.f23965a);     // Catch: Throwable -> L6
        r3.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");     // Catch: Throwable -> L6
        HashMap<String, String> r4 = a();     // Catch: Throwable -> L6
        Iterator<String> r5 = r4.keySet().iterator();     // Catch: Throwable -> L6
    L4:
        if (r5.hasNext() == false) goto L8;
        String r7 = r5.next();     // Catch: Throwable -> L6
        r3.append(r7);     // Catch: Throwable -> L6
        r3.append(" ");     // Catch: Throwable -> L6
        r3.append(r4.get(r7));     // Catch: Throwable -> L6
        r3.append(",");     // Catch: Throwable -> L6
        goto L4
    L8:
        r3.delete(r3.length() - 1, r3.length());     // Catch: Throwable -> L6
        r3.append(")");     // Catch: Throwable -> L6
        r6.execSQL(r3.toString());     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        c.a();
        j.a(th, "NPTH_CATCH");
    }

    public void a(SQLiteDatabase r3, T r4) {
        if (r3 == null) goto L11;
        if (r4 == null) goto L12;
        r3.insert(this.f23965a, null, a(r4));     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.apm.insight.a.b(th);
        return;
    L12:
        return;
    }
}
