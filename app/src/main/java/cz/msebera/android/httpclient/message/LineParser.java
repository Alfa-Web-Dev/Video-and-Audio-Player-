package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.ParseException;
import cz.msebera.android.httpclient.ProtocolVersion;
import cz.msebera.android.httpclient.RequestLine;
import cz.msebera.android.httpclient.StatusLine;
import cz.msebera.android.httpclient.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes6.dex */
public interface LineParser {
    boolean hasProtocolVersion(CharArrayBuffer r3, ParserCursor r4);

    Header parseHeader(CharArrayBuffer r3) throws ParseException;

    ProtocolVersion parseProtocolVersion(CharArrayBuffer r3, ParserCursor r4) throws ParseException;

    RequestLine parseRequestLine(CharArrayBuffer r3, ParserCursor r4) throws ParseException;

    StatusLine parseStatusLine(CharArrayBuffer r3, ParserCursor r4) throws ParseException;
}
