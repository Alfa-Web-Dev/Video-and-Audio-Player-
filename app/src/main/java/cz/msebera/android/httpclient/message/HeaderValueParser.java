package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.HeaderElement;
import cz.msebera.android.httpclient.NameValuePair;
import cz.msebera.android.httpclient.ParseException;
import cz.msebera.android.httpclient.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes6.dex */
public interface HeaderValueParser {
    HeaderElement[] parseElements(CharArrayBuffer r3, ParserCursor r4) throws ParseException;

    HeaderElement parseHeaderElement(CharArrayBuffer r3, ParserCursor r4) throws ParseException;

    NameValuePair parseNameValuePair(CharArrayBuffer r3, ParserCursor r4) throws ParseException;

    NameValuePair[] parseParameters(CharArrayBuffer r3, ParserCursor r4) throws ParseException;
}
