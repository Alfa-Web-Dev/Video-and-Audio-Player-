package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.ProtocolVersion;
import cz.msebera.android.httpclient.RequestLine;
import cz.msebera.android.httpclient.StatusLine;
import cz.msebera.android.httpclient.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes6.dex */
public interface LineFormatter {
    CharArrayBuffer appendProtocolVersion(CharArrayBuffer r3, ProtocolVersion r4);

    CharArrayBuffer formatHeader(CharArrayBuffer r3, Header r4);

    CharArrayBuffer formatRequestLine(CharArrayBuffer r3, RequestLine r4);

    CharArrayBuffer formatStatusLine(CharArrayBuffer r3, StatusLine r4);
}
