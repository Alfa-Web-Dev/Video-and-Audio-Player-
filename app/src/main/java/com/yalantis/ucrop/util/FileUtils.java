package com.yalantis.ucrop.util;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class FileUtils {
    private static final String TAG = "FileUtils";

    private FileUtils() {
    }

    public static void copyFile(@NonNull String r9, @NonNull String r10) throws IOException {
        if (r9.equalsIgnoreCase(r10) == true) goto L32;
        FileChannel r3 = null;
        FileChannel r4 = new FileInputStream(new File(r9)).getChannel();     // Catch: Throwable -> L18
        FileChannel r8 = new FileOutputStream(new File(r10)).getChannel();     // Catch: Throwable -> L16
        r4.transferTo(0, r4.size(), r8);     // Catch: Throwable -> L13
        r4.close();     // Catch: Throwable -> L13
        r4.close();
        if (r8 == null) goto L31;
        r8.close();
        return;
    L31:
        return;
    L13:
        th = move-exception;
        Throwable r11 = th;
    L15:
        r3 = r4;
    L20:
        if (r3 == null) goto L22;
        r3.close();
    L22:
        if (r8 == null) goto L33;
        r8.close();
        throw r11;
    L33:
        throw r11;
    L16:
        th = move-exception;
        r11 = th;
        r8 = null;
    L18:
        th = move-exception;
        r11 = th;
        r8 = null;
        goto L20
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public static String getDataColumn(Context r8, Uri r9, String r10, String[] r11) {
        ?? r7 = 0;
        Cursor r12 = r8.getContentResolver().query(r9, new String[]{"_data"}, r10, r11, null);     // Catch: Throwable -> L16 IllegalArgumentException -> L18
        if (r12 != null) goto L28;
    L14:
        if (r12 == null) goto L23;
    L15:
        r12.close();
    L23:
        return null;
    L28:
    L12:
        e = move-exception;
        IllegalArgumentException r13 = e;
    L20:
        Log.i(TAG, String.format(Locale.getDefault(), "getDataColumn: _data - [%s]", new Object[]{r13.getMessage()}));     // Catch: Throwable -> L10
        if (r12 == null) goto L23;
    L6:
        if (r12.moveToFirst() == false) goto L14;
        String r14 = r12.getString(r12.getColumnIndexOrThrow("_data"));     // Catch: Throwable -> L10 IllegalArgumentException -> L12
        r12.close();
        return r14;
    L10:
        th = move-exception;
        Throwable r15 = th;
        r7 = r8;
    L24:
        if (r7 == 0) goto L31;
        r7.close();
        throw r15;
    L31:
        throw r15;
    L18:
        e = move-exception;
        r13 = e;
        r12 = null;
    L16:
        th = move-exception;
        r15 = th;
        goto L24
    }

    @SuppressLint({"NewApi"})
    public static String getPath(Context r5, Uri r6) {
        Uri r3 = null;
        if (DocumentsContract.isDocumentUri(r5, r6) == false) goto L33;
        if (isExternalStorageDocument(r6) == false) goto L11;
        String[] r7 = DocumentsContract.getDocumentId(r6).split(":");
        if ("primary".equalsIgnoreCase(r7[0]) == true) goto L9;
    L44:
        return null;
    L9:
        return Environment.getExternalStorageDirectory() + "/" + r7[1];
    L11:
        if (isDownloadsDocument(r6) == false) goto L20;
        String r8 = DocumentsContract.getDocumentId(r6);
        if (TextUtils.isEmpty(r8) == true) goto L44;
        return getDataColumn(r5, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(r8).longValue()), null, null);
    L16:
        e = move-exception;
        Log.i(TAG, e.getMessage());
        return null;
    L20:
        if (isMediaDocument(r6) == false) goto L44;
        String[] r9 = DocumentsContract.getDocumentId(r6).split(":");
        String r4 = r9[0];
        if ("image".equals(r4) == false) goto L25;
        r3 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    L31:
        return getDataColumn(r5, r3, "_id=?", new String[]{r9[1]});
    L25:
        if ("video".equals(r4) == false) goto L28;
        r3 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        goto L31
    L28:
        if ("audio".equals(r4) == false) goto L31;
        r3 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        goto L31
    L33:
        if (HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT.equalsIgnoreCase(r6.getScheme()) == false) goto L41;
        if (isGooglePhotosUri(r6) == false) goto L39;
        return r6.getLastPathSegment();
    L39:
        return getDataColumn(r5, r6, null, null);
    L41:
        if ("file".equalsIgnoreCase(r6.getScheme()) == false) goto L44;
        return r6.getPath();
    }

    public static boolean isDownloadsDocument(Uri r3) {
        return "com.android.providers.downloads.documents".equals(r3.getAuthority());
    }

    public static boolean isExternalStorageDocument(Uri r3) {
        return "com.android.externalstorage.documents".equals(r3.getAuthority());
    }

    public static boolean isGooglePhotosUri(Uri r3) {
        return "com.google.android.apps.photos.content".equals(r3.getAuthority());
    }

    public static boolean isMediaDocument(Uri r3) {
        return "com.android.providers.media.documents".equals(r3.getAuthority());
    }
}
