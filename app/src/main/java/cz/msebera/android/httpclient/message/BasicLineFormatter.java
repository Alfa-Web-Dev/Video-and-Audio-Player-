package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.FormattedHeader;
import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.ProtocolVersion;
import cz.msebera.android.httpclient.RequestLine;
import cz.msebera.android.httpclient.StatusLine;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class BasicLineFormatter implements LineFormatter {

    @Deprecated
    public static final BasicLineFormatter DEFAULT = null;
    public static final BasicLineFormatter INSTANCE = null;

    static {
        DEFAULT = new BasicLineFormatter();
        INSTANCE = new BasicLineFormatter();
    }

    public BasicLineFormatter() {
    }

    public static String formatHeader(Header r3, LineFormatter r4) {
        if (r4 != null) goto L6;
        r4 = INSTANCE;
    L6:
        return r4.formatHeader(null, r3).toString();
    }

    public static String formatProtocolVersion(ProtocolVersion r3, LineFormatter r4) {
        if (r4 != null) goto L6;
        r4 = INSTANCE;
    L6:
        return r4.appendProtocolVersion(null, r3).toString();
    }

    public static String formatRequestLine(RequestLine r3, LineFormatter r4) {
        if (r4 != null) goto L6;
        r4 = INSTANCE;
    L6:
        return r4.formatRequestLine(null, r3).toString();
    }

    public static String formatStatusLine(StatusLine r3, LineFormatter r4) {
        if (r4 != null) goto L6;
        r4 = INSTANCE;
    L6:
        return r4.formatStatusLine(null, r3).toString();
    }

    @Override // cz.msebera.android.httpclient.message.LineFormatter
    public CharArrayBuffer appendProtocolVersion(CharArrayBuffer r3, ProtocolVersion r4) {
        Args.notNull(r4, "Protocol version");
        int r5 = estimateProtocolVersionLen(r4);
        if (r3 != null) goto L5;
        r3 = new CharArrayBuffer(r5);
    L6:
        r3.append(r4.getProtocol());
        r3.append('/');
        r3.append(Integer.toString(r4.getMajor()));
        r3.append('.');
        r3.append(Integer.toString(r4.getMinor()));
        return r3;
    L5:
        r3.ensureCapacity(r5);
        goto L6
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
        if (r6 == null) goto L20;
        r4.ensureCapacity(r4.length() + r6.length());
        int r8 = 0;
    L9:
        if (r8 >= r6.length()) goto L24;
        char r9 = r6.charAt(r8);
        if (r9 != '\r') goto L13;
    L18:
        r9 = TokenParser.SP;
    L19:
        r4.append(r9);
        r8 = r8 + 1;
        goto L9
    L13:
        if (r9 == '\n') goto L18;
        if (r9 == '\f') goto L18;
        if (r9 != 11) goto L19;
    L24:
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

    @Override // cz.msebera.android.httpclient.message.LineFormatter
    public CharArrayBuffer formatHeader(CharArrayBuffer r3, Header r4) {
        Args.notNull(r4, "Header");
        if ((r4 instanceof FormattedHeader) == true) goto L5;
        CharArrayBuffer r5 = initBuffer(r3);
        doFormatHeader(r5, r4);
        return r5;
    L5:
        return ((FormattedHeader) r4).getBuffer();
    }

    @Override // cz.msebera.android.httpclient.message.LineFormatter
    public CharArrayBuffer formatRequestLine(CharArrayBuffer r3, RequestLine r4) {
        Args.notNull(r4, "Request line");
        CharArrayBuffer r5 = initBuffer(r3);
        doFormatRequestLine(r5, r4);
        return r5;
    }

    @Override // cz.msebera.android.httpclient.message.LineFormatter
    public CharArrayBuffer formatStatusLine(CharArrayBuffer r3, StatusLine r4) {
        Args.notNull(r4, "Status line");
        CharArrayBuffer r5 = initBuffer(r3);
        doFormatStatusLine(r5, r4);
        return r5;
    }
}
