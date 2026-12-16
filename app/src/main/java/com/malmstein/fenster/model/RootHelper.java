package com.malmstein.fenster.model;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.documentfile.provider.DocumentFile;
import com.malmstein.fenster.activity.MyApplication;
import com.malmstein.fenster.helper.ExoPlayerBookmarkDataHolder;
import com.malmstein.fenster.videodata.VideoFileFilter;
import com.malmstein.fenster.videodata.VideoFileFilter2;
import com.rocks.themelibrary.AppThemePrefrences;
import com.rocks.themelibrary.ConstantFileFilters;
import com.rocks.themelibrary.MyLogsKt;
import com.rocks.themelibrary.R;
import com.rocks.themelibrary.WatchedVideoUtils;
import com.rocks.themelibrary.dbstorage.StorageUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import es.dmoral.toasty.Toasty;
import java.io.File;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RootHelper {
    public static final String[] VIDEO_PROJECTION = null;

    static {
        VIDEO_PROJECTION = new String[]{"_id", "_display_name", "_data", "datetaken", "_size"};
    }

    public RootHelper() {
    }

    private static boolean checkFileisVideo(File r6) {
        String[] r3 = ConstantFileFilters.f74327a;
        int r4 = 0;
    L4:
        if (r4 >= r3.length) goto L10;
        if (r6.getName().endsWith("." + r3[r4]) == true) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    public static String convertIntoDate(long r4, String r6, String r7, Calendar r8) {
        Calendar r3 = Calendar.getInstance();     // Catch: Exception -> L22
        r3.setTimeInMillis(r4);     // Catch: Exception -> L22
        if (r8.get(5) != r3.get(5)) goto L10;
        if (r8.get(2) != r3.get(2)) goto L10;
        if (r8.get(1) != r3.get(1)) goto L10;
        return r6;
    L10:
        if ((r8.get(5) - r3.get(5)) != 1) goto L17;
        if (r8.get(2) != r3.get(2)) goto L17;
        if (r8.get(1) != r3.get(1)) goto L17;
        return r7;
    L17:
        if (r8.get(1) != r3.get(1)) goto L21;
        return DateFormat.format("EEEE, dd MMM", r3).toString();
    L21:
        return DateFormat.format("EEEE, dd MMM yyyy", r3).toString();
    L22:
        return "";
    }

    public static String[] getBlackList() {
        return new String[]{"/Android/data/", "/Android/media/", "/Alarms/", "/Ringtones/", "/Notifications/", "/alarms/", "/ringtones/", "/notifications/", "/audio/Alarms/", "/audio/Ringtones/", "/audio/Notifications/", "/audio/alarms/", "/audio/ringtones/", "/audio/notifications/", "/WhatsApp/Media/WhatsApp Animated Gifs/"};
    }

    public static ArrayList<CommonFile> getCommonFileDuplicate(ArrayList<CommonFile> r5) {
        LinkedHashMap r3 = new LinkedHashMap();
        ArrayList<CommonFile> r4 = new ArrayList();
        Iterator<CommonFile> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        CommonFile r7 = r6.next();
        if (r3.containsKey(Integer.valueOf(r7.hashCode())) == true) goto L7;
        r3.put(Integer.valueOf(r7.hashCode()), r7);
        goto L4
    L7:
        ((CommonFile) r3.get(Integer.valueOf(r7.hashCode()))).increment();
        goto L4
    L9:
        Iterator r8 = r3.keySet().iterator();
    L11:
        if (r8.hasNext() == false) goto L15;
        Integer r9 = (Integer) r8.next();
        if (((CommonFile) r3.get(r9)).getCount() <= 1) goto L11;
        r4.add((CommonFile) r3.get(r9));
        goto L11
    L15:
        return r4;
    }

    public static String getDataColumn(Context r8, Uri r9, String r10, String[] r11) {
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

    public static File[] getDefaultFolders() {
        return new File[]{Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PODCASTS), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM)};
    }

    public static List<VideoFileInfo> getDuplicate(List<VideoFileInfo> r5) {
        LinkedHashMap r3 = new LinkedHashMap();
        ArrayList r4 = new ArrayList();
        Iterator<VideoFileInfo> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        VideoFileInfo r7 = r6.next();
        if (r3.containsKey(Integer.valueOf(r7.hashCode())) == true) goto L7;
        r3.put(Integer.valueOf(r7.hashCode()), r7);
        goto L4
    L7:
        ((VideoFileInfo) r3.get(Integer.valueOf(r7.hashCode()))).increment();
        goto L4
    L9:
        Iterator r8 = r3.keySet().iterator();
    L11:
        if (r8.hasNext() == false) goto L15;
        Integer r9 = (Integer) r8.next();
        if (((VideoFileInfo) r3.get(r9)).getCount() <= 1) goto L11;
        r4.add((VideoFileInfo) r3.get(r9));
        goto L11
    L15:
        return r4;
    }

    public static ArrayList<VideoFileInfo> getHidenVideoFileIfExistWithVideo(Context r16, boolean r17, boolean r18, String r19, String r20) {
        ArrayList<VideoFileInfo> r3 = new ArrayList();
        String r4 = "_data";
        Cursor r5 = r16.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_data"}, "media_type=0 AND title LIKE ?", new String[]{"%.nomedia%"}, null);
        if (r17 == false) goto L5;
        HashMap r6 = ExoPlayerBookmarkDataHolder.h();
    L6:
        Calendar r7 = Calendar.getInstance();
    L7:
        if (r5 == null) goto L38;
        if (r5.moveToNext() == false) goto L38;
        String r8 = r5.getString(r5.getColumnIndex(r4));
        if (r8 == null) goto L37;
        File r9 = new File(r8);
        if (r9.exists() == false) goto L37;
        File r10 = r9.getParentFile();
        if (r10.isDirectory() == false) goto L37;
        File[] r11 = r10.listFiles(new VideoFileFilter());
        if (r11 == null) goto L37;
        if (r11.length <= 0) goto L37;
        int r12 = r11.length;
        int r13 = 0;
    L21:
        if (r13 >= r12) goto L37;
        File r14 = r11[r13];
        long r15 = r14.length();
        if (r14.exists() == true) goto L25;
    L35:
        r4 = r4;
        r5 = r5;
    L36:
        r13 = r13 + 1;
        r4 = r4;
        r5 = r5;
        goto L21
    L25:
        if (r15 <= 0) goto L35;
        VideoFileInfo r110 = new VideoFileInfo();
        r110.file_name = r14.getName();
        r110.file_path = r14.getPath();
        Log.d("hidden_tag", "getHidenVideoFileIfExistWithVideo: " + r110.file_path);
        r110.createdTime = r14.lastModified();
        r110.isDirectory = r14.isDirectory();
        r110.recentTag = convertIntoDate(r110.createdTime, r19, r20, r7);
        r110.setFindDuplicate(false);
        if (r18 == false) goto L29;
        r110.setFileInfo(FileSpecUtils.getInfo(r14, 1));
    L30:
        r110.increment();
        if (r17 == false) goto L34;
        if (r6 == null) goto L34;
        r110.lastPlayedDuration = (Long) r6.get(r110.file_name);
    L34:
        r3.add(r110);
        goto L36
    L29:
        r110.setFileInfo(FileSpecUtils.getInfo(r15, 0, 1));
    L37:
        r4 = r4;
        r5 = r5;
    L38:
        return r3;
    L5:
        r6 = null;
        goto L6
    }

    public static ArrayList<VideoFolderinfo> getHidenVideoFolderIfExistWithVideo(Context r9) {
        ArrayList<VideoFolderinfo> r3 = new ArrayList();
        Cursor r4 = r9.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_data"}, "media_type=0 AND title LIKE ?", new String[]{"%.nomedia%"}, null);
    L3:
        if (r4 == null) goto L17;
        if (r4.moveToNext() == false) goto L17;
        String r5 = r4.getString(r4.getColumnIndex("_data"));
        if (r5 == null) goto L3;
        File r6 = new File(r5);
        if (r6.exists() == false) goto L3;
        File r7 = r6.getParentFile();
        if (r7.isDirectory() == false) goto L3;
        File[] r8 = r7.listFiles(new VideoFileFilter());
        if (r8 == null) goto L3;
        if (r8.length <= 0) goto L3;
        VideoFolderinfo r10 = new VideoFolderinfo();
        r10.fileCount = "" + r8.length;
        r10.folderPath = r7.getAbsolutePath();
        r10.fileSize = r7.length();
        r10.folderName = r7.getName();
        r10.last_modified = r7.lastModified();
        r3.add(r10);
    L17:
        return r3;
    }

    @RequiresApi(api = 19)
    public static List<VideoFileInfo> getHiderVideosUsingDocument(Context r18, int r19, boolean r20, boolean r21, String r22, String r23) {
        ArrayList r3 = new ArrayList();
        Calendar r4 = Calendar.getInstance();
        long r5 = AppThemePrefrences.E();
        HashMap r6 = null;
        DocumentFile r7 = DocumentFile.fromTreeUri(r18, Uri.parse(AppThemePrefrences.p(r18, "HIDER_URI", null))).findFile("Video Folder");     // Catch: Exception -> L6
        if (r21 == false) goto L8;
        r6 = ExoPlayerBookmarkDataHolder.h();     // Catch: Exception -> L6
    L8:
        if (r7 != null) goto L10;
    L39:
        return r3;
    L10:
        if (r7.exists() == false) goto L39;
        DocumentFile[] r8 = r7.listFiles();     // Catch: Exception -> L6
        if (r8 == null) goto L39;
        int r9 = r8.length;     // Catch: Exception -> L6
        int r10 = 0;
    L15:
        if (r10 >= r9) goto L38;
        DocumentFile r11 = r8[r10];     // Catch: Exception -> L6
        if (r11 != null) goto L19;
    L36:
        Calendar r12 = r4;
        long r16 = r5;
    L37:
        r10 = r10 + 1;     // Catch: Exception -> L6
        r9 = r9;
        r4 = r12;
        r5 = r16;
        goto L15
    L19:
        if (r11.isDirectory() == true) goto L36;
        VideoFileInfo r13 = new VideoFileInfo();     // Catch: Exception -> L6
        r13.file_name = r11.getName();     // Catch: Exception -> L6
        r13.file_path = getPathFromUri(r18, r11.getUri());     // Catch: Exception -> L6
        r13.fileLocation = r18.getString(R.string.private_video);     // Catch: Exception -> L6
        r13.uri = r11.getUri();     // Catch: Exception -> L6
        r13.file_name = StorageUtils.newDecode(r13.file_name);     // Catch: Exception -> L6
        r13.createdTime = r11.lastModified();     // Catch: Exception -> L6
        r13.isDirectory = r11.isDirectory();     // Catch: Exception -> L6
        r13.recentTag = convertIntoDate(r13.createdTime, r22, r23, r4);     // Catch: Exception -> L6
        if (r5 <= 0) goto L30;
        Object r14 = WatchedVideoUtils.f75256a.a(r18).get(Long.valueOf(r13.file_path.hashCode()));     // Catch: Exception -> L6
        r12 = r4;
        r16 = r5;
        if (r13.createdTime <= r16) goto L31;
        if (r14 != null) goto L26;
    L29:
        r13.newTag = r18.getString(R.string.new_playlist);     // Catch: Exception -> L6
        goto L31
    L26:
        if (((Boolean) r14).booleanValue() == false) goto L29;
    L31:
        r13.setFindDuplicate(r20);     // Catch: Exception -> L6
        r13.setFileInfo(FileSpecUtils.getInfo(r11.length(), 0, r19));     // Catch: Exception -> L6
        r13.increment();     // Catch: Exception -> L6
        if (r21 == false) goto L35;
        if (r6 == null) goto L35;
        r13.lastPlayedDuration = (Long) r6.get(r13.file_name);     // Catch: Exception -> L6
    L35:
        r3.add(r13);     // Catch: Exception -> L6
        goto L37
    L30:
        r12 = r4;
        r16 = r5;
        goto L31
    L38:
        Collections.sort(r3, new AnonymousClass1());     // Catch: Exception -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        Log.d("Exception", e.toString());
        MyLogsKt.a(e);
        return r3;
    }

    public static String getPathFromUri(Context r6, Uri r7) {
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
        return getDataColumn(r6, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(r7)).longValue()), null, null);
    L15:
        if ("com.android.providers.media.documents".equals(r7.getAuthority()) == false) goto L39;
        String[] r9 = DocumentsContract.getDocumentId(r7).split(":");
        String r4 = r9[0];
        if ("image".equals(r4) == false) goto L20;
        r3 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    L26:
        return getDataColumn(r6, r3, "_id=?", new String[]{r9[1]});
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
        return getDataColumn(r6, r7, null, null);
    L36:
        if ("file".equalsIgnoreCase(r7.getScheme()) == false) goto L39;
        return r7.getPath();
    }

    public static VideoFileInfo getVideoFileInfo(Uri r12) {
        Cursor r13 = MyApplication.d().getContentResolver().query(r12, VIDEO_PROJECTION, null, null, null);     // Catch: Exception -> L20
        if (r13 == null) goto L26;
        r13.moveToFirst();     // Catch: Exception -> L20
        int r3 = r13.getColumnIndexOrThrow("_id");     // Catch: Exception -> L20
        int r4 = r13.getColumnIndexOrThrow("_display_name");     // Catch: Exception -> L20
        int r5 = r13.getColumnIndexOrThrow("_data");     // Catch: Exception -> L20
        int r6 = r13.getColumnIndexOrThrow("datetaken");     // Catch: Exception -> L20
        int r7 = r13.getColumnIndexOrThrow("_size");     // Catch: Exception -> L20
        long r8 = r13.getLong(r6);     // Catch: Exception -> L16
        long r9 = r13.getLong(r7);     // Catch: Exception -> L16
        if (r9 <= 0) goto L27;
        VideoFileInfo r10 = new VideoFileInfo();     // Catch: Exception -> L16
        r10.row_ID = r13.getLong(r3);     // Catch: Exception -> L16
        r10.file_name = r13.getString(r4);     // Catch: Exception -> L16
        r10.file_path = r13.getString(r5);     // Catch: Exception -> L16
        r10.createdTime = new Date(r8).getTime();     // Catch: Exception -> L16
        r10.isDirectory = false;     // Catch: Exception -> L16
        r10.setFindDuplicate(false);     // Catch: Exception -> L16
        String r14 = r10.file_path;     // Catch: Exception -> L16
        if (r14 == null) goto L13;
        if (r14.equals("") == true) goto L13;
        r10.setFileInfo(FileSpecUtils.getInfo(r9, 0, 1));     // Catch: Exception -> L16
    L13:
        if (new File(r10.file_path).length() <= 0) goto L28;
        r10.increment();     // Catch: Exception -> L16
        return r10;
    L28:
        return null;
    L27:
        return null;
    L16:
        e = move-exception;
        MyLogsKt.a(new Throwable("Filed in file info", e));     // Catch: Exception -> L20
        return null;
    L26:
        return null;
    L20:
        Toasty.error(MyApplication.d(), MyApplication.d().getString(R.string.no_more_details_for_video_file)).show();
        return null;
    }

    public static List<VideoFileInfo> getVideoFilesFromFolder(Context r13, String r14) {
        File r3 = new File(r14);
        ArrayList r15 = new ArrayList();
        long r4 = AppThemePrefrences.E();
    L22:
        e = move-exception;
        e.printStackTrace();
        Log.d("Exception", e.toString());
        MyLogsKt.a(e);
        return r15;
    L4:
        if (r3.exists() == false) goto L29;
        File[] r5 = r3.listFiles(new VideoFileFilter());     // Catch: Exception -> L22
        if (r5 == null) goto L29;
        int r6 = r5.length;     // Catch: Exception -> L22
        int r7 = 0;
    L9:
        if (r7 >= r6) goto L29;
        File r8 = r5[r7];     // Catch: Exception -> L22
        if (r8 == null) goto L28;
        if (r8.getName().startsWith(".") == true) goto L28;
        VideoFileInfo r9 = new VideoFileInfo();     // Catch: Exception -> L22
        r9.file_name = r8.getName();     // Catch: Exception -> L22
        r9.file_path = r8.getPath();     // Catch: Exception -> L22
        r9.createdTime = r8.lastModified();     // Catch: Exception -> L22
        r9.isDirectory = r8.isDirectory();     // Catch: Exception -> L22
        if (r4 <= 0) goto L25;
        Object r10 = WatchedVideoUtils.f75256a.a(r13).get(Long.valueOf(r9.file_path.hashCode()));     // Catch: Exception -> L22
        if (r9.createdTime <= r4) goto L25;
        if (r10 != null) goto L20;
    L24:
        r9.newTag = r13.getString(R.string.new_playlist);     // Catch: Exception -> L22
        goto L25
    L20:
        if (((Boolean) r10).booleanValue() == false) goto L24;
    L25:
        r9.setFindDuplicate(false);     // Catch: Exception -> L22
        r9.setFileInfo(FileSpecUtils.getInfo(r8.length(), 0, 1));     // Catch: Exception -> L22
        r9.increment();     // Catch: Exception -> L22
        if (r8.isHidden() == true) goto L28;
        r15.add(r9);     // Catch: Exception -> L22
    L28:
        r7 = r7 + 1;
    L29:
        return r15;
    }

    public static List<VideoFileInfo> getVideoFilesList(Context r20, String r21, int r22, boolean r23, boolean r24, boolean r25, boolean r26, boolean r27, long r28, long r30, String r32, String r33, Calendar r34) {
        HashMap r3 = null;
        if (r21 != null) goto L5;
    L73:
        return null;
    L5:
        if ("".equals(r21.trim()) == true) goto L73;
        File r4 = new File(r21);
        ArrayList r15 = new ArrayList();
    L15:
        e = move-exception;
        e.printStackTrace();
        MyLogsKt.a(e);
    L72:
        return r15;
    L9:
        if (r4.exists() == false) goto L72;
        File[] r5 = r4.listFiles();     // Catch: Exception -> L15
        if (r5 == null) goto L72;
        if (r26 == false) goto L17;
        r3 = ExoPlayerBookmarkDataHolder.h();     // Catch: Exception -> L15
    L17:
        int r6 = r5.length;     // Catch: Exception -> L15
        int r7 = 0;
    L18:
        if (r7 >= r6) goto L72;
        File r8 = r5[r7];     // Catch: Exception -> L15
        if (r8 != null) goto L22;
    L41:
        File[] r16 = r5;
        HashMap r17 = r3;
        int r18 = r6;
        int r19 = r7;
        if (r8 != null) goto L44;
    L40:
        HashMap r9 = r17;
    L70:
        HashMap r10 = r9;
        r7 = r19 + 1;
        r3 = r10;
        r5 = r16;
        r6 = r18;
        goto L18
    L44:
        if (r8.getName().startsWith(".") == true) goto L40;
        if (checkFileisVideo(r8) == false) goto L40;
        VideoFileInfo r11 = new VideoFileInfo();     // Catch: Exception -> L15
        r11.file_name = r8.getName();     // Catch: Exception -> L15
        r11.file_path = r8.getPath();     // Catch: Exception -> L15
        r11.createdTime = r8.lastModified();     // Catch: Exception -> L15
        r11.fileLocation = r11.file_path;     // Catch: Exception -> L15
        r11.isDirectory = r8.isDirectory();     // Catch: Exception -> L15
        r11.recentTag = convertIntoDate(r11.createdTime, r32, r33, r34);     // Catch: Exception -> L15
        if (r30 <= 0) goto L55;
        Object r12 = WatchedVideoUtils.f75256a.a(r20).get(Long.valueOf(r11.file_path.hashCode()));     // Catch: Exception -> L15
        if (r11.createdTime <= r30) goto L55;
        if (r12 != null) goto L53;
    L54:
        r11.newTag = r20.getString(R.string.new_playlist);     // Catch: Exception -> L15
        goto L55
    L53:
        if (((Boolean) r12).booleanValue() == false) goto L54;
    L55:
        r11.setFindDuplicate(r25);     // Catch: Exception -> L15
        if (r25 == false) goto L58;
        r11.setFileInfo(FileSpecUtils.getInfo(r8, r22));     // Catch: Exception -> L15
    L59:
        r11.increment();     // Catch: Exception -> L15
        if (r8.isHidden() == false) goto L62;
        if (r24 == true) goto L62;
    L66:
        r9 = r17;
        if (r26 == false) goto L70;
        if (r9 == null) goto L70;
        r11.lastPlayedDuration = (Long) r9.get(r11.file_name);     // Catch: Exception -> L15
    L62:
        if (r27 == true) goto L64;
    L65:
        r15.add(r11);     // Catch: Exception -> L15
        goto L66
    L64:
        if (r28 >= r11.getFileInfo().size) goto L66;
    L58:
        r11.setFileInfo(FileSpecUtils.getInfo(r8.length(), 0, r22));     // Catch: Exception -> L15
        goto L59
    L22:
        if (r8.exists() == false) goto L41;
        if (r8.isDirectory() == false) goto L41;
        if (r8.isHidden() == true) goto L41;
        if (r23 == false) goto L41;
        if (r8.getAbsolutePath().lastIndexOf("/Android/data") == (-1)) goto L32;
    L30:
        r16 = r5;
        r18 = r6;
        r19 = r7;
        r9 = r3;
        goto L70
    L32:
        if (r8.getName().startsWith("com.") == true) goto L30;
        HashMap r13 = r3;
        r16 = r5;
        r18 = r6;
        r19 = r7;
        r17 = r13;
        r15.addAll(getVideoFilesList(r20, r8.getPath(), r22, r23, r24, r25, r26, r27, r28, r30, r32, r33, r34));     // Catch: Exception -> L15 StackOverflowError -> L74
    L39:
        r16 = r5;
        r18 = r6;
        r19 = r7;
        r17 = r13;
        goto L40
    }

    public static List<VideoFileInfo> getVideoFilesListFromFolder(Context r19, String r20, int r21, boolean r22, boolean r23, boolean r24, long r25, String r27, String r28, Calendar r29) {
        int r3 = 0;
        if (TextUtils.isEmpty(r20) == false) goto L5;
    L9:
        boolean r4 = false;
    L10:
        File r5 = new File(r20);
        ArrayList r6 = new ArrayList();
        long r7 = AppThemePrefrences.E();
        if (r23 == false) goto L13;
        HashMap r8 = ExoPlayerBookmarkDataHolder.h();
    L59:
    L18:
        e = move-exception;
        e.printStackTrace();
        MyLogsKt.a(e);
        return r6;
    L15:
        if (r5.exists() == false) goto L56;
        if (r4 == false) goto L20;
        File[] r9 = r5.listFiles();     // Catch: Exception -> L18
    L21:
        if (r9 == null) goto L56;
        int r10 = r9.length;     // Catch: Exception -> L18
    L24:
        if (r3 >= r10) goto L56;
        File r11 = r9[r3];     // Catch: Exception -> L18
        if (r11 == null) goto L54;
        VideoFileInfo r12 = new VideoFileInfo();     // Catch: Exception -> L18
        r12.file_name = r11.getName();     // Catch: Exception -> L18
        String r13 = r11.getPath();     // Catch: Exception -> L18
        r12.file_path = r13;     // Catch: Exception -> L18
        r12.fileLocation = r13;     // Catch: Exception -> L18
        if (r4 == false) goto L34;
        r12.file_name = StorageUtils.decode(r12.file_name, 17);     // Catch: Exception -> L18
        if (r19 == null) goto L32;
        String r14 = r19.getString(R.string.private_video);     // Catch: Exception -> L18
    L33:
        r12.fileLocation = r14;     // Catch: Exception -> L18
        goto L34
    L32:
        r14 = "Private Video";
    L34:
        r12.row_ID = getVideoRowId(r19, r11);     // Catch: Exception -> L18
        r12.createdTime = r11.lastModified();     // Catch: Exception -> L18
        r12.isDirectory = r11.isDirectory();     // Catch: Exception -> L18
        r12.recentTag = convertIntoDate(r12.createdTime, r27, r28, r29);     // Catch: Exception -> L18
        if (r7 <= 0) goto L44;
        boolean r18 = r4;
        int r26 = r3;
        Object r15 = WatchedVideoUtils.f75256a.a(r19).get(Long.valueOf(r12.file_path.hashCode()));     // Catch: Exception -> L18
        if (r12.createdTime <= r7) goto L45;
        if (r15 != null) goto L40;
    L43:
        r12.newTag = r19.getString(R.string.new_playlist);     // Catch: Exception -> L18
        goto L45
    L40:
        if (((Boolean) r15).booleanValue() == false) goto L43;
    L45:
        r12.setFindDuplicate(r22);     // Catch: Exception -> L18
        long r16 = r7;
        File[] r17 = r9;
        r12.fileInfo = FileSpecUtils.getInfo(r11.length(), 0, r21);     // Catch: Exception -> L18
        r12.increment();     // Catch: Exception -> L18
        if (r23 == false) goto L49;
        if (r8 == null) goto L49;
        r12.lastPlayedDuration = (Long) r8.get(r12.file_name);     // Catch: Exception -> L18
    L49:
        if (r24 == true) goto L51;
    L52:
        r6.add(r12);     // Catch: Exception -> L18
    L55:
        r3 = r26 + 1;
        r9 = r17;
        r7 = r16;
        r4 = r18;
        goto L24
    L51:
        if (r12.getFileInfo().size <= r25) goto L55;
    L44:
        r18 = r4;
        r26 = r3;
        goto L45
    L54:
        r18 = r4;
        r26 = r3;
        r16 = r7;
        r17 = r9;
        goto L55
    L20:
        r9 = r5.listFiles(new VideoFileFilter());     // Catch: Exception -> L18
    L56:
        return r6;
    L13:
        r8 = null;
        goto L59
    L5:
        if (r20.contains("HIDE") == false) goto L7;
    L8:
        r4 = true;
        goto L10
    L7:
        if (r20.contains("PhotoGallery/.PrivateData") == false) goto L9;
        goto L8
    }

    public static List<VideoFileInfo> getVideoFilesListFromFolderPath(Context r13, String r14) {
        File r3 = new File(r14);
        ArrayList r15 = new ArrayList();
        long r4 = AppThemePrefrences.E();     // Catch: Exception -> L22
        if (r3.exists() == false) goto L27;
        File[] r5 = r3.listFiles(new VideoFileFilter());     // Catch: Exception -> L22
        if (r5 == null) goto L27;
        int r6 = r5.length;     // Catch: Exception -> L22
        int r7 = 0;
    L9:
        if (r7 >= r6) goto L27;
        File r8 = r5[r7];     // Catch: Exception -> L22
        if (r8 == null) goto L26;
        if (r8.getName().startsWith(".") == true) goto L26;
        VideoFileInfo r9 = new VideoFileInfo();     // Catch: Exception -> L22
        r9.file_name = r8.getName();     // Catch: Exception -> L22
        String r10 = r8.getPath();     // Catch: Exception -> L22
        r9.file_path = r10;     // Catch: Exception -> L22
        r9.fileLocation = r10;     // Catch: Exception -> L22
        r9.createdTime = r8.lastModified();     // Catch: Exception -> L22
        r9.isDirectory = r8.isDirectory();     // Catch: Exception -> L22
        if (r4 <= 0) goto L25;
        Object r11 = WatchedVideoUtils.f75256a.a(r13).get(Long.valueOf(r9.file_path.hashCode()));     // Catch: Exception -> L22
        if (r9.createdTime <= r4) goto L25;
        if (r11 != null) goto L20;
    L24:
        r9.newTag = r13.getString(R.string.new_playlist);     // Catch: Exception -> L22
        goto L25
    L20:
        if (((Boolean) r11).booleanValue() == false) goto L24;
    L25:
        r9.setFindDuplicate(false);     // Catch: Exception -> L22
        r9.setFileInfo(FileSpecUtils.getInfo(r8.length(), 0, 0));     // Catch: Exception -> L22
        r9.increment();     // Catch: Exception -> L22
        r15.add(r9);     // Catch: Exception -> L22
    L26:
        r7 = r7 + 1;
    L27:
        return r15;
    L22:
        e = move-exception;
        e.printStackTrace();
        Log.d("Exception", e.toString());
        MyLogsKt.a(e);
        return r15;
    }

    public static List<String> getVideoFilesPathList(String r6, boolean r7) {
        File r3 = new File(r6);
        ArrayList r8 = new ArrayList();
    L19:
        e = move-exception;
        e.printStackTrace();
        return r8;
    L4:
        if (r3.exists() == false) goto L22;
        File[] r4 = r3.listFiles();     // Catch: Exception -> L19
        if (r4 == null) goto L22;
        int r5 = r4.length;     // Catch: Exception -> L19
        int r9 = 0;
    L9:
        if (r9 >= r5) goto L22;
        File r10 = r4[r9];     // Catch: Exception -> L19
        if (r10.getName().startsWith(".") == true) goto L21;
        if (checkFileisVideo(r10) == false) goto L21;
        if (r10.isHidden() == false) goto L17;
        if (r7 == false) goto L21;
    L17:
        r8.add(r10.getPath());     // Catch: Exception -> L19
    L21:
        r9 = r9 + 1;
    L22:
        return r8;
    }

    public static List<VideoFolderinfo> getVideoFoldersList(Context r9, String r10, long r11) {
        if (r10 != null) goto L4;
        return null;
    L4:
        if ("".equals(r10.trim()) == true) goto L59;
        File r3 = new File(r10);
        ArrayList r12 = new ArrayList();
    L35:
        e = move-exception;
        e.printStackTrace();
        MyLogsKt.a(e);
    L43:
        return r12;
    L8:
        if (r3.exists() == false) goto L43;
        File[] r4 = r3.listFiles();     // Catch: Exception -> L35
        if (r4 == null) goto L43;
        int r5 = r4.length;     // Catch: Exception -> L35
        int r6 = 0;
    L13:
        if (r6 >= r5) goto L43;
        File r7 = r4[r6];     // Catch: Exception -> L35
        if (r7 == null) goto L41;
        if (r7.isDirectory() == false) goto L41;
        if (r7.isHidden() == true) goto L41;
        Log.d("Folders", r7.getName());     // Catch: Exception -> L35
        if (r7.getAbsolutePath().lastIndexOf("/Android/data") != (-1)) goto L41;
        if (r7.getName().startsWith("com.") == true) goto L41;
        File[] r8 = r7.listFiles(new VideoFileFilter2());     // Catch: Exception -> L35
        if (r8 != null) goto L29;
    L47:
        if (r7.getPath() == null) goto L41;
        r12.addAll(getVideoFoldersList(r9, r7.getPath(), r11));     // Catch: Exception -> L35 StackOverflowError -> L46
        goto L41
    L29:
        if (r8.length <= 0) goto L47;
        VideoFolderinfo r13 = new VideoFolderinfo();     // Catch: Exception -> L35
        r13.fileCount = "" + r8.length;     // Catch: Exception -> L35
        r13.folderName = r7.getName();     // Catch: Exception -> L35
        r13.folderPath = r7.getPath();     // Catch: Exception -> L35
        r13.last_modified = r7.lastModified();     // Catch: Exception -> L35
        r13.fileSize = r7.length();     // Catch: Exception -> L35
        if (r11 > 0) goto L33;
    L37:
        r12.add(r13);     // Catch: Exception -> L35
        goto L47
    L33:
        if (r13.last_modified <= r11) goto L37;
        r13.newTag = r9.getString(R.string.new_playlist);     // Catch: Exception -> L35
    L41:
        r6 = r6 + 1;
        goto L13
    L59:
        return null;
    }

    public static long getVideoRowId(Context r9, File r10) {
        Cursor r11 = r9.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, "_data=? ", new String[]{r10.getAbsolutePath()}, null);     // Catch: Exception -> L11
        if (r11 == null) goto L10;
        if (r11.moveToFirst() == false) goto L10;
        int r12 = r11.getInt(r11.getColumnIndex("_id"));     // Catch: Exception -> L11
        r11.close();     // Catch: Exception -> L11
        return r12;
    L10:
        return 0;
    }

    @RequiresApi(api = 19)
    public static List<VideoFileInfo> getWhatsAppStatusUsingDocument(Context r18, int r19, boolean r20, boolean r21, boolean r22, long r23, String r25, String r26) {
        ArrayList r3 = new ArrayList();
        long r4 = AppThemePrefrences.E();
        if (r21 == false) goto L5;
        HashMap r5 = ExoPlayerBookmarkDataHolder.h();
    L6:
        Calendar r6 = Calendar.getInstance();
        String r7 = AppThemePrefrences.p(r18, "WHATS_APP_URI", null);     // Catch: Exception -> L34
        if (r7 == null) goto L49;
        DocumentFile r8 = DocumentFile.fromTreeUri(r18, Uri.parse(r7));     // Catch: Exception -> L34
        if (r8 == null) goto L49;
        if (r8.exists() == false) goto L49;
        DocumentFile r9 = r8.findFile(StorageUtils.DOT_STATUSES);     // Catch: Exception -> L34
        if (r9 == null) goto L49;
        if (r9.exists() == false) goto L49;
        DocumentFile[] r10 = r9.listFiles();     // Catch: Exception -> L34
        if (r10 == null) goto L49;
        int r11 = r10.length;     // Catch: Exception -> L34
        int r12 = 0;
    L21:
        if (r12 >= r11) goto L49;
        DocumentFile r13 = r10[r12];     // Catch: Exception -> L34
        if (r13 != null) goto L25;
    L47:
        long r16 = r4;
    L48:
        r12 = r12 + 1;
        r4 = r16;
        goto L21
    L25:
        if (r13.getType().contains("video") == false) goto L47;
        VideoFileInfo r14 = new VideoFileInfo();     // Catch: Exception -> L34
        r14.file_name = r13.getName();     // Catch: Exception -> L34
        String r15 = getPathFromUri(r18, r13.getUri());     // Catch: Exception -> L34
        r14.file_path = r15;     // Catch: Exception -> L34
        r14.fileLocation = r15;     // Catch: Exception -> L34
        r14.uri = r13.getUri();     // Catch: Exception -> L34
        r14.file_name = StorageUtils.newDecode(r14.file_name);     // Catch: Exception -> L34
        r14.fileLocation = r14.file_path.replace("/" + r14.file_name, "");     // Catch: Exception -> L34
        r14.createdTime = r13.lastModified();     // Catch: Exception -> L34
        r14.isDirectory = r13.isDirectory();     // Catch: Exception -> L34
        r14.recentTag = convertIntoDate(r14.createdTime, r25, r26, r6);     // Catch: Exception -> L34
        if (r4 <= 0) goto L37;
        Object r17 = WatchedVideoUtils.f75256a.a(r18).get(Long.valueOf(r14.file_path.hashCode()));     // Catch: Exception -> L34
        r16 = r4;
        if (r14.createdTime <= r16) goto L38;
        if (r17 != null) goto L32;
    L36:
        r14.newTag = r18.getString(R.string.new_playlist);     // Catch: Exception -> L34
        goto L38
    L32:
        if (((Boolean) r17).booleanValue() == false) goto L36;
    L38:
        r14.setFileInfo(FileSpecUtils.getInfo(r13.length(), 0, r19));     // Catch: Exception -> L34
        r14.increment();     // Catch: Exception -> L34
        if (r21 == false) goto L42;
        if (r5 == null) goto L42;
        r14.lastPlayedDuration = (Long) r5.get(r14.file_name);     // Catch: Exception -> L34
    L42:
        if (r22 == true) goto L44;
    L45:
        r3.add(r14);     // Catch: Exception -> L34
        goto L48
    L44:
        if (r14.getFileInfo().size <= r23) goto L48;
    L37:
        r16 = r4;
    L49:
        return r3;
    L34:
        e = move-exception;
        e.printStackTrace();
        Log.d("Exception", e.toString());
        MyLogsKt.a(e);
        return r3;
    L5:
        r5 = null;
        goto L6
    }

    public static boolean isVideoFile(String r3) {
        String r4 = URLConnection.guessContentTypeFromName(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.startsWith("video") == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static String parseFilePermission(File r3) {
        String r4 = "";
        if (r3.canRead() == false) goto L6;
        r4 = "r";
    L6:
        if (r3.canWrite() == false) goto L9;
        r4 = r4 + "w";
    L9:
        if (r3.canExecute() == true) goto L11;
        return r4;
    L11:
        return r4 + "x";
    }

    public static List<VideoFileInfo> traverseAllVideoFilesList(Context r16, String r17, boolean r18, boolean r19, boolean r20) {
        if (r17 != null) goto L5;
        return null;
    L5:
        if ("".equals(r17.trim()) == true) goto L63;
        File r5 = new File(r17);
        ArrayList r3 = new ArrayList();
        long r6 = AppThemePrefrences.E();
    L27:
        e = move-exception;
        e.printStackTrace();
        MyLogsKt.a(e);
        return r3;
    L9:
        if (r5.exists() == true) goto L11;
    L47:
        return r3;
    L11:
        if (r5.listFiles() == null) goto L47;
        File[] r7 = r5.listFiles();     // Catch: Exception -> L27
        int r8 = r7.length;     // Catch: Exception -> L27
        int r9 = 0;
    L14:
        if (r9 >= r8) goto L47;
        File r10 = r7[r9];     // Catch: Exception -> L27
        if (r10 != null) goto L18;
    L29:
        if (r10 == null) goto L46;
        if (r10.getName().startsWith(".") == true) goto L46;
        if (checkFileisVideo(r10) == false) goto L46;
        VideoFileInfo r11 = new VideoFileInfo();     // Catch: Exception -> L27
        r11.file_name = r10.getName();     // Catch: Exception -> L27
        r11.file_path = r10.getPath();     // Catch: Exception -> L27
        r11.createdTime = r10.lastModified();     // Catch: Exception -> L27
        r11.isDirectory = r10.isDirectory();     // Catch: Exception -> L27
        if (r6 <= 0) goto L42;
        Object r12 = WatchedVideoUtils.f75256a.a(r16).get(Long.valueOf(r11.file_path.hashCode()));     // Catch: Exception -> L27
        if (r11.createdTime <= r6) goto L42;
        if (r12 != null) goto L40;
    L41:
        r11.newTag = r16.getString(R.string.new_playlist);     // Catch: Exception -> L27
        goto L42
    L40:
        if (((Boolean) r12).booleanValue() == false) goto L41;
    L42:
        r11.setFindDuplicate(r20);     // Catch: Exception -> L27
        r11.setFileInfo(FileSpecUtils.getInfo(r10.length(), 0, 1));     // Catch: Exception -> L27
        r11.increment();     // Catch: Exception -> L27
        if (r10.isHidden() == false) goto L45;
        if (r19 == false) goto L46;
    L45:
        r3.add(r11);     // Catch: Exception -> L27
    L46:
        r9 = r9 + 1;
        goto L14
    L18:
        if (r10.isDirectory() == false) goto L29;
        if (r18 == 0) goto L29;
        int r13 = r10.getAbsolutePath().lastIndexOf("/Android/data");     // Catch: Exception -> L27
        Log.d("File path", r10.getAbsolutePath());     // Catch: Exception -> L27
        if (r13 != (-1)) goto L46;
        if (r10.getName().startsWith("com.") == true) goto L46;
        r3.addAll(traverseAllVideoFilesList(r16, r10.getPath(), r18, r19, r20));     // Catch: Exception -> L27
        goto L46
    L63:
        return null;
    }
}
