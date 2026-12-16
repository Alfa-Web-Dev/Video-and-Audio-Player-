package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResponse;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;

/* JADX INFO: loaded from: classes5.dex */
public class Downloader implements Runnable {
    private static final String TAG = "DownloadTask";
    private IDatabaseHelper databaseHelper;
    private volatile DownloadMessage downloadMessage;
    public final DownloadPriority downloadPriority;
    public volatile DownloadRequest downloadRequest;
    public final int sequence;

    Downloader(DownloadRequest r3) {
        this.downloadRequest = r3;
        this.downloadPriority = r3.getDownloadPriority();
        this.sequence = r3.getSequence();
    }

    @Override // java.lang.Runnable
    public void run() {
        GlobalComponent.getInstance().getLogger().log("DownloadTask", "开始下载任务");
        if (this.downloadRequest.getStatus() == DownloadStatus.RETRY) goto L5;
        this.downloadRequest.handlerStartEvent(this.downloadRequest.getDownloadMessage());
    L5:
        this.downloadRequest.setStatus(DownloadStatus.RUNNING);
        GlobalComponent.getInstance().getLogger().log("DownloadTask", "任务 " + this.downloadRequest.getDownloadId() + " 修改状态为 RUNNING");
        this.downloadMessage = this.downloadRequest.getDownloadMessage();
        this.databaseHelper = GlobalComponent.getInstance().getDatabaseHelper();
        SynchronizeAvailableDirectorPath.create(this.downloadRequest).run();
        String r3 = this.downloadRequest.getCacheDirectoryPath();
        int r4 = this.downloadRequest.getCacheDirectorPathType();
        this.downloadMessage.setSaveFilePath(r3 + this.downloadMessage.getSaveFileName());
        GlobalComponent.getInstance().getLogger().log("DownloadTask", "cacheDirectoryPath： " + r3 + " cacheDirectorPathType： " + r4);
        DownloadResponse r5 = DownloadTask.create(this.downloadRequest, this.downloadMessage, this.databaseHelper).run();
        if (r5.isSuccessful() == false) goto L13;
        if (r5.getFrom() != 1) goto L10;
        this.downloadMessage.setFrom(1);
    L10:
        this.downloadRequest.handlerSuccessEvent(this.downloadMessage);
        return;
    L13:
        if (r5.getError() == null) goto L17;
        this.downloadRequest.handlerErrorEvent(this.downloadMessage, r5.getError());
        return;
    L17:
        if (r5.isCancelled() == false) goto L20;
        this.downloadRequest.handlerCancelEvent(this.downloadMessage);
        return;
    }
}
