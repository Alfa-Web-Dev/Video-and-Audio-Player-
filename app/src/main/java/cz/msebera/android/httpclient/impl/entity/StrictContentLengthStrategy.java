package cz.msebera.android.httpclient.impl.entity;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpMessage;
import cz.msebera.android.httpclient.HttpVersion;
import cz.msebera.android.httpclient.ProtocolException;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.entity.ContentLengthStrategy;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class StrictContentLengthStrategy implements ContentLengthStrategy {
    public static final StrictContentLengthStrategy INSTANCE = null;
    private final int implicitLen;

    static {
        INSTANCE = new StrictContentLengthStrategy();
    }

    public StrictContentLengthStrategy(int r3) {
        this.implicitLen = r3;
    }

    @Override // cz.msebera.android.httpclient.entity.ContentLengthStrategy
    public long determineLength(HttpMessage r5) throws HttpException {
        Args.notNull(r5, "HTTP message");
        Header r3 = r5.getFirstHeader("Transfer-Encoding");
        if (r3 == null) goto L18;
        String r4 = r3.getValue();
        if ("chunked".equalsIgnoreCase(r4) == false) goto L13;
        if (r5.getProtocolVersion().lessEquals(HttpVersion.HTTP_1_0) == true) goto L11;
        return -2;
    L11:
        throw new ProtocolException("Chunked transfer encoding not allowed for " + r5.getProtocolVersion());
    L13:
        if ("identity".equalsIgnoreCase(r4) == false) goto L17;
        return -1;
    L17:
        throw new ProtocolException("Unsupported transfer encoding: " + r4);
    L18:
        Header r6 = r5.getFirstHeader("Content-Length");
        if (r6 == null) goto L29;
        String r7 = r6.getValue();
        long r8 = Long.parseLong(r7);     // Catch: NumberFormatException -> L26
        if (r8 < 0) goto L25;
        return r8;
    L25:
        throw new ProtocolException("Negative content length: " + r7);     // Catch: NumberFormatException -> L26
    L27:
        throw new ProtocolException("Invalid content length: " + r7);
    L29:
        return this.implicitLen;
    }

    public StrictContentLengthStrategy() {
        this(-1);
    }
}
