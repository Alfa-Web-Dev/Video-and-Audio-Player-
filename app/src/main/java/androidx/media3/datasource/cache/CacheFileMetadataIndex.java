package androidx.media3.datasource.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.WorkerThread;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.database.DatabaseProvider;
import androidx.media3.database.VersionTable;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class CacheFileMetadataIndex {
    private static final String[] COLUMNS = null;
    private static final int COLUMN_INDEX_LAST_TOUCH_TIMESTAMP = 2;
    private static final int COLUMN_INDEX_LENGTH = 1;
    private static final int COLUMN_INDEX_NAME = 0;
    private static final String COLUMN_LAST_TOUCH_TIMESTAMP = "last_touch_timestamp";
    private static final String COLUMN_LENGTH = "length";
    private static final String COLUMN_NAME = "name";
    private static final String TABLE_PREFIX = "ExoPlayerCacheFileMetadata";
    private static final String TABLE_SCHEMA = "(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)";
    private static final int TABLE_VERSION = 1;
    private static final String WHERE_NAME_EQUALS = "name = ?";
    private final DatabaseProvider databaseProvider;
    private String tableName;

    static {
        COLUMNS = new String[]{"name", COLUMN_LENGTH, COLUMN_LAST_TOUCH_TIMESTAMP};
    }

    public CacheFileMetadataIndex(DatabaseProvider r3) {
        this.databaseProvider = r3;
    }

    @WorkerThread
    public static void delete(DatabaseProvider r3, long r4) throws DatabaseIOException {
        String r5 = Long.toHexString(r4);
        String r6 = getTableName(r5);     // Catch: SQLException -> L11
        SQLiteDatabase r7 = r3.getWritableDatabase();     // Catch: SQLException -> L11
        r7.beginTransactionNonExclusive();     // Catch: SQLException -> L11
        VersionTable.removeVersion(r7, 2, r5);     // Catch: Throwable -> L8
        dropTable(r7, r6);     // Catch: Throwable -> L8
        r7.setTransactionSuccessful();     // Catch: Throwable -> L8
        r7.endTransaction();     // Catch: SQLException -> L11
        return;
    L8:
        th = move-exception;
        r7.endTransaction();     // Catch: SQLException -> L11
        throw th;     // Catch: SQLException -> L11
    L11:
        e = move-exception;
        throw new DatabaseIOException(e);
    }

    private static void dropTable(SQLiteDatabase r3, String r4) {
        r3.execSQL("DROP TABLE IF EXISTS " + r4);
    }

    private Cursor getCursor() {
        Preconditions.t(this.tableName);
        return this.databaseProvider.getReadableDatabase().query(this.tableName, COLUMNS, null, null, null, null, null);
    }

    private static String getTableName(String r3) {
        return TABLE_PREFIX + r3;
    }

    @WorkerThread
    public Map<String, CacheFileMetadata> getAll() throws DatabaseIOException {
        Cursor r3 = getCursor();     // Catch: SQLException -> L12
        HashMap r4 = new HashMap(r3.getCount());     // Catch: Throwable -> L8
    L5:
        if (r3.moveToNext() == false) goto L10;
        r4.put((String) Preconditions.t(r3.getString(0)), new CacheFileMetadata(r3.getLong(1), r3.getLong(2)));     // Catch: Throwable -> L8
    L10:
        r3.close();     // Catch: SQLException -> L12
        return r4;
    L8:
        th = move-exception;
        if (r3 != null) goto L25;
    L19:
        throw th;     // Catch: SQLException -> L12
    L25:
        r3.close();     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        th.addSuppressed(th);     // Catch: SQLException -> L12
    L12:
        e = move-exception;
        throw new DatabaseIOException(e);
    }

    @WorkerThread
    public void initialize(long r3) throws DatabaseIOException {
        String r4 = Long.toHexString(r3);     // Catch: SQLException -> L8
        this.tableName = getTableName(r4);     // Catch: SQLException -> L8
        if (VersionTable.getVersion(this.databaseProvider.getReadableDatabase(), 2, r4) == 1) goto L13;
        SQLiteDatabase r5 = this.databaseProvider.getWritableDatabase();     // Catch: SQLException -> L8
        r5.beginTransactionNonExclusive();     // Catch: SQLException -> L8
        VersionTable.setVersion(r5, 2, r4, 1);     // Catch: Throwable -> L10
        dropTable(r5, this.tableName);     // Catch: Throwable -> L10
        r5.execSQL("CREATE TABLE " + this.tableName + " " + TABLE_SCHEMA);     // Catch: Throwable -> L10
        r5.setTransactionSuccessful();     // Catch: Throwable -> L10
        r5.endTransaction();     // Catch: SQLException -> L8
        return;
    L10:
        th = move-exception;
        r5.endTransaction();     // Catch: SQLException -> L8
        throw th;     // Catch: SQLException -> L8
    L13:
        return;
    L8:
        e = move-exception;
        throw new DatabaseIOException(e);
    }

    @WorkerThread
    public void remove(String r4) throws DatabaseIOException {
        Preconditions.t(this.tableName);
        this.databaseProvider.getWritableDatabase().delete(this.tableName, WHERE_NAME_EQUALS, new String[]{r4});     // Catch: SQLException -> L5
        return;
    L5:
        e = move-exception;
        throw new DatabaseIOException(e);
    }

    @WorkerThread
    public void removeAll(Set<String> r5) throws DatabaseIOException {
        Preconditions.t(this.tableName);
        SQLiteDatabase r3 = this.databaseProvider.getWritableDatabase();     // Catch: SQLException -> L13
        r3.beginTransactionNonExclusive();     // Catch: SQLException -> L13
        Iterator<String> r6 = r5.iterator();     // Catch: Throwable -> L8
    L6:
        if (r6.hasNext() == false) goto L10;
        String r4 = r6.next();     // Catch: Throwable -> L8
        r3.delete(this.tableName, WHERE_NAME_EQUALS, new String[]{r4});     // Catch: Throwable -> L8
        goto L6
    L10:
        r3.setTransactionSuccessful();     // Catch: Throwable -> L8
        r3.endTransaction();     // Catch: SQLException -> L13
        return;
    L8:
        th = move-exception;
        r3.endTransaction();     // Catch: SQLException -> L13
        throw th;     // Catch: SQLException -> L13
    L13:
        e = move-exception;
        throw new DatabaseIOException(e);
    }

    @WorkerThread
    public void set(String r4, long r5, long r7) throws DatabaseIOException {
        Preconditions.t(this.tableName);
        SQLiteDatabase r3 = this.databaseProvider.getWritableDatabase();     // Catch: SQLException -> L5
        ContentValues r6 = new ContentValues();     // Catch: SQLException -> L5
        r6.put("name", r4);     // Catch: SQLException -> L5
        r6.put(COLUMN_LENGTH, Long.valueOf(r5));     // Catch: SQLException -> L5
        r6.put(COLUMN_LAST_TOUCH_TIMESTAMP, Long.valueOf(r7));     // Catch: SQLException -> L5
        r3.replaceOrThrow(this.tableName, null, r6);     // Catch: SQLException -> L5
        return;
    L5:
        e = move-exception;
        throw new DatabaseIOException(e);
    }
}
