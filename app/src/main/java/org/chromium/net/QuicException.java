package org.chromium.net;

/* JADX INFO: loaded from: classes7.dex */
public abstract class QuicException extends NetworkException {
    protected QuicException(String r3, Throwable r4) {
        super(r3, r4);
    }

    public int getConnectionCloseSource() {
        return 0;
    }

    public abstract int getQuicDetailedErrorCode();
}
