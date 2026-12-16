package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.HeaderElement;
import cz.msebera.android.httpclient.NameValuePair;
import cz.msebera.android.httpclient.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes6.dex */
public interface HeaderValueFormatter {
    CharArrayBuffer formatElements(CharArrayBuffer r3, HeaderElement[] r4, boolean r5);

    CharArrayBuffer formatHeaderElement(CharArrayBuffer r3, HeaderElement r4, boolean r5);

    CharArrayBuffer formatNameValuePair(CharArrayBuffer r3, NameValuePair r4, boolean r5);

    CharArrayBuffer formatParameters(CharArrayBuffer r3, NameValuePair[] r4, boolean r5);
}
