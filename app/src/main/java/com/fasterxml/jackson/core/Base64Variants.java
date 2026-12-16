package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes3.dex */
public final class Base64Variants {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Base64Variant f31749a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Base64Variant f31750b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Base64Variant f31751c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Base64Variant f31752d = null;

    static {
        Base64Variant r3 = new Base64Variant("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, '=', 76);
        f31749a = r3;
        f31750b = new Base64Variant(r3, "MIME-NO-LINEFEEDS", Integer.MAX_VALUE);
        f31751c = new Base64Variant(r3, "PEM", true, '=', 64);
        StringBuffer r4 = new StringBuffer("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        r4.setCharAt(r4.indexOf("+"), '-');
        r4.setCharAt(r4.indexOf("/"), '_');
        f31752d = new Base64Variant("MODIFIED-FOR-URL", r4.toString(), false, 0, Integer.MAX_VALUE);
    }

    public static Base64Variant a(String r3) {
        Base64Variant r4 = f31749a;
        if (r4.f31745d.equals(r3) == false) goto L5;
        return r4;
    L5:
        Base64Variant r5 = f31750b;
        if (r5.f31745d.equals(r3) == false) goto L8;
        return r5;
    L8:
        Base64Variant r6 = f31751c;
        if (r6.f31745d.equals(r3) == false) goto L11;
        return r6;
    L11:
        Base64Variant r7 = f31752d;
        if (r7.f31745d.equals(r3) == false) goto L14;
        return r7;
    L14:
        if (r3 != null) goto L16;
        String r8 = "<null>";
    L18:
        throw new IllegalArgumentException("No Base64Variant with name " + r8);
    L16:
        r8 = "'" + r3 + "'";
        goto L18
    }
}
