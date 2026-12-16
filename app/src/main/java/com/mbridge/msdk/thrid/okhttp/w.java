package com.mbridge.msdk.thrid.okhttp;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final enum w extends Enum<w> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f56842b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f56843c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f56844d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f56845e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w f56846f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w f56847g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ w[] f56848h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56849a;

    static {
        w r3 = new w("HTTP_1_0", 0, "http/1.0");
        f56842b = r3;
        w r4 = new w("HTTP_1_1", 1, "http/1.1");
        f56843c = r4;
        w r5 = new w("SPDY_3", 2, "spdy/3.1");
        f56844d = r5;
        w r6 = new w("HTTP_2", 3, "h2");
        f56845e = r6;
        w r7 = new w("H2_PRIOR_KNOWLEDGE", 4, "h2_prior_knowledge");
        f56846f = r7;
        w r8 = new w("QUIC", 5, "quic");
        f56847g = r8;
        f56848h = new w[]{r3, r4, r5, r6, r7, r8};
    }

    private w(String r3, int r4, String r5) {
        super(r3, r4);
        this.f56849a = r5;
    }

    public static w a(String r3) throws IOException {
        w r4 = f56842b;
        if (r3.equals(r4.f56849a) == false) goto L5;
        return r4;
    L5:
        w r5 = f56843c;
        if (r3.equals(r5.f56849a) == false) goto L8;
        return r5;
    L8:
        w r6 = f56846f;
        if (r3.equals(r6.f56849a) == false) goto L11;
        return r6;
    L11:
        w r7 = f56845e;
        if (r3.equals(r7.f56849a) == false) goto L14;
        return r7;
    L14:
        w r8 = f56844d;
        if (r3.equals(r8.f56849a) == false) goto L17;
        return r8;
    L17:
        w r9 = f56847g;
        if (r3.equals(r9.f56849a) == false) goto L21;
        return r9;
    L21:
        throw new IOException("Unexpected protocol: " + r3);
    }

    public static w valueOf(String r3) {
        return (w) Enum.valueOf(w.class, r3);
    }

    public static w[] values() {
        return (w[]) f56848h.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f56849a;
    }
}
