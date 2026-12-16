package com.mbridge.msdk.foundation.download.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.GlobalComponent;
import com.mbridge.msdk.foundation.download.utils.Objects;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DatabaseHelper implements IDatabaseHelper {
    private volatile SQLiteDatabase database;
    private final IDatabaseOpenHelper databaseOpenHelper;
    private final Handler handler;
    private final String tableName;

    public DatabaseHelper(Context r3, Handler r4, IDatabaseOpenHelper r5) {
        this.handler = r4;
        this.databaseOpenHelper = r5;
        this.tableName = GlobalComponent.getInstance().getDatabaseTableName();
    }

    static /* synthetic */ SQLiteDatabase access$000(DatabaseHelper r3) {
        return r3.database;
    }

    static /* synthetic */ SQLiteDatabase access$002(DatabaseHelper r3, SQLiteDatabase r4) {
        r3.database = r4;
        return r4;
    }

    static /* synthetic */ IDatabaseOpenHelper access$100(DatabaseHelper r3) {
        return r3.databaseOpenHelper;
    }

    static /* synthetic */ String access$200(DatabaseHelper r3) {
        return r3.tableName;
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public void clear() {
        this.handler.post(new AnonymousClass9(this));
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public void find(final String r3, final String r4, final IDatabaseHelper.IDatabaseListener r5) {
        this.handler.post(new AnonymousClass1(this, r5, r3, r4));
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public List<DownloadModel> findAll() {
        ArrayList r3 = new ArrayList();
        Cursor r4 = null;
    L6:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L28;
        e.printStackTrace();     // Catch: Throwable -> L26
    L28:
        return r3;
    L26:
        if (r4 == null) goto L28;
        r4.close();
        goto L28
    L4:
        if (Objects.isNull(this.database) == false) goto L9;
        this.database = this.databaseOpenHelper.getWritableDatabase();     // Catch: Exception -> L6 Throwable -> L26
    L9:
        if (Objects.isNull(this.database) == true) goto L28;
        if (this.database.isOpen() == false) goto L28;
        r4 = rawQuery("SELECT * FROM " + this.tableName, null);     // Catch: Exception -> L6 Throwable -> L26
        if (r4 == null) goto L19;
    L15:
        if (r4.moveToNext() == false) goto L19;
        r3.add(DownloadModel.create(r4));     // Catch: Exception -> L6 Throwable -> L26
        goto L15
    L19:
        if (r4 == null) goto L28;
        r4.close();
        return r3;
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public void findByDownloadUrl(final String r3, final IDatabaseHelper.IDatabaseListener r4) {
        this.handler.post(new AnonymousClass2(this, r4, r3));
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public List<DownloadModel> getUnwantedModels(long r6) {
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
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r5.database     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            boolean r2 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r2)     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            if (r2 == 0) goto L1b
            com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper r2 = r5.databaseOpenHelper     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            r5.database = r2     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            goto L1b
        L17:
            r6 = move-exception
            goto L86
        L19:
            r6 = move-exception
            goto L79
        L1b:
            android.database.sqlite.SQLiteDatabase r2 = r5.database     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            boolean r2 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r2)     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            if (r2 != 0) goto L85
            android.database.sqlite.SQLiteDatabase r2 = r5.database     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            boolean r2 = r2.isOpen()     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            if (r2 != 0) goto L2c
            goto L85
        L2c:
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            long r2 = r2 - r6
            android.database.sqlite.SQLiteDatabase r6 = r5.database     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            r7.<init>()     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            java.lang.String r4 = "SELECT * FROM "
            r7.append(r4)     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            java.lang.String r4 = r5.tableName     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            r7.append(r4)     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            java.lang.String r4 = " WHERE "
            r7.append(r4)     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            java.lang.String r4 = "last_modified_time"
            r7.append(r4)     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            java.lang.String r4 = " <= ?"
            r7.append(r4)     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            android.database.Cursor r1 = r6.rawQuery(r7, r2)     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            if (r1 == 0) goto L76
            boolean r6 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            if (r6 == 0) goto L76
        L69:
            com.mbridge.msdk.foundation.download.database.DownloadModel r6 = com.mbridge.msdk.foundation.download.database.DownloadModel.create(r1)     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            r0.add(r6)     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            boolean r6 = r1.moveToNext()     // Catch: java.lang.Throwable -> L17 java.lang.Exception -> L19
            if (r6 != 0) goto L69
        L76:
            if (r1 == 0) goto L85
            goto L82
        L79:
            boolean r7 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch: java.lang.Throwable -> L17
            if (r7 == 0) goto L80
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L17
        L80:
            if (r1 == 0) goto L85
        L82:
            r1.close()
        L85:
            return r0
        L86:
            if (r1 == 0) goto L8b
            r1.close()
        L8b:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.database.DatabaseHelper.getUnwantedModels(long):java.util.List");
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public void insert(final DownloadModel r3) {
        this.handler.postAtFrontOfQueue(new AnonymousClass3(this, r3));
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public Cursor rawQuery(String r3, String[] r4) {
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
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r2.database     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            boolean r1 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            if (r1 == 0) goto L17
            com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper r1 = r2.databaseOpenHelper     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r2.database = r1     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            goto L17
        L12:
            r3 = move-exception
            goto L84
        L15:
            r3 = move-exception
            goto L66
        L17:
            android.database.sqlite.SQLiteDatabase r1 = r2.database     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            boolean r1 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            if (r1 != 0) goto L4f
            android.database.sqlite.SQLiteDatabase r1 = r2.database     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            boolean r1 = r1.isOpen()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            if (r1 != 0) goto L28
            goto L4f
        L28:
            android.database.sqlite.SQLiteDatabase r1 = r2.database     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            android.database.sqlite.SQLiteDatabase r1 = r2.database     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            android.database.Cursor r3 = r1.rawQuery(r3, r4)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            android.database.sqlite.SQLiteDatabase r4 = r2.database     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r4.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            android.database.sqlite.SQLiteDatabase r4 = r2.database     // Catch: java.lang.Throwable -> L46
            boolean r4 = r4.inTransaction()     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L4e
            android.database.sqlite.SQLiteDatabase r4 = r2.database     // Catch: java.lang.Throwable -> L46
            r4.endTransaction()     // Catch: java.lang.Throwable -> L46
            return r3
        L46:
            r4 = move-exception
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r0 == 0) goto L4e
            r4.printStackTrace()
        L4e:
            return r3
        L4f:
            android.database.sqlite.SQLiteDatabase r3 = r2.database     // Catch: java.lang.Throwable -> L5d
            boolean r3 = r3.inTransaction()     // Catch: java.lang.Throwable -> L5d
            if (r3 == 0) goto L65
            android.database.sqlite.SQLiteDatabase r3 = r2.database     // Catch: java.lang.Throwable -> L5d
            r3.endTransaction()     // Catch: java.lang.Throwable -> L5d
            return r0
        L5d:
            r3 = move-exception
            boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r4 == 0) goto L65
            r3.printStackTrace()
        L65:
            return r0
        L66:
            boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch: java.lang.Throwable -> L12
            if (r4 == 0) goto L6d
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L12
        L6d:
            android.database.sqlite.SQLiteDatabase r3 = r2.database     // Catch: java.lang.Throwable -> L7b
            boolean r3 = r3.inTransaction()     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L83
            android.database.sqlite.SQLiteDatabase r3 = r2.database     // Catch: java.lang.Throwable -> L7b
            r3.endTransaction()     // Catch: java.lang.Throwable -> L7b
            goto L83
        L7b:
            r3 = move-exception
            boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r4 == 0) goto L83
            r3.printStackTrace()
        L83:
            return r0
        L84:
            android.database.sqlite.SQLiteDatabase r4 = r2.database     // Catch: java.lang.Throwable -> L92
            boolean r4 = r4.inTransaction()     // Catch: java.lang.Throwable -> L92
            if (r4 == 0) goto L9a
            android.database.sqlite.SQLiteDatabase r4 = r2.database     // Catch: java.lang.Throwable -> L92
            r4.endTransaction()     // Catch: java.lang.Throwable -> L92
            goto L9a
        L92:
            r4 = move-exception
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r0 == 0) goto L9a
            r4.printStackTrace()
        L9a:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.database.DatabaseHelper.rawQuery(java.lang.String, java.lang.String[]):android.database.Cursor");
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public void remove(final String r3, final String r4) {
        this.handler.post(new AnonymousClass6(this, r3, r4));
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public void update(final DownloadModel r3, final String r4) {
        this.handler.post(new AnonymousClass4(this, r3, r4));
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public void updateProgress(final String r3, final String r4, final DownloadModel r5) {
        this.handler.post(new AnonymousClass5(this, r5, r3, r4));
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public void updateUnzipResource(final String r3, String r4, long r5) {
        this.handler.post(new AnonymousClass8(this, r3));
    }

    @Override // com.mbridge.msdk.foundation.download.database.IDatabaseHelper
    public void remove(final String r3) {
        this.handler.post(new AnonymousClass7(this, r3));
    }
}
