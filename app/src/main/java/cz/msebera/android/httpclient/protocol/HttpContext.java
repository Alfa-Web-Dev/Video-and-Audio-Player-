package cz.msebera.android.httpclient.protocol;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpContext {
    public static final String RESERVED_PREFIX = "http.";

    Object getAttribute(String r3);

    Object removeAttribute(String r3);

    void setAttribute(String r3, Object r4);
}
