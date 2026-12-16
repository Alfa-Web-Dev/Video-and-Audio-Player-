package org.apache.http.message;

import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface HeaderValueFormatter {
    CharArrayBuffer formatElements(CharArrayBuffer r3, HeaderElement[] r4, boolean r5);

    CharArrayBuffer formatHeaderElement(CharArrayBuffer r3, HeaderElement r4, boolean r5);

    CharArrayBuffer formatNameValuePair(CharArrayBuffer r3, NameValuePair r4, boolean r5);

    CharArrayBuffer formatParameters(CharArrayBuffer r3, NameValuePair[] r4, boolean r5);
}
