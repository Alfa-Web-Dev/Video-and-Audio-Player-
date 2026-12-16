package org.apache.http.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.ParseException;

/* JADX INFO: loaded from: classes7.dex */
public final class EntityUtils {
    private EntityUtils() {
    }

    public static void consume(HttpEntity r3) throws IOException {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isStreaming() == false) goto L10;
        InputStream r4 = r3.getContent();
        if (r4 == null) goto L11;
        r4.close();
        return;
    L11:
        return;
    }

    public static String getContentCharSet(HttpEntity r3) throws ParseException {
        if (r3 == null) goto L14;
        if (r3.getContentType() == null) goto L11;
        HeaderElement[] r4 = r3.getContentType().getElements();
        if (r4.length <= 0) goto L15;
        NameValuePair r5 = r4[0].getParameterByName("charset");
        if (r5 != null) goto L10;
        return null;
    L10:
        return r5.getValue();
    L15:
        return null;
    L11:
        return null;
    L14:
        throw new IllegalArgumentException("HTTP entity may not be null");
    }

    public static String getContentMimeType(HttpEntity r3) throws ParseException {
        if (r3 == null) goto L12;
        if (r3.getContentType() == null) goto L9;
        HeaderElement[] r4 = r3.getContentType().getElements();
        if (r4.length > 0) goto L8;
        return null;
    L8:
        return r4[0].getName();
    L9:
        return null;
    L12:
        throw new IllegalArgumentException("HTTP entity may not be null");
    }

    public static byte[] toByteArray(HttpEntity r5) throws IOException {
        if (r5 == null) goto L26;
        InputStream r3 = r5.getContent();
        if (r3 != null) goto L27;
        return null;
    L27:
    L16:
        th = move-exception;
        r3.close();
        throw th;
    L8:
        if (r5.getContentLength() > 2147483647L) goto L22;
        int r6 = (int) r5.getContentLength();     // Catch: Throwable -> L16
        if (r6 >= 0) goto L12;
        r6 = 4096;
    L12:
        ByteArrayBuffer r4 = new ByteArrayBuffer(r6);     // Catch: Throwable -> L16
        byte[] r7 = new byte[4096];     // Catch: Throwable -> L16
    L13:
        int r8 = r3.read(r7);     // Catch: Throwable -> L16
        if (r8 == (-1)) goto L18;
        r4.append(r7, 0, r8);     // Catch: Throwable -> L16
        goto L13
    L18:
        byte[] r9 = r4.toByteArray();     // Catch: Throwable -> L16
        r3.close();
        return r9;
    L22:
        throw new IllegalArgumentException("HTTP entity too large to be buffered in memory");     // Catch: Throwable -> L16
    L26:
        throw new IllegalArgumentException("HTTP entity may not be null");
    }

    public static String toString(HttpEntity r5, String r6) throws IOException, ParseException {
        if (r5 == null) goto L32;
        InputStream r3 = r5.getContent();
        if (r3 != null) goto L33;
        return null;
    L33:
    L18:
        th = move-exception;
        r3.close();
        throw th;
    L8:
        if (r5.getContentLength() > 2147483647L) goto L28;
        int r4 = (int) r5.getContentLength();     // Catch: Throwable -> L18
        if (r4 >= 0) goto L12;
        r4 = 4096;
    L12:
        String r7 = getContentCharSet(r5);     // Catch: Throwable -> L18
        if (r7 == null) goto L16;
        r6 = r7;
    L16:
        if (r6 != null) goto L20;
        r6 = "ISO-8859-1";
    L20:
        InputStreamReader r8 = new InputStreamReader(r3, r6);     // Catch: Throwable -> L18
        CharArrayBuffer r9 = new CharArrayBuffer(r4);     // Catch: Throwable -> L18
        char[] r10 = new char[1024];     // Catch: Throwable -> L18
    L21:
        int r11 = r8.read(r10);     // Catch: Throwable -> L18
        if (r11 == (-1)) goto L24;
        r9.append(r10, 0, r11);     // Catch: Throwable -> L18
        goto L21
    L24:
        String r12 = r9.toString();     // Catch: Throwable -> L18
        r3.close();
        return r12;
    L28:
        throw new IllegalArgumentException("HTTP entity too large to be buffered in memory");     // Catch: Throwable -> L18
    L32:
        throw new IllegalArgumentException("HTTP entity may not be null");
    }

    public static String toString(HttpEntity r3) throws IOException, ParseException {
        return toString(r3, null);
    }
}
