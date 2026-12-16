package com.unity3d.services.core.cache;

import android.content.Context;
import android.os.Environment;
import com.unity3d.services.core.log.DeviceLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class CacheDirectory {
    private static final String TEST_FILE_NAME = "UnityAdsTest.txt";
    private String _cacheDirName;
    private File _cacheDirectory;
    private boolean _initialized;
    private final boolean _preferExternalStorage;
    private CacheDirectoryType _type;

    public CacheDirectory(String r3) {
        this._initialized = false;
        this._cacheDirectory = null;
        this._type = null;
        this._cacheDirName = r3;
        this._preferExternalStorage = true;
    }

    private void createNoMediaFile(File r3) {
    L7:
        e = move-exception;
        DeviceLog.exception("Failed to create .nomedia file", e);
        return;
    L4:
        if (new File(r3, ".nomedia").createNewFile() == false) goto L9;
        DeviceLog.debug("Successfully created .nomedia file");     // Catch: Exception -> L7
        return;
    L9:
        DeviceLog.debug("Using existing .nomedia file");     // Catch: Exception -> L7
    }

    public File createCacheDirectory(File r3, String r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        File r5 = new File(r3, r4);
        r5.mkdirs();
        if (r5.isDirectory() == false) goto L8;
        return r5;
    L8:
        return null;
    }

    public synchronized File getCacheDirectory(Context r4) {
        monitor-enter(this);
        if (r4 != null) goto L42;
        monitor-exit(this);
        return null;
    L42:
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this._initialized == false) goto L15;
        File r5 = this._cacheDirectory;     // Catch: Throwable -> L12
        monitor-exit(this);
        return r5;
    L15:
        this._initialized = true;     // Catch: Throwable -> L12
        if (this._preferExternalStorage == true) goto L18;
    L30:
        File r6 = createCacheDirectory(r4.getNoBackupFilesDir(), this._cacheDirName);     // Catch: Throwable -> L12
        if (testCacheDirectory(r6) == false) goto L35;
        this._cacheDirectory = r6;     // Catch: Throwable -> L12
        this._type = CacheDirectoryType.INTERNAL;     // Catch: Throwable -> L12
        DeviceLog.debug("Unity Ads is using internal cache directory: " + r6.getAbsolutePath());     // Catch: Throwable -> L12
        File r7 = this._cacheDirectory;     // Catch: Throwable -> L12
        monitor-exit(this);
        return r7;
    L35:
        DeviceLog.error("Unity Ads failed to initialize cache directory");     // Catch: Throwable -> L12
        monitor-exit(this);
        return null;
    L18:
        if ("mounted".equals(Environment.getExternalStorageState()) == true) goto L40;
        DeviceLog.debug("External media not mounted");     // Catch: Throwable -> L12
        goto L30
    L40:
        File r3 = createCacheDirectory(r4.getExternalCacheDir(), this._cacheDirName);     // Catch: Throwable -> L12 Exception -> L25
    L21:
        if (testCacheDirectory(r3) == false) goto L30;
        createNoMediaFile(r3);     // Catch: Throwable -> L12
        this._cacheDirectory = r3;     // Catch: Throwable -> L12
        this._type = CacheDirectoryType.EXTERNAL;     // Catch: Throwable -> L12
        DeviceLog.debug("Unity Ads is using external cache directory: " + r3.getAbsolutePath());     // Catch: Throwable -> L12
        File r8 = this._cacheDirectory;     // Catch: Throwable -> L12
        monitor-exit(this);
        return r8;
    L25:
        e = move-exception;
        DeviceLog.exception("Creating external cache directory failed", e);     // Catch: Throwable -> L12
        return null;
    }

    public CacheDirectoryType getType() {
        return this._type;
    }

    public boolean testCacheDirectory(File r9) {
        if (r9 != null) goto L5;
    L39:
        return false;
    L5:
        if (r9.isDirectory() == false) goto L39;
        byte[] r3 = "test".getBytes("UTF-8");     // Catch: Exception -> L15
        int r4 = r3.length;     // Catch: Exception -> L15
        byte[] r5 = new byte[r4];     // Catch: Exception -> L15
        File r6 = new File(r9, TEST_FILE_NAME);     // Catch: Exception -> L15
        FileOutputStream r7 = new FileOutputStream(r6);     // Catch: Exception -> L15
        r7.write(r3);     // Catch: Throwable -> L32
        r7.flush();     // Catch: Throwable -> L32
        r7.close();     // Catch: Exception -> L15
        FileInputStream r8 = new FileInputStream(r6);     // Catch: Exception -> L15
        int r10 = r8.read(r5, 0, r4);     // Catch: Throwable -> L26
        r8.close();     // Catch: Exception -> L15
        if (r6.delete() == true) goto L17;
        DeviceLog.debug("Failed to delete testfile " + r6.getAbsoluteFile());     // Catch: Exception -> L15
        return false;
    L17:
        if (r10 == r4) goto L21;
        DeviceLog.debug("Read buffer size mismatch");     // Catch: Exception -> L15
        return false;
    L21:
        if (new String(r5, "UTF-8").equals("test") == false) goto L24;
        return true;
    L24:
        DeviceLog.debug("Read buffer content mismatch");     // Catch: Exception -> L15
        return false;
    L26:
        th = move-exception;
        r8.close();     // Catch: Throwable -> L29
    L31:
        throw th;     // Catch: Exception -> L15
    L29:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Exception -> L15
        goto L31
    L32:
        th = move-exception;
        r7.close();     // Catch: Throwable -> L35
    L37:
        throw th;     // Catch: Exception -> L15
    L35:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        DeviceLog.debug("Unity Ads exception while testing cache directory " + r9.getAbsolutePath() + ": " + e.getMessage());
        goto L39
    }

    public CacheDirectory(String r3, boolean r4) {
        this._initialized = false;
        this._cacheDirectory = null;
        this._type = null;
        this._preferExternalStorage = r4;
        this._cacheDirName = r3;
    }
}
