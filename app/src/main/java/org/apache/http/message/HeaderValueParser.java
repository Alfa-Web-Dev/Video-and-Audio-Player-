package org.apache.http.message;

import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.ParseException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface HeaderValueParser {
    HeaderElement[] parseElements(CharArrayBuffer r3, ParserCursor r4) throws ParseException;

    HeaderElement parseHeaderElement(CharArrayBuffer r3, ParserCursor r4) throws ParseException;

    NameValuePair parseNameValuePair(CharArrayBuffer r3, ParserCursor r4) throws ParseException;

    NameValuePair[] parseParameters(CharArrayBuffer r3, ParserCursor r4) throws ParseException;
}
