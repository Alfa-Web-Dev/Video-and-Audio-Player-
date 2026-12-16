package cz.msebera.android.httpclient.impl;

import cz.msebera.android.httpclient.config.ConnectionConfig;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: classes6.dex */
public final class ConnSupport {
    public ConnSupport() {
    }

    public static CharsetDecoder createDecoder(ConnectionConfig r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Charset r4 = r3.getCharset();
        CodingErrorAction r5 = r3.getMalformedInputAction();
        CodingErrorAction r6 = r3.getUnmappableInputAction();
        if (r4 == null) goto L17;
        CharsetDecoder r7 = r4.newDecoder();
        if (r5 != null) goto L11;
        r5 = CodingErrorAction.REPORT;
    L11:
        CharsetDecoder r8 = r7.onMalformedInput(r5);
        if (r6 != null) goto L16;
        r6 = CodingErrorAction.REPORT;
    L16:
        return r8.onUnmappableCharacter(r6);
    L17:
        return null;
    }

    public static CharsetEncoder createEncoder(ConnectionConfig r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Charset r4 = r3.getCharset();
        if (r4 == null) goto L17;
        CodingErrorAction r5 = r3.getMalformedInputAction();
        CodingErrorAction r6 = r3.getUnmappableInputAction();
        CharsetEncoder r7 = r4.newEncoder();
        if (r5 != null) goto L11;
        r5 = CodingErrorAction.REPORT;
    L11:
        CharsetEncoder r8 = r7.onMalformedInput(r5);
        if (r6 != null) goto L16;
        r6 = CodingErrorAction.REPORT;
    L16:
        return r8.onUnmappableCharacter(r6);
    L17:
        return null;
    }
}
