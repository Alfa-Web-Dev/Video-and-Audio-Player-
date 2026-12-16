package com.rocks.themelibrary.dbstorage;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes6.dex */
public class StorageUtils {
    public static final String BUSINESS_WP_PATH = null;
    public static final String BUSINESS_WP_PATH_NEW = null;
    public static final String DIRECTORY_NAME = "private_videos";
    public static final String DIRECTORY_STATUSES = "statuses_videos";
    public static final String DOT_STATUSES = ".Statuses";
    public static final String NEW_STATUS_PATH = null;
    public static final String PRIVATE_DIR = "ROCKSHIDER";
    public static final String PUBLIC_DIRECTORY_DOWNLODED = "RocksDownloads";
    public static final String PUBLIC_DIRECTORY_FB_DOWNLODED = "RocksFBDownloads";
    public static final String PUBLIC_DIRECTORY_NAME = "Public videos";
    public static final String PUBLIC_DIRECTORY_ROCKS_HIDERBACKUP = "RocksPlayer";
    public static final String PUBLIC_DIRECTORY_TRASH = "Recycle Files";
    public static final String STATUS_PATH = null;
    public static final String SUBTITLE_DIRECTORY = "subtitles";
    public static final String TELEGRAM_IMAGE_PATH = null;
    public static final String TELEGRAM_VIDEO_PATH = null;
    public static final int offset = 17;
    static String statusStoragePath;

    static {
        STATUS_PATH = Environment.getExternalStorageDirectory().getAbsolutePath() + "/WhatsApp/Media/.Statuses";
        NEW_STATUS_PATH = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/media/com.whatsapp/WhatsApp/Media/.Statuses";
        TELEGRAM_VIDEO_PATH = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Telegram/Telegram Video";
        TELEGRAM_IMAGE_PATH = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Telegram/Telegram Images";
        BUSINESS_WP_PATH = Environment.getExternalStorageDirectory().getAbsolutePath() + "/WhatsApp Business/Media/.Statuses";
        BUSINESS_WP_PATH_NEW = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/media/com.whatsapp.w4b/WhatsApp Business/Media/.Statuses";
    }

    public StorageUtils() {
    }

    public static File changeExtension(File r3, String r4) {
        return new File(r3.getParent() + "/" + r3.getName().substring(0, r3.getName().lastIndexOf(46)) + r4);
    }

    public static boolean checkFileHasExtension(String r3) {
        if (TextUtils.isEmpty(r3.substring(r3.lastIndexOf("."))) == false) goto L7;
        return false;
    L7:
        return true;
    }

