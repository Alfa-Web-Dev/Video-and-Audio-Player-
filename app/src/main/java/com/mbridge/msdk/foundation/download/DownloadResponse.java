package com.mbridge.msdk.foundation.download;

import com.mbridge.msdk.foundation.download.utils.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadResponse {
    private static final String UN_KNOWN = "unknown";
    private DownloadError _error;
    private boolean _isCancelled;
    private boolean _isSuccessful;
    private int from;
    private boolean isFailed;
    private boolean isResponseStart;
    private boolean isTimeout;

    public DownloadResponse() {
        this.from = 0;
    }

    public DownloadError getError() {
        return this._error;
    }

    public String getErrorMessage() {
        if (Objects.isNull(getError()) == false) goto L5;
        return "unknown";
    L5:
        if (Objects.isNull(getError().getException()) == false) goto L8;
        return "unknown";
    L8:
        return getError().getException().getMessage();
    }

    public int getFrom() {
        return this.from;
    }

    public boolean isCancelled() {
        return this._isCancelled;
    }

    public boolean isFailed() {
        return this.isFailed;
    }

    public boolean isResponseStart() {
        return this.isResponseStart;
    }

    public boolean isSuccessful() {
        return this._isSuccessful;
    }

    public boolean isTimeout() {
        return this.isTimeout;
    }

    public void setCancelled(boolean r3) {
        this._isCancelled = r3;
    }

    public void setError(DownloadError r3) {
        this._error = r3;
        setSuccessful(false);
    }

    public void setFailed(boolean r3) {
        this.isFailed = r3;
    }

    public void setFrom(int r3) {
        this.from = r3;
    }

    public void setResponseStart(boolean r3) {
        this.isResponseStart = r3;
    }

    public void setSuccessful(boolean r3) {
        this._isSuccessful = r3;
    }

    public void setTimeout(boolean r3) {
        this.isTimeout = r3;
    }

    public void setError(Exception r3) {
        setError(new DownloadError(r3));
    }
}
