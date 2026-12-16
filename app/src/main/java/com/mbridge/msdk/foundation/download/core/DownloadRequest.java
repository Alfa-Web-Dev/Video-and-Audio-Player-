package com.mbridge.msdk.foundation.download.core;

import android.os.SystemClock;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.tracker.network.p;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadRequest<T> {
    private static final String TAG = "DownloadRequest";
    private int cacheDirectorPathType;
    private String cacheDirectoryPath;
    private long connectTimeout;
    private String directoryPathExternal;
    private String directoryPathInternal;
    private String downloadId;
    private DownloadMessage<T> downloadMessage;
    private DownloadPriority downloadPriority;
    private long downloadRequestCreateTime;
    private long downloadedBytes;
    private Map<String, String> extraMap;
    private Future future;
    private HashMap<String, List<String>> headerMap;
    private p monitor;
    private volatile OnDownloadStateListener onDownloadListener;
    private volatile OnProgressStateListener onProgressListener;
    private long readTimeout;
    private int retry;
    private volatile int retryedCount;
    private int sequence;
    private DownloadStatus status;
    private long timeout;
    private long totalBytes;
    private String userAgent;
    private long writeTimeout;

    DownloadRequest(DownloadRequestBuilder<T> r3) {
        this.retryedCount = 0;
        this.totalBytes = 0;
        this.headerMap = r3.headerMap;
        this.downloadPriority = r3.downloadPriority;
        this.readTimeout = r3.readTimeout;
        this.connectTimeout = r3.connectTimeout;
        this.userAgent = r3.userAgent;
        this.downloadMessage = r3.downloadMessage;
        this.writeTimeout = r3.writeTimeout;
        this.onDownloadListener = r3.downloadStateListener;
        this.onProgressListener = r3.progressStateListener;
        this.directoryPathExternal = r3.directoryPathExternal;
        this.directoryPathInternal = r3.directoryPathInternal;
        this.retry = r3.retry;
        this.timeout = r3.timeout;
        this.extraMap = r3.extraMap;
        this.downloadRequestCreateTime = SystemClock.elapsedRealtime();
    }

    static /* synthetic */ OnDownloadStateListener access$000(DownloadRequest r3) {
        return r3.onDownloadListener;
    }

    static /* synthetic */ void access$100(DownloadRequest r3) {
        r3.finish();
    }

    static /* synthetic */ int access$200(DownloadRequest r3) {
        return r3.retryedCount;
    }

    static /* synthetic */ int access$202(DownloadRequest r3, int r4) {
        r3.retryedCount = r4;
        return r4;
    }

    static /* synthetic */ int access$300(DownloadRequest r3) {
        return r3.retry;
    }

    static /* synthetic */ OnProgressStateListener access$400(DownloadRequest r3) {
        return r3.onProgressListener;
    }

    static /* synthetic */ Map access$500(DownloadRequest r3) {
        return r3.extraMap;
    }

    public static DownloadRequest create(DownloadRequestBuilder r3) {
        return new DownloadRequest(r3);
    }

    private void destroy() {
        this.onProgressListener = null;
        this.onDownloadListener = null;
    }

    private void finish() {
        destroy();
        DownloadRequestQueue.getInstance().finish(this);
    }

    public boolean canTrack() {
        return s0.a().a("request_track", true);
    }

    public void cancel(DownloadMessage<T> r3) {
        this.status = DownloadStatus.CANCELLED;
        Future r4 = this.future;
        if (r4 == null) goto L6;
        r4.cancel(false);
        return;
    }

    public String get(String r3, String r4) {
        if (Objects.isNull(this.extraMap) == false) goto L5;
    L13:
        return r4;
    L5:
        if (this.extraMap.containsKey(r3) == false) goto L13;
        if (TextUtils.isEmpty(r3) == true) goto L13;
        String r5 = this.extraMap.get(r3);
        if (TextUtils.isEmpty(r5) == true) goto L13;
        return r5;
    }

    public int getCacheDirectorPathType() {
        return this.cacheDirectorPathType;
    }

    public String getCacheDirectoryPath() {
        return this.cacheDirectoryPath;
    }

    public long getConnectTimeout() {
        return this.connectTimeout;
    }

    public String getDirectoryPathExternal() {
        return this.directoryPathExternal;
    }

    public String getDirectoryPathInternal() {
        return this.directoryPathInternal;
    }

    public String getDownloadId() {
        return this.downloadId;
    }

    public DownloadMessage<T> getDownloadMessage() {
        return this.downloadMessage;
    }

    public DownloadPriority getDownloadPriority() {
        return this.downloadPriority;
    }

    public long getDownloadedBytes() {
        return this.downloadedBytes;
    }

    public HashMap<String, List<String>> getHeaders() {
        return this.headerMap;
    }

    public p getMonitor() {
        return this.monitor;
    }

    public long getReadTimeout() {
        return this.readTimeout;
    }

    public long getRequestQueueTime() {
        return SystemClock.elapsedRealtime() - this.downloadRequestCreateTime;
    }

    public int getRetry() {
        return this.retry;
    }

    public int getRetryedCount() {
        return this.retryedCount;
    }

    public int getSequence() {
        return this.sequence;
    }

    public DownloadStatus getStatus() {
        return this.status;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public long getWriteTimeout() {
        return this.writeTimeout;
    }

    public void handlerCancelEvent(final DownloadMessage<T> r3) {
        ExecutorManager.getInstance().getExecutorSupplier().getDownloadResultTasks().execute(new AnonymousClass1(this, r3));
    }

    public void handlerErrorEvent(final DownloadMessage<T> r3, final DownloadError r4) {
        if (this.status == DownloadStatus.CANCELLED) goto L6;
        setStatus(DownloadStatus.FAILED);
        ExecutorManager.getInstance().getExecutorSupplier().getDownloadResultTasks().execute(new AnonymousClass2(this, r3, r4));
        return;
    }

    public void handlerProcessEvent(final DownloadMessage<T> r3, final DownloadProgress r4) {
        if (this.status == DownloadStatus.CANCELLED) goto L6;
        ExecutorManager.getInstance().getExecutorSupplier().getDownloadResultTasks().execute(new AnonymousClass3(this, r3, r4));
        return;
    }

    public void handlerResponseStartEvent(final DownloadMessage<T> r3) {
        if (this.status == DownloadStatus.CANCELLED) goto L6;
        ExecutorManager.getInstance().getExecutorSupplier().getDownloadResultTasks().execute(new AnonymousClass5(this, r3));
        return;
    }

    public void handlerStartEvent(final DownloadMessage<T> r3) {
        if (this.status == DownloadStatus.CANCELLED) goto L6;
        ExecutorManager.getInstance().getExecutorSupplier().getDownloadResultTasks().execute(new AnonymousClass4(this, r3));
        return;
    }

    public void handlerSuccessEvent(final DownloadMessage<T> r3) {
        if (this.status == DownloadStatus.CANCELLED) goto L6;
        setStatus(DownloadStatus.COMPLETED);
        ExecutorManager.getInstance().getExecutorSupplier().getDownloadResultTasks().execute(new AnonymousClass6(this, r3));
        return;
    }

    public void putExtraData(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (Objects.isNull(this.extraMap) == false) goto L8;
        this.extraMap = new HashMap();
    L8:
        this.extraMap.put(r3, r4);
    }

    public void setCacheDirectorPathType(int r3) {
        this.cacheDirectorPathType = r3;
    }

    public void setCacheDirectoryPath(String r3) {
        this.cacheDirectoryPath = r3;
    }

    public void setDownloadedBytes(long r3) {
        this.downloadedBytes = r3;
    }

    public void setFuture(Future r3) {
        this.future = r3;
    }

    public void setMonitor(p r3) {
        this.monitor = r3;
    }

    public void setSequence(int r3) {
        this.sequence = r3;
    }

    public void setStatus(DownloadStatus r3) {
        this.status = r3;
    }

    public void setTotalBytes(long r3) {
        this.totalBytes = r3;
    }

    public String start() {
        this.downloadId = MBResourceManager.getInstance().getDownloadId(this.downloadMessage.getResourceUrl());
        DownloadRequestQueue.getInstance().addRequest(this);
        return this.downloadId;
    }
}
