package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.Campaign;

/* JADX INFO: loaded from: classes5.dex */
public class m extends a<Campaign> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static m f53535a;

    static {
    }

    private m(f r3) {
        super(r3);
    }

    public static synchronized m a(f r3) {
        monitor-enter(m.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f53535a != null) goto L9;
        f53535a = new m(r3);     // Catch: Throwable -> L7
    L9:
        m r4 = f53535a;     // Catch: Throwable -> L7
        monitor-exit(m.class);
        return r4;
    }

    public synchronized com.mbridge.msdk.foundation.entity.m b(String r7) {
        monitor-enter(this);
    L27:
        th = move-exception;
        throw th;
    L4:
        Cursor r3 = null;
        com.mbridge.msdk.foundation.entity.m r4 = null;
        r4 = null;
        if (TextUtils.isEmpty(r7) == false) goto L74;
        monitor-exit(this);
        return null;
    L74:
        Cursor r8 = getReadableDatabase().rawQuery("SELECT * FROM video WHERE video_url = ? ", new String[]{r7});     // Catch: Throwable -> L34 Exception -> L36
        if (r8 != null) goto L70;
    L24:
        if (r8 != null) goto L66;
    L50:
        monitor-exit(this);
        return r4;
    L66:
        r8.close();     // Catch: Throwable -> L27 Exception -> L29
    L29:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L50;
        q0.b("VideoDao", e.getLocalizedMessage());     // Catch: Throwable -> L27
        goto L50
    L70:
    L22:
        Exception e3 = e;
    L38:
        Exception e4 = e3;
        com.mbridge.msdk.foundation.entity.m r5 = null;
    L40:
        if (MBridgeConstans.DEBUG == false) goto L42;
        q0.b("VideoDao", e4.getLocalizedMessage());     // Catch: Throwable -> L17
    L42:
        if (r8 != null) goto L68;
    L49:
        r4 = r5;
        goto L50
    L68:
        r8.close();     // Catch: Throwable -> L27 Exception -> L45
    L45:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L49;
        q0.b("VideoDao", e.getLocalizedMessage());     // Catch: Throwable -> L27
    L17:
        th = th;
        r3 = r8;
    L52:
        if (r3 != null) goto L64;
    L59:
        throw th;     // Catch: Throwable -> L27
    L64:
        r3.close();     // Catch: Throwable -> L27 Exception -> L55
    L55:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L59;
        q0.b("VideoDao", e.getLocalizedMessage());     // Catch: Throwable -> L27
        goto L59
    L11:
        if (r8.getCount() <= 0) goto L24;
        r5 = new com.mbridge.msdk.foundation.entity.m();     // Catch: Throwable -> L17 Exception -> L22
    L62:
    L19:
        e4 = e;
        goto L40
    L14:
        if (r8.moveToNext() == false) goto L21;
        r5.b(r8.getString(r8.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r5.a(r8.getInt(r8.getColumnIndex("video_state")));     // Catch: Throwable -> L17 Exception -> L19
        r5.b(r8.getLong(r8.getColumnIndex("pregeress_size")));     // Catch: Throwable -> L17 Exception -> L19
        r5.b(r8.getInt(r8.getColumnIndex("total_size")));     // Catch: Throwable -> L17 Exception -> L19
        r5.a(r8.getString(r8.getColumnIndex("video_path")));     // Catch: Throwable -> L17 Exception -> L19
        r5.a(r8.getLong(r8.getColumnIndex("video_download_start")) * 1000);     // Catch: Throwable -> L17 Exception -> L19
        goto L62
    L21:
        r4 = r5;
        goto L24
    L36:
        e = move-exception;
        e3 = e;
        r8 = null;
    L34:
        th = th;
        goto L52
    }

    public synchronized void a(String r4) {
        monitor-enter(this);
        String[] r5 = {r4};     // Catch: Throwable -> L9 Exception -> L11
        if (getWritableDatabase() != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        getWritableDatabase().delete("video", "video_url = ? ", r5);     // Catch: Throwable -> L9 Exception -> L11
    L15:
        monitor-exit(this);
        return;
    L11:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L15;
        q0.b("VideoDao", e.getLocalizedMessage());     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized void a(String r5, long r6) {
        monitor-enter(this);
        if (r6 != 0) goto L23;
        monitor-exit(this);
        return;
    L23:
        ContentValues r3 = new ContentValues();     // Catch: Throwable -> L11 Exception -> L13
        r3.put("video_download_start", Long.valueOf(r6 / 1000));     // Catch: Throwable -> L11 Exception -> L13
        if (a(r5, "") == false) goto L17;
        SQLiteDatabase r7 = getWritableDatabase();     // Catch: Throwable -> L11 Exception -> L13
        r7.update("video", r3, "video_url = ? ", new String[]{r5});     // Catch: Throwable -> L11 Exception -> L13
    L17:
        monitor-exit(this);
        return;
    L13:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L17;
        q0.b("VideoDao", e.getLocalizedMessage());     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized long a(CampaignEx r10, long r11, String r13, int r14) {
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
            Method dump skipped, instruction units count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.m.a(com.mbridge.msdk.foundation.entity.CampaignEx, long, java.lang.String, int):long");
    }

    public synchronized com.mbridge.msdk.foundation.entity.m b(String r6, String r7) {
        monitor-enter(this);
    L29:
        th = move-exception;
        throw th;
    L4:
        Cursor r3 = null;
        if (TextUtils.isEmpty(r6) == false) goto L8;
        monitor-exit(this);
        return null;
    L8:
        com.mbridge.msdk.foundation.entity.m r8 = new com.mbridge.msdk.foundation.entity.m();     // Catch: Throwable -> L29
        r3 = getReadableDatabase().rawQuery("SELECT * FROM video WHERE video_url = ? ", new String[]{r6});     // Catch: Throwable -> L17 Exception -> L19
        if (r3 != null) goto L12;
    L21:
        if (r3 != null) goto L42;
    L31:
        monitor-exit(this);
        return r8;
    L42:
        r3.close();     // Catch: Throwable -> L29 Exception -> L38
        goto L31
    L12:
        if (r3.getCount() <= 0) goto L21;
    L14:
        if (r3.moveToNext() == false) goto L21;
        r8.b(r3.getString(r3.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r8.a(r3.getInt(r3.getColumnIndex("video_state")));     // Catch: Throwable -> L17 Exception -> L19
        r8.b(r3.getLong(r3.getColumnIndex("pregeress_size")));     // Catch: Throwable -> L17 Exception -> L19
        r8.b(r3.getInt(r3.getColumnIndex("total_size")));     // Catch: Throwable -> L17 Exception -> L19
        r8.a(r3.getString(r3.getColumnIndex("video_path")));     // Catch: Throwable -> L17 Exception -> L19
        r8.a(r3.getLong(r3.getColumnIndex("video_download_start")) * 1000);     // Catch: Throwable -> L17 Exception -> L19
    L19:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L26;
        q0.b("VideoDao", e.getLocalizedMessage());     // Catch: Throwable -> L17
    L26:
        if (r3 == null) goto L31;
    L17:
        th = move-exception;
        if (r3 != null) goto L46;
    L35:
        throw th;     // Catch: Throwable -> L29
    L46:
        r3.close();     // Catch: Throwable -> L29 Exception -> L39
        goto L35
    }

    public synchronized boolean a(String r3, String r4) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r5 = "SELECT id FROM video WHERE video_url = ? ";
        String[] r6 = {r3};     // Catch: Throwable -> L6
    L9:
        Cursor r7 = getReadableDatabase().rawQuery(r5, r6);     // Catch: Throwable -> L6
        if (r7 != null) goto L12;
    L22:
        if (r7 != null) goto L36;
    L29:
        monitor-exit(this);
        return false;
    L36:
        r7.close();     // Catch: Throwable -> L6 Exception -> L25
    L25:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L29;
        q0.b("VideoDao", e.getLocalizedMessage());     // Catch: Throwable -> L6
        goto L29
    L12:
        if (r7.getCount() <= 0) goto L22;
        r7.close();     // Catch: Throwable -> L6 Exception -> L15
    L19:
        monitor-exit(this);
        return true;
    L15:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L19;
        q0.b("VideoDao", e.getLocalizedMessage());     // Catch: Throwable -> L6
        goto L19
    L8:
        r6 = new String[]{r3, r4};     // Catch: Throwable -> L6
        r5 = "SELECT id FROM video WHERE video_url = ? AND id = ? ";
        goto L9
    }

    public synchronized long a(String r4, long r5, int r7, long r8) {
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
            monitor-enter(r3)
            r0 = -1
            android.database.sqlite.SQLiteDatabase r1 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            if (r1 != 0) goto Lb
            long r4 = (long) r0
            monitor-exit(r3)
            return r4
        Lb:
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            r1.<init>()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            java.lang.String r2 = "pregeress_size"
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            r1.put(r2, r5)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            java.lang.String r5 = "video_state"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            r1.put(r5, r6)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            java.lang.String r5 = "total_size"
            java.lang.Long r6 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            r1.put(r5, r6)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            java.lang.String r5 = ""
            boolean r5 = r3.a(r4, r5)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            if (r5 == 0) goto L5e
            java.lang.String r5 = "video_url = ? "
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            java.lang.Object r6 = new java.lang.Object     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            r6.<init>()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            android.database.sqlite.SQLiteDatabase r7 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r8 = "video"
            int r0 = r7.update(r8, r1, r5, r4)     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4b
            goto L5e
        L4b:
            r4 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4b
            throw r4     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
        L4e:
            r4 = move-exception
            goto L61
        L50:
            r4 = move-exception
            boolean r5 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch: java.lang.Throwable -> L4e
            if (r5 == 0) goto L5e
            java.lang.String r4 = r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r5 = "VideoDao"
            com.mbridge.msdk.foundation.tools.q0.b(r5, r4)     // Catch: java.lang.Throwable -> L4e
        L5e:
            long r4 = (long) r0
            monitor-exit(r3)
            return r4
        L61:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4e
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.m.a(java.lang.String, long, int, long):long");
    }
}
