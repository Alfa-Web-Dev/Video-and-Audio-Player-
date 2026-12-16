package cz.msebera.android.httpclient.impl.execchain;

import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes6.dex */
public class RequestAbortedException extends InterruptedIOException {
    private static final long serialVersionUID = 4973849966012490112L;

    public RequestAbortedException(String r3) {
        super(r3);
    }

    public RequestAbortedException(String r3, Throwable r4) {
        super(r3);
        if (r4 == null) goto L6;
        initCause(r4);
        return;
    }
}
