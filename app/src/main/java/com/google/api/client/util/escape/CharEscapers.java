package com.google.api.client.util.escape;

import java.net.URLDecoder;

/* JADX INFO: loaded from: classes4.dex */
public final class CharEscapers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Escaper f35612a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Escaper f35613b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Escaper f35614c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Escaper f35615d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Escaper f35616e = null;

    static {
        f35612a = new PercentEscaper("-_.*", true);
        f35613b = new PercentEscaper("-_.!~*'()@:$&,;=", false);
        f35614c = new PercentEscaper("-_.!~*'()@:$&,;=+/?", false);
        f35615d = new PercentEscaper("-_.!~*'():$&,;=", false);
        f35616e = new PercentEscaper("-_.!~*'()@:$,;/?:", false);
    }

    public static String a(String r3) {
        return URLDecoder.decode(r3, "UTF-8");
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public static String b(String r3) {
        return f35612a.a(r3);
    }

    public static String c(String r3) {
        return f35613b.a(r3);
    }

    public static String d(String r3) {
        return f35614c.a(r3);
    }

    public static String e(String r3) {
        return f35616e.a(r3);
    }

    public static String f(String r3) {
        return f35615d.a(r3);
    }
}
