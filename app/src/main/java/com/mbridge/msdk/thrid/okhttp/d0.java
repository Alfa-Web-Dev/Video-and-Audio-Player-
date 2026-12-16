package com.mbridge.msdk.thrid.okhttp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final enum d0 extends Enum<d0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f56262b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f56263c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d0 f56264d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d0 f56265e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d0 f56266f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ d0[] f56267g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f56268a;

    static {
        d0 r3 = new d0("TLS_1_3", 0, "TLSv1.3");
        f56262b = r3;
        d0 r4 = new d0("TLS_1_2", 1, "TLSv1.2");
        f56263c = r4;
        d0 r5 = new d0("TLS_1_1", 2, "TLSv1.1");
        f56264d = r5;
        d0 r6 = new d0("TLS_1_0", 3, "TLSv1");
        f56265e = r6;
        d0 r7 = new d0("SSL_3_0", 4, "SSLv3");
        f56266f = r7;
        f56267g = new d0[]{r3, r4, r5, r6, r7};
    }

    private d0(String r3, int r4, String r5) {
        super(r3, r4);
        this.f56268a = r5;
    }

    public static d0 a(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -503070503: goto L22;
            case -503070502: goto L18;
            case -503070501: goto L14;
            case 79201641: goto L10;
            case 79923350: goto L6;
            default: goto L25;
        };
    L25:
        switch(r4) {
            case 0: goto L37;
            case 1: goto L35;
            case 2: goto L33;
            case 3: goto L31;
            case 4: goto L29;
            default: goto L27;
        };
    L27:
        throw new IllegalArgumentException("Unexpected TLS version: " + r3);
    L29:
        return f56265e;
    L31:
        return f56266f;
    L33:
        return f56262b;
    L35:
        return f56263c;
    L37:
        return f56264d;
    L6:
        if (r3.equals("TLSv1") == false) goto L25;
        r4 = 4;
        goto L25
    L10:
        if (r3.equals("SSLv3") == false) goto L25;
        r4 = 3;
        goto L25
    L14:
        if (r3.equals("TLSv1.3") == false) goto L25;
        r4 = 2;
        goto L25
    L18:
        if (r3.equals("TLSv1.2") == false) goto L25;
        r4 = 1;
        goto L25
    L22:
        if (r3.equals("TLSv1.1") == false) goto L25;
        r4 = 0;
        goto L25
    }

    public static d0 valueOf(String r3) {
        return (d0) Enum.valueOf(d0.class, r3);
    }

    public static d0[] values() {
        return (d0[]) f56267g.clone();
    }

    public String d() {
        return this.f56268a;
    }

    static List<d0> a(String... r4) {
        ArrayList r3 = new ArrayList(r4.length);
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L6;
        r3.add(a(r4[r6]));
        r6 = r6 + 1;
        goto L3
    L6:
        return Collections.unmodifiableList(r3);
    }
}
