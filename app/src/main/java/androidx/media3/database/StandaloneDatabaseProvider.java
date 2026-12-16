package androidx.media3.database;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class StandaloneDatabaseProvider extends SQLiteOpenHelper implements DatabaseProvider {
    public static final String DATABASE_NAME = "exoplayer_internal.db";
    private static final String TAG = "SADatabaseProvider";
    private static final int VERSION = 1;

    public StandaloneDatabaseProvider(Context r4) {
        super(r4.getApplicationContext(), DATABASE_NAME, null, 1);
    }

    private static void wipeDatabase(SQLiteDatabase r10) {
        Cursor r11 = r10.query("sqlite_master", new String[]{"type", "name"}, null, null, null, null, null);
    L25:
        if (r11.moveToNext() == false) goto L15;
        String r3 = r11.getString(0);     // Catch: Throwable -> L10
        String r4 = r11.getString(1);     // Catch: Throwable -> L10
        if ("sqlite_sequence".equals(r4) == true) goto L25;
        String r5 = "DROP " + r3 + " IF EXISTS " + r4;     // Catch: Throwable -> L10
        r10.execSQL(r5);     // Catch: Throwable -> L10 SQLException -> L12
    L12:
        e = move-exception;
        Log.e(TAG, "Error executing " + r5, e);     // Catch: Throwable -> L10
        goto L25
    L15:
        r11.close();
        return;
    L10:
        th = move-exception;
        if (r11 == null) goto L35;
        r11.close();     // Catch: Throwable -> L20
        throw th;
    L20:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L35:
        throw th;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r3) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
        wipeDatabase(r3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
    }
}
