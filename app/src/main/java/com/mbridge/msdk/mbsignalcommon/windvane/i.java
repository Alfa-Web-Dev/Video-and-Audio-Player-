package com.mbridge.msdk.mbsignalcommon.windvane;

import android.net.Uri;
import android.text.TextUtils;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f55007a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f55008b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f55009c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f55010d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f55011e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Map<String, String> f55012f;

    static {
        f55007a = new String[]{"wv_hybrid:", "mraid:", "ssp:", "mvb_hybrid:"};
        f55008b = Pattern.compile("hybrid://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        f55009c = Pattern.compile("mraid://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        f55010d = Pattern.compile("ssp://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        f55011e = Pattern.compile("mv://(.+?):(.+?)/(.+?)(\\?(.*?))?");
        f55012f = new HashMap();
        d[] r3 = d.values();
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        d r6 = r3[r5];
        f55012f.put(r6.h(), r6.g());
        r5 = r5 + 1;
        goto L3
    }

    public static String a(String r10) {
        char[] r3 = {'\'', TokenParser.ESCAPE};
        StringBuffer r4 = new StringBuffer(1000);
        r4.setLength(0);
        int r5 = 0;
    L4:
        if (r5 >= r10.length()) goto L23;
        char r6 = r10.charAt(r5);
        if (r6 <= 255) goto L14;
        r4.append("\\u");
        String r7 = Integer.toHexString(r6 >>> '\b').toUpperCase();
        if (r7.length() != 1) goto L10;
        r4.append("0");
    L10:
        r4.append(r7);
        String r8 = Integer.toHexString(r6 & 255).toUpperCase();
        if (r8.length() != 1) goto L13;
        r4.append("0");
    L13:
        r4.append(r8);
    L21:
        r5 = r5 + 1;
        goto L4
    L14:
        int r9 = 0;
    L15:
        if (r9 >= 2) goto L20;
        if (r3[r9] == r6) goto L18;
        r9 = r9 + 1;
        goto L15
    L18:
        r4.append("\\" + r6);
        goto L21
    L20:
        r4.append(r6);
        goto L21
    L23:
        return new String(r4);
    }

    public static String b(String r3) {
        String r4 = d(r3);
        String r5 = f55012f.get(r4);
        if (r5 != null) goto L6;
        return "";
    L6:
        return r5;
    }

    public static Pattern c(String r3) {
        if ("wv_hybrid:".equals(r3) == false) goto L7;
        return f55011e;
    L7:
        if ("mraid:".equals(r3) == false) goto L11;
        return f55009c;
    L11:
        if ("ssp:".equals(r3) == false) goto L15;
        return f55010d;
    L15:
        if ("mvb_hybrid:".equals(r3) == true) goto L17;
        return null;
    L17:
        return f55011e;
    }

    public static String d(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "";
    L5:
        String r4 = Uri.parse(r3).getPath();
        if (r4 == null) goto L11;
        int r5 = r4.lastIndexOf(".");
        if (r5 == (-1)) goto L11;
        return r4.substring(r5 + 1);
    L11:
        return "";
    }

    public static boolean e(String r3) {
        return b(r3).startsWith("image");
    }

    public static boolean f(String r5) {
        String[] r3 = f55007a;
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        if (r3[r6].equals(r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }
}
