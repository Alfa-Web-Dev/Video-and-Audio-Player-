package com.mbridge.msdk.foundation.download.core;

import android.os.Build;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.DownloadResponse;

/* JADX INFO: loaded from: classes5.dex */
class SynchronizeAvailableDirectorPath implements IDownloadTask {
    private int cacheDirectorPathType;
    private String cacheDirectoryPath;
    private String cacheDirectoryPathExternal;
    private String cacheDirectoryPathInternal;
    private DownloadRequest downloadRequest;

    public SynchronizeAvailableDirectorPath(DownloadRequest r3) {
        this.downloadRequest = r3;
    }

    public static IDownloadTask create(DownloadRequest r3) {
        return new SynchronizeAvailableDirectorPath(r3);
    }

    @Override // com.mbridge.msdk.foundation.download.core.IDownloadTask
    public DownloadResponse run() {
        this.cacheDirectoryPathExternal = this.downloadRequest.getDirectoryPathExternal();
        String r3 = this.downloadRequest.getDirectoryPathInternal();
        this.cacheDirectoryPathInternal = r3;
        if (TextUtils.isEmpty(r3) == true) goto L22;
    L8:
        th = move-exception;
        this.downloadRequest.setCacheDirectoryPath(this.cacheDirectoryPath);
        this.downloadRequest.setCacheDirectorPathType(this.cacheDirectorPathType);
        throw th;
    L15:
        String r4 = this.cacheDirectoryPathInternal;     // Catch: Throwable -> L8
        this.cacheDirectoryPath = r4;     // Catch: Throwable -> L8
        this.cacheDirectorPathType = 0;     // Catch: Throwable -> L8
        this.downloadRequest.setCacheDirectoryPath(r4);
        this.downloadRequest.setCacheDirectorPathType(this.cacheDirectorPathType);
        return null;
    L6:
        if (TextUtils.isEmpty(this.cacheDirectoryPathExternal) == false) goto L11;
        this.cacheDirectoryPath = this.cacheDirectoryPathInternal;     // Catch: Throwable -> L8 Exception -> L15
        this.cacheDirectorPathType = 0;     // Catch: Throwable -> L8 Exception -> L15
    L14:
        this.downloadRequest.setCacheDirectoryPath(this.cacheDirectoryPath);
        this.downloadRequest.setCacheDirectorPathType(this.cacheDirectorPathType);
        return null;
    L11:
        if (Build.VERSION.SDK_INT <= 28) goto L13;
        this.cacheDirectoryPath = this.cacheDirectoryPathInternal;     // Catch: Throwable -> L8 Exception -> L15
        this.cacheDirectorPathType = 0;     // Catch: Throwable -> L8 Exception -> L15
        goto L14
    L13:
        GlobalComponent.getInstance().getContext();     // Catch: Throwable -> L8 Exception -> L15
        this.cacheDirectoryPath = this.cacheDirectoryPathInternal;     // Catch: Throwable -> L8 Exception -> L15
        this.cacheDirectorPathType = 0;     // Catch: Throwable -> L8 Exception -> L15
        goto L14
    L22:
        throw new RuntimeException("必须指定 cacheDirectoryPathInternal");
    }
}
