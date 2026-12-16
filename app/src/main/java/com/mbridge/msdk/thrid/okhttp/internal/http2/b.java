package com.mbridge.msdk.thrid.okhttp.internal.http2;

/* JADX INFO: loaded from: classes5.dex */
public final enum b extends Enum<b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f56497b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f56498c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f56499d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f56500e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f56501f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f56502g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f56503h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f56504i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f56505j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f56506k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f56507l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ b[] f56508m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56509a;

    static {
        b r3 = new b("NO_ERROR", 0, 0);
        f56497b = r3;
        b r4 = new b("PROTOCOL_ERROR", 1, 1);
        f56498c = r4;
        b r5 = new b("INTERNAL_ERROR", 2, 2);
        f56499d = r5;
        b r6 = new b("FLOW_CONTROL_ERROR", 3, 3);
        f56500e = r6;
        b r7 = new b("REFUSED_STREAM", 4, 7);
        f56501f = r7;
        b r8 = new b("CANCEL", 5, 8);
        f56502g = r8;
        b r9 = new b("COMPRESSION_ERROR", 6, 9);
        f56503h = r9;
        b r10 = new b("CONNECT_ERROR", 7, 10);
        f56504i = r10;
        b r11 = new b("ENHANCE_YOUR_CALM", 8, 11);
        f56505j = r11;
        b r12 = new b("INADEQUATE_SECURITY", 9, 12);
        f56506k = r12;
        b r13 = new b("HTTP_1_1_REQUIRED", 10, 13);
        f56507l = r13;
        f56508m = new b[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13};
    }

    private b(String r3, int r4, int r5) {
        super(r3, r4);
        this.f56509a = r5;
    }

    public static b a(int r5) {
        b[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L8;
        b r7 = r3[r6];
        if (r7.f56509a == r5) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L8:
        return null;
    }

    public static b valueOf(String r3) {
        return (b) Enum.valueOf(b.class, r3);
    }

    public static b[] values() {
        return (b[]) f56508m.clone();
    }
}
