package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_AndroidClientInfo extends AndroidClientInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f32889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f32891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f32892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f32893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f32894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f32895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f32896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f32897i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f32898j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f32899k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f32900l;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_AndroidClientInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends AndroidClientInfo.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f32901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f32902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f32903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f32904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f32905e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f32906f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f32907g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f32908h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f32909i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f32910j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f32911k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f32912l;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo a() {
            return new AutoValue_AndroidClientInfo(this.f32901a, this.f32902b, this.f32903c, this.f32904d, this.f32905e, this.f32906f, this.f32907g, this.f32908h, this.f32909i, this.f32910j, this.f32911k, this.f32912l, null);
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder b(String r3) {
            this.f32912l = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder c(String r3) {
            this.f32910j = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder d(String r3) {
            this.f32904d = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder e(String r3) {
            this.f32908h = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder f(String r3) {
            this.f32903c = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder g(String r3) {
            this.f32909i = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder h(String r3) {
            this.f32907g = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder i(String r3) {
            this.f32911k = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder j(String r3) {
            this.f32902b = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder k(String r3) {
            this.f32906f = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder l(String r3) {
            this.f32905e = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo.Builder
        public AndroidClientInfo.Builder m(Integer r3) {
            this.f32901a = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_AndroidClientInfo(Integer r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, String r14, AnonymousClass1 r15) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public String b() {
        return this.f32900l;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public String c() {
        return this.f32898j;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public String d() {
        return this.f32892d;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public String e() {
        return this.f32896h;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AndroidClientInfo) == false) goto L92;
        AndroidClientInfo r6 = (AndroidClientInfo) r5;
        Integer r3 = this.f32889a;
        if (r3 != null) goto L13;
        if (r6.m() != null) goto L92;
    L14:
        String r4 = this.f32890b;
        if (r4 != null) goto L20;
        if (r6.j() != null) goto L92;
    L21:
        String r7 = this.f32891c;
        if (r7 != null) goto L27;
        if (r6.f() != null) goto L92;
    L28:
        String r8 = this.f32892d;
        if (r8 != null) goto L34;
        if (r6.d() != null) goto L92;
    L35:
        String r9 = this.f32893e;
        if (r9 != null) goto L41;
        if (r6.l() != null) goto L92;
    L42:
        String r10 = this.f32894f;
        if (r10 != null) goto L48;
        if (r6.k() != null) goto L92;
    L49:
        String r11 = this.f32895g;
        if (r11 != null) goto L55;
        if (r6.h() != null) goto L92;
    L56:
        String r12 = this.f32896h;
        if (r12 != null) goto L62;
        if (r6.e() != null) goto L92;
    L63:
        String r13 = this.f32897i;
        if (r13 != null) goto L69;
        if (r6.g() != null) goto L92;
    L70:
        String r14 = this.f32898j;
        if (r14 != null) goto L76;
        if (r6.c() != null) goto L92;
    L77:
        String r15 = this.f32899k;
        if (r15 != null) goto L83;
        if (r6.i() != null) goto L92;
    L84:
        String r16 = this.f32900l;
        if (r16 != null) goto L90;
        if (r6.b() != null) goto L92;
    L91:
        return true;
    L90:
        if (r16.equals(r6.b()) == false) goto L92;
    L83:
        if (r15.equals(r6.i()) == false) goto L92;
    L76:
        if (r14.equals(r6.c()) == false) goto L92;
    L69:
        if (r13.equals(r6.g()) == false) goto L92;
    L62:
        if (r12.equals(r6.e()) == false) goto L92;
    L55:
        if (r11.equals(r6.h()) == false) goto L92;
    L48:
        if (r10.equals(r6.k()) == false) goto L92;
    L41:
        if (r9.equals(r6.l()) == false) goto L92;
    L34:
        if (r8.equals(r6.d()) == false) goto L92;
    L27:
        if (r7.equals(r6.f()) == false) goto L92;
    L20:
        if (r4.equals(r6.j()) == false) goto L92;
    L13:
        if (r3.equals(r6.m()) == true) goto L14;
    L92:
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public String f() {
        return this.f32891c;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public String g() {
        return this.f32897i;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public String h() {
        return this.f32895g;
    }

    public int hashCode() {
        Integer r3 = this.f32889a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = (r5 ^ 1000003) * 1000003;
        String r7 = this.f32890b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 ^ r8) * 1000003;
        String r10 = this.f32891c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 ^ r11) * 1000003;
        String r13 = this.f32892d;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 ^ r14) * 1000003;
        String r16 = this.f32893e;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 ^ r17) * 1000003;
        String r19 = this.f32894f;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 ^ r20) * 1000003;
        String r22 = this.f32895g;
        if (r22 != null) goto L29;
        int r23 = 0;
    L30:
        int r24 = (r21 ^ r23) * 1000003;
        String r25 = this.f32896h;
        if (r25 != null) goto L33;
        int r26 = 0;
    L34:
        int r27 = (r24 ^ r26) * 1000003;
        String r28 = this.f32897i;
        if (r28 != null) goto L37;
        int r29 = 0;
    L38:
        int r30 = (r27 ^ r29) * 1000003;
        String r31 = this.f32898j;
        if (r31 != null) goto L41;
        int r32 = 0;
    L42:
        int r33 = (r30 ^ r32) * 1000003;
        String r34 = this.f32899k;
        if (r34 != null) goto L45;
        int r35 = 0;
    L46:
        int r36 = (r33 ^ r35) * 1000003;
        String r37 = this.f32900l;
        if (r37 == null) goto L51;
        r4 = r37.hashCode();
    L51:
        return r36 ^ r4;
    L45:
        r35 = r34.hashCode();
        goto L46
    L41:
        r32 = r31.hashCode();
        goto L42
    L37:
        r29 = r28.hashCode();
        goto L38
    L33:
        r26 = r25.hashCode();
        goto L34
    L29:
        r23 = r22.hashCode();
        goto L30
    L25:
        r20 = r19.hashCode();
        goto L26
    L21:
        r17 = r16.hashCode();
        goto L22
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public String i() {
        return this.f32899k;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public String j() {
        return this.f32890b;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public String k() {
        return this.f32894f;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public String l() {
        return this.f32893e;
    }

    @Override // com.google.android.datatransport.cct.internal.AndroidClientInfo
    public Integer m() {
        return this.f32889a;
    }

    public String toString() {
        return "AndroidClientInfo{sdkVersion=" + this.f32889a + ", model=" + this.f32890b + ", hardware=" + this.f32891c + ", device=" + this.f32892d + ", product=" + this.f32893e + ", osBuild=" + this.f32894f + ", manufacturer=" + this.f32895g + ", fingerprint=" + this.f32896h + ", locale=" + this.f32897i + ", country=" + this.f32898j + ", mccMnc=" + this.f32899k + ", applicationBuild=" + this.f32900l + "}";
    }

    private AutoValue_AndroidClientInfo(Integer r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, String r14) {
        this.f32889a = r3;
        this.f32890b = r4;
        this.f32891c = r5;
        this.f32892d = r6;
        this.f32893e = r7;
        this.f32894f = r8;
        this.f32895g = r9;
        this.f32896h = r10;
        this.f32897i = r11;
        this.f32898j = r12;
        this.f32899k = r13;
        this.f32900l = r14;
    }
}
