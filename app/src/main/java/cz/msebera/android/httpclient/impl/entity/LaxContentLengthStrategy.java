package cz.msebera.android.httpclient.impl.entity;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HeaderElement;
import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpMessage;
import cz.msebera.android.httpclient.ParseException;
import cz.msebera.android.httpclient.ProtocolException;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.entity.ContentLengthStrategy;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class LaxContentLengthStrategy implements ContentLengthStrategy {
    public static final LaxContentLengthStrategy INSTANCE = null;
    private final int implicitLen;

    static {
        INSTANCE = new LaxContentLengthStrategy();
    }

    public LaxContentLengthStrategy(int r3) {
        this.implicitLen = r3;
    }

    @Override // cz.msebera.android.httpclient.entity.ContentLengthStrategy
    public long determineLength(HttpMessage r8) throws HttpException {
        Args.notNull(r8, "HTTP message");
        Header r3 = r8.getFirstHeader("Transfer-Encoding");
        if (r3 == null) goto L18;
        HeaderElement[] r9 = r3.getElements();     // Catch: ParseException -> L14
        int r4 = r9.length;
        if ("identity".equalsIgnoreCase(r3.getValue()) == false) goto L8;
        return -1;
    L8:
        if (r4 > 0) goto L10;
    L13:
        return -1;
    L10:
        if ("chunked".equalsIgnoreCase(r9[r4 - 1].getName()) == false) goto L13;
        return -2;
    L14:
        e = move-exception;
        throw new ProtocolException("Invalid Transfer-Encoding header value: " + r3, e);
    L18:
        if (r8.getFirstHeader("Content-Length") == null) goto L31;
        Header[] r10 = r8.getHeaders("Content-Length");
        int r5 = r10.length - 1;
    L20:
        if (r5 < 0) goto L25;
        long r6 = Long.parseLong(r10[r5].getValue());     // Catch: NumberFormatException -> L24
    L27:
        if (r6 >= 0) goto L29;
        return -1;
    L29:
        return r6;
    L24:
        r5 = r5 - 1;
        goto L20
    L25:
        r6 = -1;
        goto L27
    L31:
        return this.implicitLen;
    }

    public LaxContentLengthStrategy() {
        this(-1);
    }
}
