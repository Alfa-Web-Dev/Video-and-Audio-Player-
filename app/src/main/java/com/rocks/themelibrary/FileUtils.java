package com.rocks.themelibrary;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class FileUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f74442a;

    static {
    }

    public FileUtils(Context r3) {
        this.f74442a = r3;
    }

    private String a(Uri r9, String r10) {
        Cursor r11 = this.f74442a.getContentResolver().query(r9, new String[]{"_display_name", "_size"}, null, null, null);
        int r3 = r11.getColumnIndex("_display_name");
        int r4 = r11.getColumnIndex("_size");
        r11.moveToFirst();
        String r5 = r11.getString(r3);
        if (r11.getLong(r4) <= 1000000000) goto L7;
        return null;
    L7:
        if (r10.equals("") == true) goto L12;
        File r12 = new File(this.f74442a.getFilesDir() + "/" + r10);
        if (r12.exists() == true) goto L11;
        r12.mkdir();
    L11:
        File r13 = new File(this.f74442a.getFilesDir() + "/" + r10 + "/" + r5);
    L21:
        InputStream r14 = this.f74442a.getContentResolver().openInputStream(r9);     // Catch: Exception -> L20
        FileOutputStream r6 = new FileOutputStream(r13);     // Catch: Exception -> L20
        byte[] r7 = new byte[1024];     // Catch: Exception -> L20
    L14:
        int r8 = r14.read(r7);     // Catch: Exception -> L20
        if (r8 == (-1)) goto L17;
        r6.write(r7, 0, r8);     // Catch: Exception -> L20
        goto L14
    L17:
        r14.close();     // Catch: Exception -> L20
        r6.close();     // Catch: Exception -> L20
    L19:
        return r13.getPath();
    L12:
        r13 = new File(this.f74442a.getFilesDir() + "/" + r5);
        goto L21
    }

    private boolean b(String r3) {
        return new File(r3).exists();
    }

    private String c(Context r9, Uri r10, String r11, String[] r12) {
        String[] r3 = {"_data"};
        Cursor r7 = null;
        Cursor r13 = r9.getContentResolver().query(r10, r3, r11, r12, null);     // Catch: Throwable -> L15
        if (r13 != null) goto L22;
    L12:
        if (r13 == null) goto L14;
        r13.close();
    L14:
        return null;
    L22:
    L10:
        th = move-exception;
        Throwable r14 = th;
        r7 = r13;
    L17:
        if (r7 == null) goto L24;
        r7.close();
        throw r14;
    L24:
        throw r14;
    L6:
        if (r13.moveToFirst() == false) goto L12;
        String r15 = r13.getString(r13.getColumnIndexOrThrow("_data"));     // Catch: Throwable -> L10
        r13.close();
        return r15;
    L15:
        th = move-exception;
        r14 = th;
        goto L17
    }

    private String d(Uri r10) {
        Cursor r11 = this.f74442a.getContentResolver().query(r10, null, null, null, null);
        int r3 = r11.getColumnIndex("_display_name");
        int r4 = r11.getColumnIndex("_size");
        r11.moveToFirst();
        String r5 = r11.getString(r3);
        Long.toString(r11.getLong(r4));
        File r12 = new File(this.f74442a.getCacheDir(), r5);
        InputStream r6 = this.f74442a.getContentResolver().openInputStream(r10);     // Catch: Exception -> L7
        FileOutputStream r7 = new FileOutputStream(r12);     // Catch: Exception -> L7
        byte[] r8 = new byte[Math.min(r6.available(), 1048576)];     // Catch: Exception -> L7
    L4:
        int r9 = r6.read(r8);     // Catch: Exception -> L7
        if (r9 == (-1)) goto L9;
        r7.write(r8, 0, r9);     // Catch: Exception -> L7
        goto L4
    L9:
        Log.e("File Size", "Size " + r12.length());     // Catch: Exception -> L7
        r6.close();     // Catch: Exception -> L7
        r7.close();     // Catch: Exception -> L7
        Log.e("File Path", "Path " + r12.getPath());     // Catch: Exception -> L7
        Log.e("File Size", "Size " + r12.length());     // Catch: Exception -> L7
    L13:
        return r12.getPath();
    L7:
        e = move-exception;
        Log.e("Exception", e.getMessage());
        goto L13
    }

    private String e(Uri r3) {
        return a(r3, "whatsapp");
    }

    private String g(String[] r4) {
        String r3 = r4[0];
        String r5 = "/" + r4[1];
        if ("primary".equalsIgnoreCase(r3) == false) goto L7;
        String r6 = Environment.getExternalStorageDirectory() + r5;
        if (b(r6) == false) goto L7;
        return r6;
    L7:
        String r7 = System.getenv("SECONDARY_STORAGE") + r5;
        if (b(r7) == false) goto L10;
        return r7;
    L10:
        String r8 = System.getenv("EXTERNAL_STORAGE") + r5;
        b(r8);
        return r8;
    }

    private boolean h(Uri r3) {
        return "com.android.providers.downloads.documents".equals(r3.getAuthority());
    }

    private boolean i(Uri r3) {
        return "com.android.externalstorage.documents".equals(r3.getAuthority());
    }

    private boolean j(Uri r3) {
        if ("com.google.android.apps.docs.storage".equals(r3.getAuthority()) == false) goto L5;
        return true;
    L5:
        if ("com.google.android.apps.docs.storage.legacy".equals(r3.getAuthority()) == true) goto L11;
        return false;
    L11:
        return true;
    }

    private boolean k(Uri r3) {
        return "com.google.android.apps.photos.content".equals(r3.getAuthority());
    }

    private boolean l(Uri r3) {
        return "com.android.providers.media.documents".equals(r3.getAuthority());
    }

    public static boolean m(Uri r3) {
        return "com.whatsapp.provider.media".equals(r3.getAuthority());
    }

    public String f(Uri r12) {
        Cursor r4 = null;
        Uri r5 = null;
        if (i(r12) == false) goto L9;
        String[] r13 = DocumentsContract.getDocumentId(r12).split(":");
        String r3 = r13[0];
        String r14 = g(r13);
        if (r14 == "") goto L7;
        return r14;
    L7:
        return null;
    L9:
        if (h(r12) == true) goto L78;
        Uri r6 = r12;
    L39:
        if (l(r6) == false) goto L52;
        String[] r15 = DocumentsContract.getDocumentId(r6).split(":");
        String r7 = r15[0];
        if ("image".equals(r7) == false) goto L44;
        r5 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    L50:
        return c(this.f74442a, r5, "_id=?", new String[]{r15[1]});
    L44:
        if ("video".equals(r7) == false) goto L47;
        r5 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        goto L50
    L47:
        if ("audio".equals(r7) == false) goto L50;
        r5 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        goto L50
    L52:
        if (j(r6) == false) goto L56;
        return d(r6);
    L56:
        if (m(r6) == false) goto L60;
        return e(r6);
    L60:
        if (HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT.equalsIgnoreCase(r6.getScheme()) == false) goto L72;
        if (k(r6) == false) goto L66;
        return r6.getLastPathSegment();
    L66:
        if (j(r6) == false) goto L70;
        return d(r6);
    L70:
        return a(r6, "userfiles");
    L72:
        if ("file".equalsIgnoreCase(r6.getScheme()) == true) goto L74;
        return null;
    L74:
        return r6.getPath();
    L78:
        r6 = r12;
        Cursor r16 = this.f74442a.getContentResolver().query(r6, new String[]{"_display_name"}, null, null, null);     // Catch: Throwable -> L33
        if (r16 != null) goto L76;
    L20:
        if (r16 == null) goto L22;
        r16.close();
    L22:
        String r17 = DocumentsContract.getDocumentId(r6);
        if (TextUtils.isEmpty(r17) == true) goto L39;
        if (r17.startsWith("raw:") == false) goto L80;
        return r17.replaceFirst("raw:", "");
    L80:
        return c(this.f74442a, ContentUris.withAppendedId(Uri.parse(new String[]{"content://downloads/public_downloads", "content://downloads/my_downloads"}[0]), Long.valueOf(r17).longValue()), null, null);
    L32:
        return r6.getPath().replaceFirst("^/document/raw:", "").replaceFirst("^raw:", "");
    L76:
    L18:
        th = th;
        r4 = r16;
    L34:
        if (r4 == null) goto L36;
        r4.close();
    L36:
        throw th;
    L13:
        if (r16.moveToFirst() == false) goto L20;
        String r8 = Environment.getExternalStorageDirectory().toString() + "/Download/" + r16.getString(0);     // Catch: Throwable -> L18
        if (TextUtils.isEmpty(r8) == true) goto L20;
        r16.close();
        return r8;
    L33:
        th = th;
        goto L34
    }
}
