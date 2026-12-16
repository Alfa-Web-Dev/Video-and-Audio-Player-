package cz.msebera.android.httpclient.client;

/* JADX INFO: loaded from: classes6.dex */
public class CircularRedirectException extends RedirectException {
    private static final long serialVersionUID = 6830063487001091803L;

    public CircularRedirectException() {
    }

    public CircularRedirectException(String r3) {
        super(r3);
    }

    public CircularRedirectException(String r3, Throwable r4) {
        super(r3, r4);
    }
}
