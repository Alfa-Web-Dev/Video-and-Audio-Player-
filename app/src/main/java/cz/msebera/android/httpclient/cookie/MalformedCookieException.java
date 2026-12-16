package cz.msebera.android.httpclient.cookie;

import cz.msebera.android.httpclient.ProtocolException;

/* JADX INFO: loaded from: classes6.dex */
public class MalformedCookieException extends ProtocolException {
    private static final long serialVersionUID = -6695462944287282185L;

    public MalformedCookieException() {
    }

    public MalformedCookieException(String r3) {
        super(r3);
    }

    public MalformedCookieException(String r3, Throwable r4) {
        super(r3, r4);
    }
}
