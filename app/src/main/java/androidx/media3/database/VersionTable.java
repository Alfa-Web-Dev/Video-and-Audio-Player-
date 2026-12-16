package androidx.media3.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class VersionTable {
    private static final String COLUMN_FEATURE = "feature";
    private static final String COLUMN_INSTANCE_UID = "instance_uid";
    private static final String COLUMN_VERSION = "version";
    public static final int FEATURE_CACHE_CONTENT_METADATA = 1;
    public static final int FEATURE_CACHE_FILE_METADATA = 2;
    public static final int FEATURE_EXTERNAL = 1000;
    public static final int FEATURE_OFFLINE = 0;
    private static final String PRIMARY_KEY = "PRIMARY KEY (feature, instance_uid)";
    private static final String SQL_CREATE_TABLE_IF_NOT_EXISTS = "CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))";
    private static final String TABLE_NAME = "ExoPlayerVersions";
    public static final int VERSION_UNSET = -1;
    private static final String WHERE_FEATURE_AND_INSTANCE_UID_EQUALS = "feature = ? AND instance_uid = ?";

    static {
        MediaLibraryInfo.registerModule("media3.database");
    }

    private VersionTable() {
    }

    private static String[] featureAndInstanceUidArguments(int r3, String r4) {
        return new String[]{Integer.toString(r3), r4};
    }

    public static int getVersion(SQLiteDatabase r10, int r11, String r12) throws DatabaseIOException {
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
            java.lang.String r0 = "ExoPlayerVersions"
            boolean r0 = androidx.media3.common.util.Util.tableExists(r10, r0)     // Catch: android.database.SQLException -> L45
            r1 = -1
            if (r0 != 0) goto La
            return r1
        La:
            java.lang.String r3 = "ExoPlayerVersions"
            java.lang.String r0 = "version"
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch: android.database.SQLException -> L45
            java.lang.String r5 = "feature = ? AND instance_uid = ?"
            java.lang.String[] r6 = featureAndInstanceUidArguments(r11, r12)     // Catch: android.database.SQLException -> L45
            r8 = 0
            r9 = 0
            r7 = 0
            r2 = r10
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: android.database.SQLException -> L45
            int r11 = r10.getCount()     // Catch: java.lang.Throwable -> L37
            if (r11 != 0) goto L2b
            r10.close()     // Catch: android.database.SQLException -> L45
            return r1
        L2b:
            r10.moveToNext()     // Catch: java.lang.Throwable -> L37
            r11 = 0
            int r11 = r10.getInt(r11)     // Catch: java.lang.Throwable -> L37
            r10.close()     // Catch: android.database.SQLException -> L45
            return r11
        L37:
            r0 = move-exception
            r11 = r0
            if (r10 == 0) goto L44
            r10.close()     // Catch: java.lang.Throwable -> L3f
            goto L44
        L3f:
            r0 = move-exception
            r10 = r0
            r11.addSuppressed(r10)     // Catch: android.database.SQLException -> L45
        L44:
            throw r11     // Catch: android.database.SQLException -> L45
        L45:
            r0 = move-exception
            r10 = r0
            androidx.media3.database.DatabaseIOException r11 = new androidx.media3.database.DatabaseIOException
            r11.<init>(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.database.VersionTable.getVersion(android.database.sqlite.SQLiteDatabase, int, java.lang.String):int");
    }

    public static void removeVersion(SQLiteDatabase r3, int r4, String r5) throws DatabaseIOException {
    L8:
        e = move-exception;
        throw new DatabaseIOException(e);
    L4:
        if (Util.tableExists(r3, TABLE_NAME) == true) goto L6;
        return;
    L6:
        r3.delete(TABLE_NAME, WHERE_FEATURE_AND_INSTANCE_UID_EQUALS, featureAndInstanceUidArguments(r4, r5));     // Catch: SQLException -> L8
    }

    public static void setVersion(SQLiteDatabase r3, int r4, String r5, int r6) throws DatabaseIOException {
        r3.execSQL(SQL_CREATE_TABLE_IF_NOT_EXISTS);     // Catch: SQLException -> L4
        ContentValues r7 = new ContentValues();     // Catch: SQLException -> L4
        r7.put(COLUMN_FEATURE, Integer.valueOf(r4));     // Catch: SQLException -> L4
        r7.put(COLUMN_INSTANCE_UID, r5);     // Catch: SQLException -> L4
        r7.put("version", Integer.valueOf(r6));     // Catch: SQLException -> L4
        r3.replaceOrThrow(TABLE_NAME, null, r7);     // Catch: SQLException -> L4
        return;
    L4:
        e = move-exception;
        throw new DatabaseIOException(e);
    }
}
