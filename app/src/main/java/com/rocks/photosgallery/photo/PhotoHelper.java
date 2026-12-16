package com.rocks.photosgallery.photo;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import androidx.documentfile.provider.DocumentFile;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.photosgallery.mediadatastore.MediaStoreData;
import com.rocks.photosgallery.model.AlbumModel;
import com.rocks.photosgallery.utils.Utils;
import com.rocks.themelibrary.AppThemePrefrences;
import com.rocks.themelibrary.MyLogsKt;
import com.rocks.themelibrary.R;
import com.rocks.themelibrary.RemotConfigUtils;
import com.rocks.themelibrary.dbstorage.StorageUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PhotoHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f72851a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f72852b = null;

    static {
        f72851a = new String[]{"jpg", "jpeg", "png"};
        f72852b = new String[]{"mp4", "mp4v", "avi", "asf", "avchd", "dav", "arf", "ts", "mov", DownloadCommon.DOWNLOAD_REPORT_QUERY_TIMEOUT, "trc", "dv4", "dv4", "mpg", "mpeg", "mpeg4", "webm", "ogv", "vp9", "vob", "3gp", "riff", "m2ts", "m3u", "avc", "mkv", "wav", "flv", "wmv", "divx", "swf"};
    }

    public static String a(Context r8, Uri r9, String r10, String[] r11) {
        String[] r3 = {"_data"};
        Cursor r7 = null;
        Cursor r12 = r8.getContentResolver().query(r9, r3, r10, r11, null);     // Catch: Throwable -> L15
        if (r12 != null) goto L22;
    L12:
        if (r12 == null) goto L14;
        r12.close();
    L14:
        return null;
    L22:
    L10:
        th = move-exception;
        Throwable r13 = th;
        r7 = r12;
    L17:
        if (r7 == null) goto L24;
        r7.close();
        throw r13;
    L24:
        throw r13;
    L6:
        if (r12.moveToFirst() == false) goto L12;
        String r14 = r12.getString(r12.getColumnIndexOrThrow("_data"));     // Catch: Throwable -> L10
        r12.close();
        return r14;
    L15:
        th = move-exception;
        r13 = th;
        goto L17
    }

    public static List b(Context r27, FILE_MIME_TYPE r28) {
        long r3 = AppThemePrefrences.h(r27, "LASTOPENTIME");
        if (r28 != FILE_MIME_TYPE.f72816b) goto L6;
        FilenameFilter r4 = new ImageFileFilter();
    L9:
        ArrayList r5 = new ArrayList();
        Cursor r6 = r27.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_data"}, "media_type=0 AND title LIKE ?", new String[]{"%.nomedia%"}, null);
    L10:
        if (r6 == null) goto L36;
        if (r6.moveToNext() == false) goto L36;
        String r7 = r6.getString(r6.getColumnIndex("_data"));
        if (r7 == null) goto L10;
        File r8 = new File(r7);
        if (r8.exists() == false) goto L10;
        File r9 = r8.getParentFile();
        if (r9 == null) goto L10;
        if (r9.isDirectory() == false) goto L10;
        File[] r10 = r9.listFiles(r4);
        if (r10 == null) goto L10;
        if (r10.length <= 0) goto L10;
        int r11 = r10.length;
        int r12 = 0;
    L26:
        if (r12 >= r11) goto L10;
        File r13 = r10[r12];
        if (r13 == null) goto L35;
        if (r13.lastModified() <= r3) goto L33;
        String r14 = r27.getString(R.string.new_playlist);
    L34:
        MediaStoreData r15 = new MediaStoreData(0, r13.getPath(), r13.length(), null, r13.lastModified(), r13.lastModified(), 0, Utils.c(r13.lastModified()), r14);
        r15.setFindDuplicate(false);
        r5.add(r15);
        goto L35
    L33:
        r14 = "";
    L35:
        r12 = r12 + 1;
    L36:
        return r5;
    L6:
        if (r28 != FILE_MIME_TYPE.f72817c) goto L8;
        r4 = new AudioFileFilter();
        goto L9
    L8:
        r4 = new VideoFileFilter();
        goto L9
    }

    public static List c(Context r24) {
        LinkedList r3 = new LinkedList();
        DocumentFile r4 = null;
        DocumentFile r5 = DocumentFile.fromTreeUri(r24, Uri.parse(AppThemePrefrences.p(r24, "HIDER_URI", null)));     // Catch: Exception -> L6
        if (r5 == null) goto L8;
        r4 = r5.findFile("Photo Folder");     // Catch: Exception -> L6
    L8:
        if (r4 != null) goto L10;
    L22:
        Collections.sort(r3, new AnonymousClass1());     // Catch: Exception -> L6
        return r3;
    L10:
        if (r4.exists() == false) goto L22;
        DocumentFile[] r6 = r4.listFiles();     // Catch: Exception -> L6
        if (r6 != null) goto L14;
        return r3;
    L14:
        int r7 = r6.length;     // Catch: Exception -> L6
        int r8 = 0;
    L15:
        if (r8 >= r7) goto L22;
        DocumentFile r9 = r6[r8];     // Catch: Exception -> L6
        if (r9 == null) goto L21;
        if (r9.isDirectory() == true) goto L21;
        MediaStoreData r10 = new MediaStoreData(0, r9.getUri().toString(), r9.length(), null, r9.lastModified(), r9.lastModified(), 0, Utils.c(r9.lastModified()), "", StorageUtils.newDecode(r9.getName()), d(r24, r9.getUri()));     // Catch: Exception -> L6
        r10.setFindDuplicate(false);     // Catch: Exception -> L6
        r3.add(r10);     // Catch: Exception -> L6
    L21:
        r8 = r8 + 1;     // Catch: Exception -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        Log.d("Exception", e.toString());
        MyLogsKt.a(e);
        return r3;
    }

    public static String d(Context r6, Uri r7) {
        Uri r3 = null;
        if (DocumentsContract.isDocumentUri(r6, r7) == false) goto L28;
        if ("com.android.externalstorage.documents".equals(r7.getAuthority()) == false) goto L11;
        String[] r8 = DocumentsContract.getDocumentId(r7).split(":");
        if ("primary".equalsIgnoreCase(r8[0]) == true) goto L9;
    L39:
        return null;
    L9:
        return Environment.getExternalStorageDirectory() + "/" + r8[1];
    L11:
        if ("com.android.providers.downloads.documents".equals(r7.getAuthority()) == false) goto L15;
        return a(r6, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(r7)).longValue()), null, null);
    L15:
        if ("com.android.providers.media.documents".equals(r7.getAuthority()) == false) goto L39;
        String[] r9 = DocumentsContract.getDocumentId(r7).split(":");
        String r4 = r9[0];
        if ("image".equals(r4) == false) goto L20;
        r3 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    L26:
        return a(r6, r3, "_id=?", new String[]{r9[1]});
    L20:
        if ("video".equals(r4) == false) goto L23;
        r3 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        goto L26
    L23:
        if ("audio".equals(r4) == false) goto L26;
        r3 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        goto L26
    L28:
        if (HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT.equalsIgnoreCase(r7.getScheme()) == false) goto L36;
        if ("com.google.android.apps.photos.content".equals(r7.getAuthority()) == false) goto L34;
        return r7.getLastPathSegment();
    L34:
        return a(r6, r7, null, null);
    L36:
        if ("file".equalsIgnoreCase(r7.getScheme()) == false) goto L39;
        return r7.getPath();
    }

    public static AlbumModel e(Context r13, long r14) {
        File r3 = StorageUtils.getStatusesStorageDir(r13);     // Catch: Exception -> L28
        if (r3.exists() == true) goto L6;
        return null;
    L6:
        if (r3.isDirectory() == false) goto L38;
        File[] r4 = r3.listFiles(new ImageFileFilter());     // Catch: Exception -> L28
        if (r4 != null) goto L10;
        return null;
    L10:
        if (r4.length <= 0) goto L40;
        AlbumModel r5 = new AlbumModel();     // Catch: Exception -> L28
        r5.k("");     // Catch: Exception -> L28
        r5.j(r13.getString(R.string.wp_saved_statuses));     // Catch: Exception -> L28
        r5.g(Long.valueOf(r4[0].lastModified()));     // Catch: Exception -> L28
        if (r14 > 0) goto L14;
    L16:
        r5.h(r4.length + "");     // Catch: Exception -> L28
        r5.l(r3.getAbsolutePath());     // Catch: Exception -> L28
        int r15 = r4.length;     // Catch: Exception -> L28
        boolean r16 = true;
        int r6 = 0;
        int r7 = 0;
        long r8 = 0;
    L17:
        if (r6 >= r15) goto L26;
        File r9 = r4[r6];     // Catch: Exception -> L28
        long r10 = r9.length();     // Catch: Exception -> L28
        if (r10 <= 0) goto L23;
        if (r16 == false) goto L23;
        r5.i(r9.getPath());     // Catch: Exception -> L28
        r16 = false;
    L23:
        if (r10 <= RemotConfigUtils.f75044b) goto L25;
        r8 = r8 + r9.length();     // Catch: Exception -> L28
        r7 = r7 + 1;     // Catch: Exception -> L28
    L25:
        r6 = r6 + 1;     // Catch: Exception -> L28
        goto L17
    L26:
        r5.f72772a = r8;     // Catch: Exception -> L28
        r5.f72773b = r7;     // Catch: Exception -> L28
        return r5;
    L14:
        if (r4[0].lastModified() <= r14) goto L16;
        r5.f72782k = "New";     // Catch: Exception -> L28
        goto L16
    L40:
        return null;
    L38:
        return null;
    L28:
        e = move-exception;
        Log.d("Error in Whats app", e.toString());
        return null;
    }

    public static List f(String r23, boolean r24, boolean r25) {
        File r3 = new File(r23);
        ArrayList r4 = new ArrayList();
    L7:
        e = move-exception;
        e.printStackTrace();
        MyLogsKt.a(e);
        return r4;
    L4:
        if (r3.exists() == false) goto L31;
        if (r24 == false) goto L9;
        File[] r5 = r3.listFiles();     // Catch: Exception -> L7
    L10:
        if (r5 == null) goto L29;
        int r6 = r5.length;     // Catch: Exception -> L7
        int r7 = 0;
    L12:
        if (r7 >= r6) goto L29;
        File r8 = r5[r7];     // Catch: Exception -> L7
        if (r8.getName().startsWith(".") == true) goto L27;
        if (r8.exists() == false) goto L27;
        String r9 = r8.getName();     // Catch: Exception -> L7
        if (r24 == false) goto L20;
        r9 = StorageUtils.newDecode(r9);     // Catch: Exception -> L7
    L20:
        String r21 = r9;
        long r14 = r8.lastModified();     // Catch: Exception -> L7
        long r11 = r8.length();     // Catch: Exception -> L7
        if (r25 == true) goto L23;
    L24:
        MediaStoreData r10 = new MediaStoreData(0, r8.getPath(), r11, null, r14, r14, 0, Utils.c(r14), "", r21, r8.getAbsolutePath());     // Catch: Exception -> L7
        r10.setFindDuplicate(false);     // Catch: Exception -> L7
        if (r8.isHidden() == true) goto L27;
        r4.add(r10);     // Catch: Exception -> L7
        goto L27
    L23:
        if (r11 > RemotConfigUtils.f75044b) goto L24;
    L27:
        r7 = r7 + 1;     // Catch: Exception -> L7
    L29:
        if (r23.contains(StorageUtils.getPublicDownloadedVideoStorageDir().getAbsolutePath()) == false) goto L31;
        Collections.reverse(r4);     // Catch: Exception -> L7
        goto L31
    L9:
        r5 = r3.listFiles(new ImageFileFilter());     // Catch: Exception -> L7
    L31:
        return r4;
    }

    public static AlbumModel g(long r9, String r11) {
        File r3 = new File(r11);     // Catch: Exception -> L24
        if (r3.exists() == false) goto L23;
        File[] r4 = r3.listFiles(new com.rocks.themelibrary.ImageFileFilter());     // Catch: Exception -> L24
        if (r4 == null) goto L23;
        if (r4.length <= 0) goto L23;
        AlbumModel r5 = new AlbumModel();     // Catch: Exception -> L24
        r5.k("");     // Catch: Exception -> L24
        r5.j(StorageUtils.DOT_STATUSES);     // Catch: Exception -> L24
        int r6 = 0;
        r5.g(Long.valueOf(r4[0].lastModified()));     // Catch: Exception -> L24
        if (r9 > 0) goto L12;
    L14:
        r5.h(r4.length + "");     // Catch: Exception -> L24
        r5.l(r11);     // Catch: Exception -> L24
    L16:
        if (r6 >= r4.length) goto L22;
        if (r4[r6].length() > 0) goto L19;
        r6 = r6 + 1;
        goto L16
    L19:
        r5.i(r4[r6].getPath());     // Catch: Exception -> L24
        return r5;
    L22:
        return r5;
    L12:
        if (r4[0].lastModified() <= r9) goto L14;
        r5.f72782k = "New";     // Catch: Exception -> L24
    L23:
        return null;
    }

    public static AlbumModel h(Context r10, long r11) {
        DocumentFile r12 = DocumentFile.fromTreeUri(r10, Uri.parse(AppThemePrefrences.p(r10, "WHATS_APP_URI", null)));     // Catch: Exception -> L36
        ArrayList r3 = new ArrayList();     // Catch: Exception -> L36
        if (r12 == null) goto L35;
        if (r12.exists() == false) goto L35;
        DocumentFile r13 = r12.findFile(StorageUtils.DOT_STATUSES);     // Catch: Exception -> L36
        if (r13 == null) goto L35;
        if (r13.exists() == false) goto L35;
        DocumentFile[] r14 = r13.listFiles();     // Catch: Exception -> L36
        if (r14 == null) goto L22;
        if (r14.length <= 0) goto L22;
        int r5 = r14.length;     // Catch: Exception -> L36
        int r6 = 0;
    L16:
        if (r6 >= r5) goto L22;
        DocumentFile r7 = r14[r6];     // Catch: Exception -> L36
        if (r7.getType().contains("image") == false) goto L20;
        r3.add(r7);     // Catch: Exception -> L36
    L20:
        r6 = r6 + 1;     // Catch: Exception -> L36
    L22:
        if (r3.size() <= 0) goto L35;
        AlbumModel r15 = new AlbumModel();     // Catch: Exception -> L36
        r15.k("");     // Catch: Exception -> L36
        r15.j(StorageUtils.DOT_STATUSES);     // Catch: Exception -> L36
        r15.g(Long.valueOf(((DocumentFile) r3.get(0)).lastModified()));     // Catch: Exception -> L36
        if (r11 > 0) goto L26;
    L28:
        r15.h(r3.size() + "");     // Catch: Exception -> L36
        r15.l(StorageUtils.NEW_STATUS_PATH);     // Catch: Exception -> L36
        Iterator r16 = r3.iterator();     // Catch: Exception -> L36
    L30:
        if (r16.hasNext() == false) goto L34;
        DocumentFile r17 = (DocumentFile) r16.next();     // Catch: Exception -> L36
        if (r17.length() <= 0) goto L30;
        r15.i(r17.getUri().toString());     // Catch: Exception -> L36
    L34:
        return r15;
    L26:
        if (((DocumentFile) r3.get(0)).lastModified() <= r11) goto L28;
        r15.f72782k = "New";     // Catch: Exception -> L36
    L35:
        return null;
    }

    public static List i(Context r24) {
        ArrayList r3 = new ArrayList();
        DocumentFile r4 = DocumentFile.fromTreeUri(r24, Uri.parse(AppThemePrefrences.p(r24, "WHATS_APP_URI", null)));     // Catch: Exception -> L23
        if (r4 != null) goto L6;
    L26:
        return r3;
    L6:
        if (r4.exists() == false) goto L26;
        DocumentFile r5 = r4.findFile(StorageUtils.DOT_STATUSES);     // Catch: Exception -> L23
        if (r5 == null) goto L26;
        if (r5.exists() == false) goto L26;
        DocumentFile[] r6 = r5.listFiles();     // Catch: Exception -> L23
        if (r6 == null) goto L26;
        if (r6.length <= 0) goto L26;
        int r7 = r6.length;     // Catch: Exception -> L23
        int r8 = 0;
    L16:
        if (r8 >= r7) goto L26;
        DocumentFile r9 = r6[r8];     // Catch: Exception -> L23
        if (r9 == null) goto L25;
        if (r9.getType().contains("image") == false) goto L25;
        MediaStoreData r10 = new MediaStoreData(0, r9.getUri().toString(), r9.length(), null, r9.lastModified(), r9.lastModified(), 0, Utils.c(r9.lastModified()), "", r9.getName(), d(r24, r9.getUri()));     // Catch: Exception -> L23
        r10.f72750k = r9.getName();     // Catch: Exception -> L23
        r10.setFindDuplicate(false);     // Catch: Exception -> L23
        r3.add(r10);     // Catch: Exception -> L23
    L25:
        r8 = r8 + 1;
    L23:
        e = move-exception;
        e.printStackTrace();
        MyLogsKt.a(e);
        return r3;
    }

    public static AlbumModel j(long r17) {
        String r3 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Telegram/Telegram Images";     // Catch: Exception -> L27
        File r4 = new File(r3);     // Catch: Exception -> L27
        if (r4.exists() == false) goto L26;
        File[] r5 = r4.listFiles(new com.rocks.themelibrary.ImageFileFilter());     // Catch: Exception -> L27
        if (r5 == null) goto L26;
        if (r5.length <= 0) goto L26;
        AlbumModel r6 = new AlbumModel();     // Catch: Exception -> L27
        r6.k("");     // Catch: Exception -> L27
        r6.j("Telegram Images");     // Catch: Exception -> L27
        r6.g(Long.valueOf(r5[0].lastModified()));     // Catch: Exception -> L27
        if (r17 > 0) goto L12;
    L14:
        r6.h(r5.length + "");     // Catch: Exception -> L27
        r6.l(r3);     // Catch: Exception -> L27
        int r7 = r5.length;     // Catch: Exception -> L27
        boolean r8 = true;
        int r9 = 0;
        int r11 = 0;
        long r10 = 0;
    L15:
        if (r9 >= r7) goto L24;
        File r12 = r5[r9];     // Catch: Exception -> L27
        long r13 = r12.length();     // Catch: Exception -> L27
        if (r13 <= 0) goto L21;
        if (r8 == false) goto L21;
        r6.i(r12.getPath());     // Catch: Exception -> L27
        r8 = false;
    L21:
        if (r13 <= RemotConfigUtils.f75044b) goto L23;
        r11 = r11 + 1;     // Catch: Exception -> L27
        r10 = r10 + r13;     // Catch: Exception -> L27
    L23:
        r9 = r9 + 1;     // Catch: Exception -> L27
        goto L15
    L24:
        r6.f72772a = r10;     // Catch: Exception -> L27
        r6.f72773b = r11;     // Catch: Exception -> L27
        return r6;
    L12:
        if (r5[0].lastModified() <= r17) goto L14;
        r6.f72782k = "New";     // Catch: Exception -> L27
    L26:
        return null;
    }
}
