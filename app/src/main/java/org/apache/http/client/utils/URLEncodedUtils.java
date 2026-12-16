package org.apache.http.client.utils;

import java.io.IOException;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.annotation.Immutable;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class URLEncodedUtils {
    public static final String CONTENT_TYPE = "application/x-www-form-urlencoded";
    private static final String NAME_VALUE_SEPARATOR = "=";
    private static final String PARAMETER_SEPARATOR = "&";

    public URLEncodedUtils() {
    }

    private static String decode(String r3, String r4) {
        if (r4 != null) goto L10;
        r4 = "ISO-8859-1";
    L10:
        return URLDecoder.decode(r3, r4);
    L7:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    private static String encode(String r3, String r4) {
        if (r4 != null) goto L10;
        r4 = "ISO-8859-1";
    L10:
        return URLEncoder.encode(r3, r4);
    L7:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static String format(List<? extends NameValuePair> r4, String r5) {
        StringBuilder r3 = new StringBuilder();
        Iterator<? extends NameValuePair> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L14;
        NameValuePair r7 = r6.next();
        String r8 = encode(r7.getName(), r5);
        String r9 = r7.getValue();
        if (r9 == null) goto L8;
        String r10 = encode(r9, r5);
    L10:
        if (r3.length() <= 0) goto L12;
        r3.append(PARAMETER_SEPARATOR);
    L12:
        r3.append(r8);
        r3.append(NAME_VALUE_SEPARATOR);
        r3.append(r10);
        goto L4
    L8:
        r10 = "";
        goto L10
    L14:
        return r3.toString();
    }

    public static boolean isEncoded(HttpEntity r3) {
        Header r4 = r3.getContentType();
        if (r4 == null) goto L8;
        HeaderElement[] r5 = r4.getElements();
        if (r5.length <= 0) goto L8;
        return r5[0].getName().equalsIgnoreCase("application/x-www-form-urlencoded");
    L8:
        return false;
    }

    public static List<NameValuePair> parse(URI r3, String r4) {
        List<NameValuePair> r5 = Collections.EMPTY_LIST;
        String r6 = r3.getRawQuery();
        if (r6 != null) goto L5;
        return r5;
    L5:
        if (r6.length() <= 0) goto L9;
        ArrayList r7 = new ArrayList();
        parse(r7, new Scanner(r6), r4);
        return r7;
    L9:
        return r5;
    }

    public static List<NameValuePair> parse(HttpEntity r5) throws IOException {
        List<NameValuePair> r3 = Collections.EMPTY_LIST;
        Header r4 = r5.getContentType();
        String r6 = null;
        if (r4 == null) goto L10;
        HeaderElement[] r7 = r4.getElements();
        if (r7.length <= 0) goto L10;
        HeaderElement r8 = r7[0];
        String r9 = r8.getName();
        NameValuePair r10 = r8.getParameterByName("charset");
        if (r10 == null) goto L9;
        r6 = r10.getValue();
    L9:
        String r11 = r6;
        r6 = r9;
    L11:
        if (r6 != null) goto L13;
        return r3;
    L13:
        if (r6.equalsIgnoreCase("application/x-www-form-urlencoded") == false) goto L21;
        String r12 = EntityUtils.toString(r5, "ASCII");
        if (r12 != null) goto L17;
        return r3;
    L17:
        if (r12.length() <= 0) goto L23;
        ArrayList r13 = new ArrayList();
        parse(r13, new Scanner(r12), r11);
        return r13;
    L23:
        return r3;
    L21:
        return r3;
    L10:
        r11 = null;
        goto L11
    }

    public static void parse(List<NameValuePair> r4, Scanner r5, String r6) {
        r5.useDelimiter(PARAMETER_SEPARATOR);
    L4:
        if (r5.hasNext() == false) goto L16;
        String[] r3 = r5.next().split(NAME_VALUE_SEPARATOR);
        if (r3.length == 0) goto L15;
        if (r3.length > 2) goto L15;
        String r7 = decode(r3[0], r6);
        if (r3.length != 2) goto L12;
        String r8 = decode(r3[1], r6);
    L13:
        r4.add(new BasicNameValuePair(r7, r8));
        goto L4
    L12:
        r8 = null;
    L15:
        throw new IllegalArgumentException("bad parameter");
    }
}
