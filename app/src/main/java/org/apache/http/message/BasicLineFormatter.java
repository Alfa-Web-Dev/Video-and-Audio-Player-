package org.apache.http.message;

import cz.msebera.android.httpclient.message.TokenParser;
import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.StatusLine;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class BasicLineFormatter implements LineFormatter {
    public static final BasicLineFormatter DEFAULT = null;

    static {
        DEFAULT = new BasicLineFormatter();
    }

    public BasicLineFormatter() {
    }

    public static final String formatHeader(Header r3, LineFormatter r4) {
        if (r4 != null) goto L5;
        r4 = DEFAULT;
    L5:
        return r4.formatHeader(null, r3).toString();
    }

    public static final String formatProtocolVersion(ProtocolVersion r3, LineFormatter r4) {
        if (r4 != null) goto L5;
        r4 = DEFAULT;
    L5:
        return r4.appendProtocolVersion(null, r3).toString();
    }

    public static final String formatRequestLine(RequestLine r3, LineFormatter r4) {
        if (r4 != null) goto L5;
        r4 = DEFAULT;
    L5:
        return r4.formatRequestLine(null, r3).toString();
    }

    public static final String formatStatusLine(StatusLine r3, LineFormatter r4) {
        if (r4 != null) goto L5;
        r4 = DEFAULT;
    L5:
        return r4.formatStatusLine(null, r3).toString();
    }

    @Override // org.apache.http.message.LineFormatter
    public CharArrayBuffer appendProtocolVersion(CharArrayBuffer r3, ProtocolVersion r4) {
        if (r4 == null) goto L10;
        int r5 = estimateProtocolVersionLen(r4);
        if (r3 != null) goto L6;
        r3 = new CharArrayBuffer(r5);
    L7:
        r3.append(r4.getProtocol());
        r3.append('/');
        r3.append(Integer.toString(r4.getMajor()));
        r3.append('.');
        r3.append(Integer.toString(r4.getMinor()));
        return r3;
    L6:
        r3.ensureCapacity(r5);
        goto L7
    L10:
        throw new IllegalArgumentException("Protocol version may not be null");
    }

    protected void doFormatHeader(CharArrayBuffer r4, Header r5) {
        String r3 = r5.getName();
        String r6 = r5.getValue();
        int r7 = r3.length() + 2;
        if (r6 == null) goto L5;
        r7 = r7 + r6.length();
    L5:
        r4.ensureCapacity(r7);
        r4.append(r3);
        r4.append(": ");
        if (r6 == null) goto L9;
        r4.append(r6);
        return;
    }

    protected void doFormatRequestLine(CharArrayBuffer r5, RequestLine r6) {
        String r3 = r6.getMethod();
        String r4 = r6.getUri();
        r5.ensureCapacity((((r3.length() + 1) + r4.length()) + 1) + estimateProtocolVersionLen(r6.getProtocolVersion()));
        r5.append(r3);
        r5.append(TokenParser.SP);
        r5.append(r4);
        r5.append(TokenParser.SP);
        appendProtocolVersion(r5, r6.getProtocolVersion());
    }

    protected void doFormatStatusLine(CharArrayBuffer r4, StatusLine r5) {
        int r3 = estimateProtocolVersionLen(r5.getProtocolVersion()) + 5;
        String r6 = r5.getReasonPhrase();
        if (r6 == null) goto L5;
        r3 = r3 + r6.length();
    L5:
        r4.ensureCapacity(r3);
        appendProtocolVersion(r4, r5.getProtocolVersion());
        r4.append(TokenParser.SP);
        r4.append(Integer.toString(r5.getStatusCode()));
        r4.append(TokenParser.SP);
        if (r6 == null) goto L9;
        r4.append(r6);
        return;
    }

    protected int estimateProtocolVersionLen(ProtocolVersion r3) {
        return r3.getProtocol().length() + 4;
    }

    protected CharArrayBuffer initBuffer(CharArrayBuffer r3) {
        if (r3 == null) goto L6;
        r3.clear();
        return r3;
    L6:
        return new CharArrayBuffer(64);
    }

    @Override // org.apache.http.message.LineFormatter
    public CharArrayBuffer formatHeader(CharArrayBuffer r3, Header r4) {
        if (r4 == null) goto L10;
        if ((r4 instanceof FormattedHeader) == true) goto L6;
        CharArrayBuffer r5 = initBuffer(r3);
        doFormatHeader(r5, r4);
        return r5;
    L6:
        return ((FormattedHeader) r4).getBuffer();
    L10:
        throw new IllegalArgumentException("Header may not be null");
    }

    @Override // org.apache.http.message.LineFormatter
    public CharArrayBuffer formatRequestLine(CharArrayBuffer r3, RequestLine r4) {
        if (r4 == null) goto L6;
        CharArrayBuffer r5 = initBuffer(r3);
        doFormatRequestLine(r5, r4);
        return r5;
    L6:
        throw new IllegalArgumentException("Request line may not be null");
    }

    @Override // org.apache.http.message.LineFormatter
    public CharArrayBuffer formatStatusLine(CharArrayBuffer r3, StatusLine r4) {
        if (r4 == null) goto L6;
        CharArrayBuffer r5 = initBuffer(r3);
        doFormatStatusLine(r5, r4);
        return r5;
    L6:
        throw new IllegalArgumentException("Status line may not be null");
    }
}
