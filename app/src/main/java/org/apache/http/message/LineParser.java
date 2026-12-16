package org.apache.http.message;

import org.apache.http.Header;
import org.apache.http.ParseException;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.StatusLine;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface LineParser {
    boolean hasProtocolVersion(CharArrayBuffer r3, ParserCursor r4);

    Header parseHeader(CharArrayBuffer r3) throws ParseException;

    ProtocolVersion parseProtocolVersion(CharArrayBuffer r3, ParserCursor r4) throws ParseException;

    RequestLine parseRequestLine(CharArrayBuffer r3, ParserCursor r4) throws ParseException;

    StatusLine parseStatusLine(CharArrayBuffer r3, ParserCursor r4) throws ParseException;
}