    private static void closeSilently(Closeable r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    public static boolean copy(String r10, String r11) {
        File r12 = getFile(r10);
        if (r12.isFile() == true) goto L5;
        return false;
    L5:
        FileInputStream r3 = null;
        FileInputStream r4 = new FileInputStream(r12);     // Catch: Throwable -> L21 Exception -> L23
    L38:
        FileOutputStream r13 = new FileOutputStream(new File(r11));     // Catch: Throwable -> L17 Exception -> L19
        FileChannel r5 = r4.getChannel();     // Catch: Throwable -> L11 Exception -> L14
        r5.transferTo(0, r5.size(), r13.getChannel());     // Catch: Throwable -> L11 Exception -> L14
        closeSilently(r4);
        closeSilently(r13);
        return true;
    L14:
        e = move-exception;
        Exception r14 = e;
    L16:
        r3 = r4;
    L32:
        Log.e("Copy file", "Failed copy", r14);     // Catch: Throwable -> L28
        closeSilently(r3);
        closeSilently(r13);
        return false;
    L28:
        th = move-exception;
        Throwable r15 = th;
    L30:
        closeSilently(r3);
        closeSilently(r13);
        throw r15;
    L11:
        th = move-exception;
        r15 = th;
    L13:
        r3 = r4;
        goto L30
    L19:
        e = move-exception;
        r14 = e;
        r13 = null;
    L17:
        th = move-exception;
        r15 = th;
        r13 = null;
    L23:
        e = move-exception;
        r14 = e;
        r13 = null;
    L21:
        th = move-exception;
        r15 = th;
        r13 = null;
        goto L30
    }

    public static String decode(String r3, int r4) {
        return encode(r3, 26 - r4);
    }

    public static String encode(String r5, int r6) {
        int r7 = (r6 % 26) + 26;
        StringBuilder r3 = new StringBuilder();
        char[] r8 = r5.toCharArray();
        int r4 = r8.length;
        int r9 = 0;
    L3:
        if (r9 >= r4) goto L13;
        char r10 = r8[r9];
        if (Character.isLetter(r10) == true) goto L7;
        r3.append(r10);
    L11:
        r9 = r9 + 1;
        goto L3
    L7:
        if (Character.isUpperCase(r10) == false) goto L9;
        r3.append((char) ((((r10 - 'A') + r7) % 26) + 65));
        goto L11
    L9:
        r3.append((char) ((((r10 - 'a') + r7) % 26) + 97));
        goto L11
    L13:
        return r3.toString();
    }

    public static File getDeprecatedPrivateAlbumStorageDir(Context r3) {
        File r4 = new File(r3.getExternalFilesDir(Environment.DIRECTORY_MOVIES), DIRECTORY_NAME);
        if (r4.mkdirs() == true) goto L5;
        Log.e("@STORAGE", "Directory not created");
    L5:
        return r4;
    }

    public static File getFile(String r3) {
        return new File(r3);
    }

    public static String getFileExtension(String r3) {
        return r3.substring(r3.lastIndexOf("."));
    L4:
        return ".mp4";
    }

    public static String getFileNameFromPath(String r3) {
        return r3.substring(r3.lastIndexOf("/") + 1);
    L5:
        return "video_file" + System.currentTimeMillis();
    }

    public static File getPrivateMusicStorageDir(Context r3) {
        File r4 = new File(Environment.getExternalStorageDirectory() + File.separator + PRIVATE_DIR + "/Music/.PrivateData");
        if (r4.exists() == true) goto L5;
        r4.mkdirs();
    L5:
        File r5 = new File(r4, ".nomedia");
        if (r5.exists() == false) goto L13;
    L11:
        return r4;
    L13:
        r5.createNewFile();     // Catch: IOException -> L9 Exception -> L12
        return r4;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    public static File getPrivateMusicStorageDirR() {
        File r3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath() + "/Music Folder");
        if (r3.exists() == true) goto L5;
        r3.mkdirs();
    L5:
        return r3;
    }

    public static File getPrivatePhotoStorageDir(Context r3) {
        File r4 = new File(Environment.getExternalStorageDirectory() + File.separator + PRIVATE_DIR + "/Photo/.PrivateData");
        if (r4.exists() == true) goto L5;
        r4.mkdirs();
    L5:
        File r5 = new File(r4, ".nomedia");
        if (r5.exists() == false) goto L13;
    L11:
        return r4;
    L13:
        r5.createNewFile();     // Catch: IOException -> L9 Exception -> L12
        return r4;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    public static File getPrivatePhotoStorageDirR() {
        File r3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath() + "/Photo Folder");
        if (r3.exists() == true) goto L5;
        r3.mkdirs();
    L5:
        return r3;
    }

    public static File getPrivateVideoStorageDir(Context r3) {
        File r4 = new File(Environment.getExternalStorageDirectory() + File.separator + PRIVATE_DIR + "/.PrivateData");
        if (r4.exists() == true) goto L5;
        r4.mkdirs();
    L5:
        File r5 = new File(r4, ".nomedia");
        if (r5.exists() == false) goto L13;
    L11:
        return r4;
    L13:
        r5.createNewFile();     // Catch: IOException -> L9 Exception -> L12
        return r4;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    public static File getPrivateVideoStorageDirR() {
        File r3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath() + "/Video Folder");
        if (r3.exists() == true) goto L5;
        r3.mkdirs();
    L5:
        return r3;
    }

    public static File getPublicDownloadedVideoStorageDir() {
        File r3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), PUBLIC_DIRECTORY_DOWNLODED);
        if (r3.mkdirs() == true) goto L5;
        Log.e("@STORAGE", "Directory not created");
    L5:
        return r3;
    }

    public static String getPublicFBDownloadedVideoStorageDir() {
        StringBuilder r3 = new StringBuilder();
        r3.append(Environment.getExternalStorageDirectory());
        String r4 = File.separator;
        r3.append(r4);
        r3.append(PUBLIC_DIRECTORY_FB_DOWNLODED);
        r3.append(r4);
        String r5 = r3.toString();
        if (new File(r5).exists() == true) goto L5;
        new File(r5).mkdir();
    L5:
        return r5;
    }

    public static File getPublicHiddenAlbumStorageDir(Context r3) {
        File r4 = new File(Environment.getExternalStorageDirectory() + File.separator + PUBLIC_DIRECTORY_NAME + "/.PrivateData");
        if (r4.exists() == true) goto L5;
        r4.mkdirs();
    L5:
        return r4;
    }

    public static File getPublicMusicStorageDirR() {
        File r3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) + File.separator + PUBLIC_DIRECTORY_ROCKS_HIDERBACKUP);
        if (r3.mkdirs() == true) goto L5;
        Log.e("@STORAGE", "Directory not created");
    L5:
        return r3;
    }

    public static File getPublicPhotoStorageDirR() {
        File r3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + File.separator + PUBLIC_DIRECTORY_ROCKS_HIDERBACKUP);
        if (r3.mkdirs() == true) goto L5;
        Log.e("@STORAGE", "Directory not created");
    L5:
        return r3;
    }

    public static File getPublicVideoStorageDir() {
        File r3 = new File(Environment.getExternalStorageDirectory() + File.separator + PUBLIC_DIRECTORY_ROCKS_HIDERBACKUP);
        if (r3.mkdirs() == true) goto L5;
        Log.e("@STORAGE", "Directory not created");
    L5:
        return r3;
    }

    public static File getPublicVideoStorageDirR() {
        File r3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) + File.separator + PUBLIC_DIRECTORY_ROCKS_HIDERBACKUP);
        if (r3.mkdirs() == true) goto L5;
        Log.e("@STORAGE", "Directory not created");
    L5:
        return r3;
    }

    public static File getStatusesStorageDir(Context r5) {
        if (TextUtils.isEmpty(statusStoragePath) == false) goto L9;
        if (r5 == null) goto L9;
        File r3 = r5.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        if (r3 == null) goto L9;
        statusStoragePath = r3.getAbsolutePath();
    L9:
        if (TextUtils.isEmpty(statusStoragePath) == true) goto L14;
        File r6 = new File(new File(statusStoragePath), DIRECTORY_STATUSES);
        if (r6.mkdirs() == true) goto L13;
        Log.e("@STORAGE", "Directory not created");
    L13:
        return r6;
    L14:
        File r4 = new File(r5.getExternalFilesDir(Environment.DIRECTORY_MOVIES), DIRECTORY_STATUSES);
        if (r4.mkdirs() == true) goto L17;
        Log.e("@STORAGE", "Directory not created");
    L17:
        return r4;
    }

    public static String getSubtitleStorageDir(Context r3) {
        File r4 = new File(r3.getExternalFilesDir(Environment.DIRECTORY_MOVIES), SUBTITLE_DIRECTORY);     // Catch: Exception -> L7
        if (r4.mkdirs() == true) goto L5;
        Log.e("@STORAGE", "Directory not created");     // Catch: Exception -> L7
    L5:
        return r4.getAbsolutePath();
    L7:
        return "";
    }

    public static String getTrashMusicPath(Context r3) {
        File r4 = new File(r3.getExternalFilesDir(null).toString() + "/Trash/Music");     // Catch: Exception -> L8
        if (r4.exists() == true) goto L6;
        r4.mkdirs();     // Catch: Exception -> L8
    L6:
        return r4.getPath();
    L8:
        return null;
    }

    public static String getTrashPhotoPath(Context r3) {
        File r4 = new File(r3.getExternalFilesDir(null).toString() + "/Trash/Photo");     // Catch: Exception -> L8
        if (r4.exists() == true) goto L6;
        r4.mkdirs();     // Catch: Exception -> L8
    L6:
        return r4.getPath();
    L8:
        return null;
    }

    public static String getTrashPublicPath() {
        File r3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + File.separator + PUBLIC_DIRECTORY_TRASH);     // Catch: Exception -> L7
        if (r3.exists() == true) goto L5;
        r3.mkdirs();     // Catch: Exception -> L7
    L5:
        return r3.getPath();
    L7:
        return null;
    }

    public static String getTrashVideoPath(Context r3) {
        File r4 = new File(r3.getExternalFilesDir(null).toString() + "/Trash/Video");     // Catch: Exception -> L8
        if (r4.exists() == true) goto L6;
        r4.mkdirs();     // Catch: Exception -> L8
    L6:
        return r4.getPath();
    L8:
        return null;
    }

    public static boolean move(String r3, String r4) {
        Log.d("StorageUtils", "Trying to move file from " + r3 + " to " + r4);
        if (rename(r3, r4) == false) goto L6;
        return true;
    L6:
        return false;
    }

    public static String newDecode(String r3) {
        return r3.replace(".rocks", "");
    }

    public static String newEncode(String r3) {
        return r3 + ".rocks";
    }

    public static boolean rename(String r3, String r4) {
        return getFile(r3).renameTo(new File(r4));
    L4:
        return false;
    }

    public static void scanMediaFile(Context r3, String r4) {
        new MediaScanner(r3).scan(r4);     // Catch: Exception -> L4
        return;
    }

    public static String stripExtension(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = r3.lastIndexOf(".");
        if (r4 != (-1)) goto L9;
        return r3;
    L9:
        return r3.substring(0, r4);
    }

    public boolean rename(File r3, File r4) {
        if (r3.getParentFile().exists() == true) goto L5;
        return false;
    L5:
        if (r3.exists() == true) goto L7;
        return false;
    L7:
        if (r3.renameTo(r4) == false) goto L13;
        return true;
    L13:
        return false;
    }
}
