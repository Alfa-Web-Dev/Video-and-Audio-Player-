package org.apache.http.client.utils;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.Stack;
import org.apache.http.HttpHost;
import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class URIUtils {
    private URIUtils() {
    }

    public static URI createURI(String r3, String r4, int r5, String r6, String r7, String r8) throws URISyntaxException {
        StringBuilder r9 = new StringBuilder();
        if (r4 == null) goto L9;
        if (r3 == null) goto L6;
        r9.append(r3);
        r9.append("://");
    L6:
        r9.append(r4);
        if (r5 <= 0) goto L9;
        r9.append(':');
        r9.append(r5);
    L9:
        if (r6 != null) goto L11;
    L12:
        r9.append('/');
    L13:
        if (r6 == null) goto L15;
        r9.append(r6);
    L15:
        if (r7 == null) goto L17;
        r9.append('?');
        r9.append(r7);
    L17:
        if (r8 == null) goto L20;
        r9.append('#');
        r9.append(r8);
    L20:
        return new URI(r9.toString());
    L11:
        if (r6.startsWith("/") == true) goto L13;
        goto L12
    }

    public static HttpHost extractHost(URI r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if (r6.isAbsolute() == false) goto L28;
        int r3 = r6.getPort();
        String r4 = r6.getHost();
        if (r4 != null) goto L24;
        r4 = r6.getAuthority();
        if (r4 == null) goto L24;
        int r5 = r4.indexOf(64);
        if (r5 < 0) goto L17;
        int r7 = r5 + 1;
        if (r4.length() <= r7) goto L16;
        r4 = r4.substring(r7);
        goto L17
    L16:
        r4 = null;
    L17:
        if (r4 == null) goto L24;
        int r8 = r4.indexOf(58);
        if (r8 < 0) goto L24;
        int r9 = r8 + 1;
        if (r9 >= r4.length()) goto L23;
        r3 = Integer.parseInt(r4.substring(r9));
    L23:
        r4 = r4.substring(0, r8);
    L24:
        String r10 = r6.getScheme();
        if (r4 != null) goto L27;
        return null;
    L27:
        return new HttpHost(r4, r3, r10);
    L28:
        return null;
    }

    private static String normalizePath(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = 0;
    L7:
        if (r4 >= r3.length()) goto L13;
        if (r3.charAt(r4) != '/') goto L13;
        r4 = r4 + 1;
    L13:
        if (r4 > 1) goto L15;
        return r3;
    L15:
        return r3.substring(r4 - 1);
    }

    private static URI removeDotSegments(URI r10) {
        String r3 = r10.getPath();
        if (r3 != null) goto L5;
    L31:
        return r10;
    L5:
        if (r3.indexOf("/.") == (-1)) goto L31;
        String[] r4 = r3.split("/");
        Stack r5 = new Stack();
        int r6 = 0;
    L9:
        if (r6 >= r4.length) goto L22;
        if (r4[r6].length() == 0) goto L21;
        if (".".equals(r4[r6]) == true) goto L21;
        if ("..".equals(r4[r6]) == true) goto L18;
        r5.push(r4[r6]);
        goto L21
    L18:
        if (r5.isEmpty() == true) goto L21;
        r5.pop();
    L21:
        r6 = r6 + 1;
        goto L9
    L22:
        StringBuilder r7 = new StringBuilder();
        Iterator r8 = r5.iterator();
    L24:
        if (r8.hasNext() == false) goto L32;
        String r9 = (String) r8.next();
        r7.append('/');
        r7.append(r9);
        goto L24
    L32:
        return new URI(r10.getScheme(), r10.getAuthority(), r7.toString(), r10.getQuery(), r10.getFragment());
    L28:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static URI resolve(URI r3, String r4) {
        return resolve(r3, URI.create(r4));
    }

    private static URI resolveReferenceStartingWithQueryString(URI r3, URI r4) {
        String r5 = r3.toString();
        if (r5.indexOf(63) <= (-1)) goto L6;
        r5 = r5.substring(0, r5.indexOf(63));
    L6:
        return URI.create(r5 + r4.toString());
    }

    public static URI rewriteURI(URI r7, HttpHost r8, boolean r9) throws URISyntaxException {
        if (r7 == null) goto L18;
        String r3 = null;
        if (r8 == null) goto L11;
        String r4 = r8.getSchemeName();
        String r5 = r8.getHostName();
        int r6 = r8.getPort();
        String r10 = normalizePath(r7.getRawPath());
        String r11 = r7.getRawQuery();
        if (r9 == true) goto L10;
        r3 = r7.getRawFragment();
    L10:
        return createURI(r4, r5, r6, r10, r11, r3);
    L11:
        String r12 = normalizePath(r7.getRawPath());
        String r13 = r7.getRawQuery();
        if (r9 == true) goto L16;
        r3 = r7.getRawFragment();
    L16:
        return createURI(null, null, -1, r12, r13, r3);
    L18:
        throw new IllegalArgumentException("URI may nor be null");
    }

    public static URI resolve(URI r3, URI r4) {
        if (r3 == null) goto L22;
        if (r4 == null) goto L20;
        String r5 = r4.toString();
        if (r5.startsWith("?") == false) goto L9;
        return resolveReferenceStartingWithQueryString(r3, r4);
    L9:
        if (r5.length() != 0) goto L11;
        boolean r6 = true;
    L12:
        if (r6 == false) goto L14;
        r4 = URI.create("#");
    L14:
        URI r7 = r3.resolve(r4);
        if (r6 == false) goto L18;
        String r8 = r7.toString();
        r7 = URI.create(r8.substring(0, r8.indexOf(35)));
    L18:
        return removeDotSegments(r7);
    L11:
        r6 = false;
        goto L12
    L20:
        throw new IllegalArgumentException("Reference URI may nor be null");
    L22:
        throw new IllegalArgumentException("Base URI may nor be null");
    }

    public static URI rewriteURI(URI r3, HttpHost r4) throws URISyntaxException {
        return rewriteURI(r3, r4, false);
    }
}
