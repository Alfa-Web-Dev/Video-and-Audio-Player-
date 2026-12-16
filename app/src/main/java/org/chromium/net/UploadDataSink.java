package org.chromium.net;

/* JADX INFO: loaded from: classes7.dex */
public abstract class UploadDataSink {
    public UploadDataSink() {
    }

    public abstract void onReadError(Exception r3);

    public abstract void onReadSucceeded(boolean r3);

    public abstract void onRewindError(Exception r3);

    public abstract void onRewindSucceeded();
}
