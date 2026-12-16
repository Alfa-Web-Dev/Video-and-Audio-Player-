package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;

/* JADX INFO: loaded from: classes5.dex */
public class i extends a<com.mbridge.msdk.foundation.entity.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i f53530a;

    private i(f r3) {
        super(r3);
    }

    public static synchronized i a(f r3) {
        monitor-enter(i.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f53530a != null) goto L9;
        f53530a = new i(r3);     // Catch: Throwable -> L7
    L9:
        i r4 = f53530a;     // Catch: Throwable -> L7
        monitor-exit(i.class);
        return r4;
    }

    public synchronized void a(String r5) {
        monitor-enter(this);
        String[] r6 = {String.valueOf(System.currentTimeMillis() - 86400000), r5};     // Catch: Throwable -> L7 Exception -> L12
        if (getWritableDatabase() == null) goto L10;
        getWritableDatabase().delete("fq_info", "time< ? and unitId=?", r6);     // Catch: Throwable -> L7 Exception -> L12
    L7:
        th = move-exception;
        throw th;
    L10:
        monitor-exit(this);
    }

    public synchronized void a(com.mbridge.msdk.foundation.entity.f r5) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            monitor-enter(r4)
            android.database.sqlite.SQLiteDatabase r0 = r4.getWritableDatabase()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            if (r0 != 0) goto L9
            monitor-exit(r4)
            return
        L9:
            if (r5 == 0) goto L74
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r0.<init>()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.String r1 = "id"
            java.lang.String r2 = r5.a()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.String r1 = "time"
            long r2 = r5.b()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.String r1 = "unitId"
            java.lang.String r2 = r5.d()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.String r1 = "type"
            int r2 = r5.c()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.String r1 = r5.d()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.String r2 = r5.a()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            boolean r1 = r4.a(r1, r2)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            if (r1 == 0) goto L66
            java.lang.String r1 = "id = ? AND unitId = ? "
            java.lang.String r2 = r5.a()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.String r5 = r5.d()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.String[] r5 = new java.lang.String[]{r2, r5}     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            android.database.sqlite.SQLiteDatabase r2 = r4.getWritableDatabase()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.String r3 = "fq_info"
            r2.update(r3, r0, r1, r5)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            goto L74
        L62:
            r5 = move-exception
            goto L76
        L64:
            r5 = move-exception
            goto L71
        L66:
            android.database.sqlite.SQLiteDatabase r5 = r4.getWritableDatabase()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.String r1 = "fq_info"
            r2 = 0
            r5.insert(r1, r2, r0)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            goto L74
        L71:
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L62
        L74:
            monitor-exit(r4)
            return
        L76:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L62
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.i.a(com.mbridge.msdk.foundation.entity.f):void");
    }

    private synchronized boolean a(String r3, String r4) {
        monitor-enter(this);
        String[] r5 = {r3, r4};     // Catch: Throwable -> L12 Exception -> L14
        Cursor r6 = getReadableDatabase().rawQuery("select id from fq_info where unitId= ?  and id= ? ", r5);     // Catch: Throwable -> L12 Exception -> L14
        if (r6 != null) goto L7;
    L16:
        if (r6 == null) goto L18;
        r6.close();     // Catch: Throwable -> L12 Exception -> L14
    L18:
        monitor-exit(this);
        return false;
    L7:
        if (r6.getCount() <= 0) goto L16;
        r6.close();     // Catch: Throwable -> L12 Exception -> L14
        monitor-exit(this);
        return true;
    L14:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L12
        return false;
    L12:
        th = move-exception;
        throw th;
    }
}
