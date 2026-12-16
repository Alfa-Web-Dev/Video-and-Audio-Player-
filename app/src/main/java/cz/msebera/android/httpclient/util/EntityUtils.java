package cz.msebera.android.httpclient.util;

import cz.msebera.android.httpclient.HeaderElement;
import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.NameValuePair;
import cz.msebera.android.httpclient.ParseException;
import cz.msebera.android.httpclient.entity.ContentType;
import cz.msebera.android.httpclient.protocol.HTTP;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* JADX INFO: loaded from: classes6.dex */
public final class EntityUtils {
    private static final int DEFAULT_BUFFER_SIZE = 4096;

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

    public static void consumeQuietly(HttpEntity r3) {
        consume(r3);     // Catch: IOException -> L4
        return;
    }

    @Deprecated
    public static String getContentCharSet(HttpEntity r3) throws ParseException {
        Args.notNull(r3, "Entity");
        if (r3.getContentType() == null) goto L10;
        HeaderElement[] r4 = r3.getContentType().getElements();
        if (r4.length <= 0) goto L12;
        NameValuePair r5 = r4[0].getParameterByName("charset");
        if (r5 != null) goto L9;
        return null;
    L9:
        return r5.getValue();
    L12:
        return null;
    L10:
        return null;
    }

    @Deprecated
    public static String getContentMimeType(HttpEntity r3) throws ParseException {
        Args.notNull(r3, "Entity");
        if (r3.getContentType() == null) goto L8;
        HeaderElement[] r4 = r3.getContentType().getElements();
        if (r4.length > 0) goto L7;
        return null;
    L7:
        return r4[0].getName();
    L8:
        return null;
    }

    public static byte[] toByteArray(HttpEntity r5) throws IOException {
        Args.notNull(r5, "Entity");
        InputStream r3 = r5.getContent();
        if (r3 != null) goto L24;
        return null;
    L24:
    L17:
        th = move-exception;
        r3.close();
        throw th;
    L7:
        if (r5.getContentLength() > 2147483647L) goto L9;
        boolean r4 = true;
    L10:
        Args.check(r4, "HTTP entity too large to be buffered in memory");     // Catch: Throwable -> L17
        int r6 = (int) r5.getContentLength();     // Catch: Throwable -> L17
        if (r6 >= 0) goto L13;
        r6 = 4096;
    L13:
        ByteArrayBuffer r7 = new ByteArrayBuffer(r6);     // Catch: Throwable -> L17
        byte[] r8 = new byte[4096];     // Catch: Throwable -> L17
    L14:
        int r9 = r3.read(r8);     // Catch: Throwable -> L17
        if (r9 == (-1)) goto L19;
        r7.append(r8, 0, r9);     // Catch: Throwable -> L17
        goto L14
    L19:
        byte[] r10 = r7.toByteArray();     // Catch: Throwable -> L17
        r3.close();
        return r10;
    L9:
        r4 = false;
        goto L10
    }

    private static String toString(HttpEntity r6, ContentType r7) throws IOException {
        InputStream r3 = r6.getContent();
        Charset r4 = null;
        if (r3 != null) goto L32;
        return null;
    L32:
    L18:
        th = move-exception;
        r3.close();
        throw th;
    L6:
        if (r6.getContentLength() > 2147483647L) goto L8;
        boolean r5 = true;
    L9:
        Args.check(r5, "HTTP entity too large to be buffered in memory");     // Catch: Throwable -> L18
        int r8 = (int) r6.getContentLength();     // Catch: Throwable -> L18
        if (r8 >= 0) goto L12;
        r8 = 4096;
    L12:
        if (r7 == null) goto L21;
        Charset r9 = r7.getCharset();     // Catch: Throwable -> L18
        if (r9 != null) goto L20;
        ContentType r10 = ContentType.getByMimeType(r7.getMimeType());     // Catch: Throwable -> L18
        if (r10 == null) goto L21;
        r4 = r10.getCharset();     // Catch: Throwable -> L18
        goto L21
    L20:
        r4 = r9;
    L21:
        if (r4 != null) goto L23;
        r4 = HTTP.DEF_CONTENT_CHARSET;     // Catch: Throwable -> L18
    L23:
        InputStreamReader r11 = new InputStreamReader(r3, r4);     // Catch: Throwable -> L18
        CharArrayBuffer r12 = new CharArrayBuffer(r8);     // Catch: Throwable -> L18
        char[] r13 = new char[1024];     // Catch: Throwable -> L18
    L24:
        int r14 = r11.read(r13);     // Catch: Throwable -> L18
        if (r14 == (-1)) goto L27;
        r12.append(r13, 0, r14);     // Catch: Throwable -> L18
        goto L24
    L27:
        String r15 = r12.toString();     // Catch: Throwable -> L18
        r3.close();
        return r15;
    L8:
        r5 = false;
        goto L9
    }

    public static void updateEntity(HttpResponse r3, HttpEntity r4) throws IOException {
        Args.notNull(r3, "Response");
        consume(r3.getEntity());
        r3.setEntity(r4);
    }

    public static String toString(HttpEntity r3, Charset r4) throws IOException, ParseException {
        Args.notNull(r3, "Entity");
        ContentType r5 = ContentType.get(r3);     // Catch: UnsupportedCharsetException -> L5
    L8:
        if (r5 != null) goto L10;
        r5 = ContentType.DEFAULT_TEXT.withCharset(r4);
    L14:
        return toString(r3, r5);
    L10:
        if (r5.getCharset() != null) goto L14;
        r5 = r5.withCharset(r4);
    L5:
        e = move-exception;
        if (r4 == null) goto L16;
        r5 = null;
        goto L8
    L16:
        throw new UnsupportedEncodingException(e.getMessage());
    }

    public static String toString(HttpEntity r3, String r4) throws IOException, ParseException {
        if (r4 == null) goto L4;
        Charset r5 = Charset.forName(r4);
    L6:
        return toString(r3, r5);
    L4:
        r5 = null;
        goto L6
    }

    public static String toString(HttpEntity r3) throws IOException, ParseException {
        Args.notNull(r3, "Entity");
        return toString(r3, ContentType.get(r3));
    }
}
