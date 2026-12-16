package org.apache.http.message;

import org.apache.http.Header;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.StatusLine;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface LineFormatter {
    CharArrayBuffer appendProtocolVersion(CharArrayBuffer r3, ProtocolVersion r4);

    CharArrayBuffer formatHeader(CharArrayBuffer r3, Header r4);

    CharArrayBuffer formatRequestLine(CharArrayBuffer r3, RequestLine r4);

    CharArrayBuffer formatStatusLine(CharArrayBuffer r3, StatusLine r4);
}
