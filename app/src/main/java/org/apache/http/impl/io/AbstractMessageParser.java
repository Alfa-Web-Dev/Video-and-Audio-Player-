package org.apache.http.impl.io;

import cz.msebera.android.httpclient.message.TokenParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.ParseException;
import org.apache.http.ProtocolException;
import org.apache.http.io.HttpMessageParser;
import org.apache.http.io.SessionInputBuffer;
import org.apache.http.message.BasicLineParser;
import org.apache.http.message.LineParser;
import org.apache.http.params.HttpParams;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractMessageParser implements HttpMessageParser {
    private static final int HEADERS = 1;
    private static final int HEAD_LINE = 0;
    private final List headerLines;
    protected final LineParser lineParser;
    private final int maxHeaderCount;
    private final int maxLineLen;
    private HttpMessage message;
    private final SessionInputBuffer sessionBuffer;
    private int state;

    public AbstractMessageParser(SessionInputBuffer r3, LineParser r4, HttpParams r5) {
        if (r3 == null) goto L14;
        if (r5 == null) goto L12;
        this.sessionBuffer = r3;
        this.maxHeaderCount = r5.getIntParameter("http.connection.max-header-count", -1);
        this.maxLineLen = r5.getIntParameter("http.connection.max-line-length", -1);
        if (r4 != null) goto L9;
        r4 = BasicLineParser.DEFAULT;
    L9:
        this.lineParser = r4;
        this.headerLines = new ArrayList();
        this.state = 0;
        return;
    L12:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    L14:
        throw new IllegalArgumentException("Session input buffer may not be null");
    }

    public static Header[] parseHeaders(SessionInputBuffer r3, int r4, int r5, LineParser r6) throws HttpException, IOException {
        if (r6 != null) goto L5;
        r6 = BasicLineParser.DEFAULT;
    L5:
        return parseHeaders(r3, r4, r5, r6, new ArrayList());
    }

    @Override // org.apache.http.io.HttpMessageParser
    public HttpMessage parse() throws IOException, HttpException {
        int r3 = this.state;
        if (r3 == 0) goto L15;
        if (r3 != 1) goto L7;
    L10:
        Header[] r4 = parseHeaders(this.sessionBuffer, this.maxHeaderCount, this.maxLineLen, this.lineParser, this.headerLines);
        this.message.setHeaders(r4);
        HttpMessage r5 = this.message;
        this.message = null;
        this.headerLines.clear();
        this.state = 0;
        return r5;
    L7:
        throw new IllegalStateException("Inconsistent parser state");
    L15:
        this.message = parseHead(this.sessionBuffer);     // Catch: ParseException -> L12
        this.state = 1;
    L12:
        e = move-exception;
        throw new ProtocolException(e.getMessage(), e);
    }

    protected abstract HttpMessage parseHead(SessionInputBuffer r3) throws IOException, HttpException, ParseException;

    public static Header[] parseHeaders(SessionInputBuffer r8, int r9, int r10, LineParser r11, List r12) throws HttpException, IOException {
        if (r8 == null) goto L55;
        if (r11 == null) goto L53;
        if (r12 == null) goto L51;
        CharArrayBuffer r3 = null;
        CharArrayBuffer r4 = null;
    L6:
        if (r3 != null) goto L8;
        r3 = new CharArrayBuffer(64);
    L9:
        int r5 = 0;
        if (r8.readLine(r3) == (-1)) goto L40;
        if (r3.length() < 1) goto L40;
        if (r3.charAt(0) != ' ') goto L17;
    L18:
        if (r4 != null) goto L20;
    L33:
        r12.add(r3);
        r4 = r3;
        r3 = null;
    L34:
        if (r9 <= 0) goto L6;
        if (r12.size() < r9) goto L6;
        throw new IOException("Maximum header count exceeded");
    L20:
        if (r5 >= r3.length()) goto L26;
        char r6 = r3.charAt(r5);
        if (r6 == ' ') goto L25;
        if (r6 != '\t') goto L26;
    L25:
        r5 = r5 + 1;
    L26:
        if (r10 > 0) goto L28;
    L32:
        r4.append(TokenParser.SP);
        r4.append(r3, r5, r3.length() - r5);
        goto L34
    L28:
        if ((((r4.length() + 1) + r3.length()) - r5) <= r10) goto L32;
        throw new IOException("Maximum line length limit exceeded");
    L17:
        if (r3.charAt(0) != '\t') goto L33;
    L40:
        Header[] r13 = new Header[r12.size()];
    L42:
        if (r5 >= r12.size()) goto L49;
        r13[r5] = r11.parseHeader((CharArrayBuffer) r12.get(r5));     // Catch: ParseException -> L46
        r5 = r5 + 1;
    L46:
        e = move-exception;
        throw new ProtocolException(e.getMessage());
    L49:
        return r13;
    L8:
        r3.clear();
        goto L9
    L51:
        throw new IllegalArgumentException("Header line list may not be null");
    L53:
        throw new IllegalArgumentException("Line parser may not be null");
    L55:
        throw new IllegalArgumentException("Session input buffer may not be null");
    }
}
