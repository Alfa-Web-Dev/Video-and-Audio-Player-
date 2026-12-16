package com.mbridge.msdk.thrid.okhttp;

import cz.msebera.android.httpclient.client.cache.HeaderConstants;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f56236n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f56237o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f56238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f56239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f56240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f56241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f56242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f56243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f56244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f56245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f56246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f56247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f56248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f56249l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    String f56250m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f56251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f56252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f56253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f56254d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f56255e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f56256f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f56257g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f56258h;

        public a() {
            this.f56253c = -1;
            this.f56254d = -1;
            this.f56255e = -1;
        }

        public a a(int r3, TimeUnit r4) {
            if (r3 < 0) goto L10;
            long r5 = r4.toSeconds(r3);
            if (r5 <= 2147483647L) goto L6;
            int r6 = Integer.MAX_VALUE;
        L7:
            this.f56254d = r6;
            return this;
        L6:
            r6 = (int) r5;
            goto L7
        L10:
            throw new IllegalArgumentException("maxStale < 0: " + r3);
        }

        public a b() {
            this.f56251a = true;
            return this;
        }

        public a c() {
            this.f56256f = true;
            return this;
        }

        public c a() {
            return new c(this);
        }
    }

    static {
        f56236n = new a().b().a();
        f56237o = new a().c().a(Integer.MAX_VALUE, TimeUnit.SECONDS).a();
    }

    private c(boolean r3, boolean r4, int r5, int r6, boolean r7, boolean r8, boolean r9, int r10, int r11, boolean r12, boolean r13, boolean r14, @Nullable String r15) {
        this.f56238a = r3;
        this.f56239b = r4;
        this.f56240c = r5;
        this.f56241d = r6;
        this.f56242e = r7;
        this.f56243f = r8;
        this.f56244g = r9;
        this.f56245h = r10;
        this.f56246i = r11;
        this.f56247j = r12;
        this.f56248k = r13;
        this.f56249l = r14;
        this.f56250m = r15;
    }

    public static c a(r r23) {
        r r3 = r23;
        int r4 = r3.b();
        int r6 = 0;
        boolean r7 = true;
        String r8 = null;
        boolean r9 = false;
        boolean r10 = false;
        int r11 = -1;
        int r12 = -1;
        boolean r13 = false;
        boolean r14 = false;
        boolean r15 = false;
        int r16 = -1;
        int r17 = -1;
        boolean r18 = false;
        boolean r19 = false;
        boolean r20 = false;
    L3:
        if (r6 >= r4) goto L68;
        String r5 = r3.a(r6);
        String r21 = r3.b(r6);
        if (r5.equalsIgnoreCase("Cache-Control") == false) goto L10;
        if (r8 != null) goto L11;
        r8 = r21;
    L12:
        int r22 = 0;
    L14:
        if (r22 >= r21.length()) goto L67;
        int r24 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(r21, r22, "=,;");
        String r25 = r21.substring(r22, r24).trim();
        if (r24 != r21.length()) goto L18;
    L28:
        int r26 = r24 + 1;
        String r27 = null;
    L30:
        if (HeaderConstants.CACHE_CONTROL_NO_CACHE.equalsIgnoreCase(r25) == false) goto L34;
        r9 = true;
    L66:
        r22 = r26;
        goto L14
    L34:
        if (HeaderConstants.CACHE_CONTROL_NO_STORE.equalsIgnoreCase(r25) == false) goto L37;
        r10 = true;
        goto L66
    L37:
        if ("max-age".equalsIgnoreCase(r25) == false) goto L40;
        r11 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(r27, -1);
        goto L66
    L40:
        if ("s-maxage".equalsIgnoreCase(r25) == false) goto L43;
        r12 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(r27, -1);
        goto L66
    L43:
        if (HeaderConstants.PRIVATE.equalsIgnoreCase(r25) == false) goto L46;
        r13 = true;
        goto L66
    L46:
        if (HeaderConstants.PUBLIC.equalsIgnoreCase(r25) == false) goto L49;
        r14 = true;
        goto L66
    L49:
        if (HeaderConstants.CACHE_CONTROL_MUST_REVALIDATE.equalsIgnoreCase(r25) == false) goto L52;
        r15 = true;
        goto L66
    L52:
        if (HeaderConstants.CACHE_CONTROL_MAX_STALE.equalsIgnoreCase(r25) == false) goto L55;
        r16 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(r27, Integer.MAX_VALUE);
        goto L66
    L55:
        if (HeaderConstants.CACHE_CONTROL_MIN_FRESH.equalsIgnoreCase(r25) == false) goto L58;
        r17 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(r27, -1);
        goto L66
    L58:
        if ("only-if-cached".equalsIgnoreCase(r25) == false) goto L61;
        r18 = true;
        goto L66
    L61:
        if ("no-transform".equalsIgnoreCase(r25) == false) goto L64;
        r19 = true;
        goto L66
    L64:
        if ("immutable".equalsIgnoreCase(r25) == false) goto L66;
        r20 = true;
        goto L66
    L18:
        if (r21.charAt(r24) == ',') goto L28;
        if (r21.charAt(r24) == ';') goto L28;
        int r28 = com.mbridge.msdk.thrid.okhttp.internal.http.e.b(r21, r24 + 1);
        if (r28 < r21.length()) goto L25;
    L27:
        r26 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(r21, r28, ",;");
        r27 = r21.substring(r28, r26).trim();
        goto L30
    L25:
        if (r21.charAt(r28) != '\"') goto L27;
        int r29 = r28 + 1;
        int r30 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(r21, r29, "\"");
        r27 = r21.substring(r29, r30);
        r26 = r30 + 1;
    L67:
        r6 = r6 + 1;
        r3 = r23;
    L11:
        r7 = false;
        goto L12
    L10:
        if (r5.equalsIgnoreCase("Pragma") == false) goto L67;
    L68:
        if (r7 == true) goto L70;
        String r210 = null;
    L72:
        return new c(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r210);
    L70:
        r210 = r8;
        goto L72
    }

    public boolean b() {
        return this.f56242e;
    }

    public boolean c() {
        return this.f56243f;
    }

    public int d() {
        return this.f56240c;
    }

    public int e() {
        return this.f56245h;
    }

    public int f() {
        return this.f56246i;
    }

    public boolean g() {
        return this.f56244g;
    }

    public boolean h() {
        return this.f56238a;
    }

    public boolean i() {
        return this.f56239b;
    }

    public boolean j() {
        return this.f56247j;
    }

    public String toString() {
        String r3 = this.f56250m;
        if (r3 == null) goto L5;
        return r3;
    L5:
        String r4 = a();
        this.f56250m = r4;
        return r4;
    }

    c(a r3) {
        this.f56238a = r3.f56251a;
        this.f56239b = r3.f56252b;
        this.f56240c = r3.f56253c;
        this.f56241d = -1;
        this.f56242e = false;
        this.f56243f = false;
        this.f56244g = false;
        this.f56245h = r3.f56254d;
        this.f56246i = r3.f56255e;
        this.f56247j = r3.f56256f;
        this.f56248k = r3.f56257g;
        this.f56249l = r3.f56258h;
    }

    private String a() {
        StringBuilder r3 = new StringBuilder();
        if (this.f56238a == false) goto L6;
        r3.append("no-cache, ");
    L6:
        if (this.f56239b == false) goto L9;
        r3.append("no-store, ");
    L9:
        if (this.f56240c == (-1)) goto L12;
        r3.append("max-age=");
        r3.append(this.f56240c);
        r3.append(", ");
    L12:
        if (this.f56241d == (-1)) goto L15;
        r3.append("s-maxage=");
        r3.append(this.f56241d);
        r3.append(", ");
    L15:
        if (this.f56242e == false) goto L18;
        r3.append("private, ");
    L18:
        if (this.f56243f == false) goto L21;
        r3.append("public, ");
    L21:
        if (this.f56244g == false) goto L24;
        r3.append("must-revalidate, ");
    L24:
        if (this.f56245h == (-1)) goto L27;
        r3.append("max-stale=");
        r3.append(this.f56245h);
        r3.append(", ");
    L27:
        if (this.f56246i == (-1)) goto L30;
        r3.append("min-fresh=");
        r3.append(this.f56246i);
        r3.append(", ");
    L30:
        if (this.f56247j == false) goto L33;
        r3.append("only-if-cached, ");
    L33:
        if (this.f56248k == false) goto L36;
        r3.append("no-transform, ");
    L36:
        if (this.f56249l == false) goto L39;
        r3.append("immutable, ");
    L39:
        if (r3.length() != 0) goto L42;
        return "";
    L42:
        r3.delete(r3.length() - 2, r3.length());
        return r3.toString();
    }
}
