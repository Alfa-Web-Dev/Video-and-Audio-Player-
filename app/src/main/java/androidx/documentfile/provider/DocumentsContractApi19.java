package androidx.documentfile.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(19)
class DocumentsContractApi19 {
    private static final int FLAG_VIRTUAL_DOCUMENT = 512;
    private static final String TAG = "DocumentFile";

    private DocumentsContractApi19() {
    }

    public static boolean canRead(Context r3, Uri r4) {
        if (r3.checkCallingOrSelfUriPermission(r4, 1) == 0) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(getRawType(r3, r4)) == false) goto L8;
        return false;
    L8:
        return true;
    }

    public static boolean canWrite(Context r4, Uri r5) {
        if (r4.checkCallingOrSelfUriPermission(r5, 2) == 0) goto L5;
        return false;
    L5:
        String r3 = getRawType(r4, r5);
        int r6 = queryForInt(r4, r5, "flags", 0);
        if (TextUtils.isEmpty(r3) == false) goto L9;
        return false;
    L9:
        if ((r6 & 4) == 0) goto L12;
        return true;
    L12:
        if ("vnd.android.document/directory".equals(r3) == false) goto L17;
        if ((r6 & 8) == 0) goto L17;
        return true;
    L17:
        if (TextUtils.isEmpty(r3) == false) goto L19;
    L21:
        return false;
    L19:
        if ((r6 & 2) == 0) goto L21;
        return true;
    }

    private static void closeQuietly(@Nullable AutoCloseable r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        a.a(r3);     // Catch: Exception -> L8 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    public static boolean exists(Context r7, Uri r8) {
        ContentResolver r3 = r7.getContentResolver();
        boolean r9 = false;
        Cursor r6 = null;
        r6 = r3.query(r8, new String[]{"document_id"}, null, null, null);     // Catch: Throwable -> L8 Exception -> L10
        if (r6.getCount() <= 0) goto L6;
        r9 = true;
    L6:
        closeQuietly(r6);
        return r9;
    L10:
        e = move-exception;
        Log.w(TAG, "Failed query: " + e);     // Catch: Throwable -> L8
        closeQuietly(r6);
        return false;
    L8:
        th = move-exception;
        closeQuietly(r6);
        throw th;
    }

    public static long getFlags(Context r3, Uri r4) {
        return queryForLong(r3, r4, "flags", 0);
    }

    @Nullable
    public static String getName(Context r3, Uri r4) {
        return queryForString(r3, r4, "_display_name", null);
    }

    @Nullable
    private static String getRawType(Context r3, Uri r4) {
        return queryForString(r3, r4, "mime_type", null);
    }

    @Nullable
    public static String getType(Context r3, Uri r4) {
        String r5 = getRawType(r3, r4);
        if ("vnd.android.document/directory".equals(r5) == false) goto L6;
        return null;
    L6:
        return r5;
    }

    public static boolean isDirectory(Context r3, Uri r4) {
        return "vnd.android.document/directory".equals(getRawType(r3, r4));
    }

    public static boolean isFile(Context r3, Uri r4) {
        String r5 = getRawType(r3, r4);
        if ("vnd.android.document/directory".equals(r5) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L11;
        return true;
    L11:
        return false;
    }

    public static boolean isVirtual(Context r4, Uri r5) {
        if (DocumentsContract.isDocumentUri(r4, r5) == true) goto L6;
        return false;
    L6:
        if ((getFlags(r4, r5) & 512) == 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static long lastModified(Context r3, Uri r4) {
        return queryForLong(r3, r4, "last_modified", 0);
    }

    public static long length(Context r3, Uri r4) {
        return queryForLong(r3, r4, "_size", 0);
    }

    private static int queryForInt(Context r3, Uri r4, String r5, int r6) {
        return (int) queryForLong(r3, r4, r5, r6);
    }

    private static long queryForLong(Context r6, Uri r7, String r8, long r9) {
        ContentResolver r3 = r6.getContentResolver();
        Cursor r10 = null;
        r10 = r3.query(r7, new String[]{r8}, null, null, null);     // Catch: Throwable -> L10 Exception -> L12
        if (r10.moveToFirst() == true) goto L6;
    L14:
        closeQuietly(r10);
        return r9;
    L6:
        if (r10.isNull(0) == true) goto L14;
        long r11 = r10.getLong(0);     // Catch: Throwable -> L10 Exception -> L12
        closeQuietly(r10);
        return r11;
    L10:
        th = move-exception;
        closeQuietly(r10);
        throw th;
    L12:
        e = move-exception;
        Log.w(TAG, "Failed query: " + e);     // Catch: Throwable -> L10
        closeQuietly(r10);
        return r9;
    }

    @Nullable
    private static String queryForString(Context r6, Uri r7, String r8, @Nullable String r9) {
        ContentResolver r3 = r6.getContentResolver();
        Cursor r10 = null;
        r10 = r3.query(r7, new String[]{r8}, null, null, null);     // Catch: Throwable -> L10 Exception -> L12
        if (r10.moveToFirst() == true) goto L6;
    L14:
        closeQuietly(r10);
        return r9;
    L6:
        if (r10.isNull(0) == true) goto L14;
        String r11 = r10.getString(0);     // Catch: Throwable -> L10 Exception -> L12
        closeQuietly(r10);
        return r11;
    L10:
        th = move-exception;
        closeQuietly(r10);
        throw th;
    L12:
        e = move-exception;
        Log.w(TAG, "Failed query: " + e);     // Catch: Throwable -> L10
        closeQuietly(r10);
        return r9;
    }
}
