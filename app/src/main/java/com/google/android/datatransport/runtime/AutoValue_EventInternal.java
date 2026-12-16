package com.google.android.datatransport.runtime;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_EventInternal extends EventInternal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f33054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EncodedPayload f33055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f33056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f33057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f33058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f33059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f33060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f33061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final byte[] f33062j;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.AutoValue_EventInternal$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends EventInternal.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f33063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f33064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private EncodedPayload f33065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f33066d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f33067e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map f33068f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f33069g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f33070h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f33071i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte[] f33072j;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal d() {
            String r3 = "";
            if (this.f33063a != null) goto L6;
            r3 = " transportName";
        L6:
            if (this.f33065c != null) goto L9;
            r3 = r3 + " encodedPayload";
        L9:
            if (this.f33066d != null) goto L12;
            r3 = r3 + " eventMillis";
        L12:
            if (this.f33067e != null) goto L15;
            r3 = r3 + " uptimeMillis";
        L15:
            if (this.f33068f != null) goto L18;
            r3 = r3 + " autoMetadata";
        L18:
            if (r3.isEmpty() == false) goto L22;
            return new AutoValue_EventInternal(this.f33063a, this.f33064b, this.f33065c, this.f33066d.longValue(), this.f33067e.longValue(), this.f33068f, this.f33069g, this.f33070h, this.f33071i, this.f33072j, null);
        L22:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        protected Map e() {
            Map r3 = this.f33068f;
            if (r3 == null) goto L6;
            return r3;
        L6:
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        protected EventInternal.Builder f(Map r3) {
            if (r3 == null) goto L6;
            this.f33068f = r3;
            return this;
        L6:
            throw new NullPointerException("Null autoMetadata");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder g(Integer r3) {
            this.f33064b = r3;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder h(EncodedPayload r3) {
            if (r3 == null) goto L6;
            this.f33065c = r3;
            return this;
        L6:
            throw new NullPointerException("Null encodedPayload");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder i(long r3) {
            this.f33066d = Long.valueOf(r3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder j(byte[] r3) {
            this.f33071i = r3;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder k(byte[] r3) {
            this.f33072j = r3;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder l(Integer r3) {
            this.f33069g = r3;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder m(String r3) {
            this.f33070h = r3;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder n(String r3) {
            if (r3 == null) goto L6;
            this.f33063a = r3;
            return this;
        L6:
            throw new NullPointerException("Null transportName");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder o(long r3) {
            this.f33067e = Long.valueOf(r3);
            return this;
        }
    }

    /* synthetic */ AutoValue_EventInternal(String r3, Integer r4, EncodedPayload r5, long r6, long r7, Map r8, Integer r9, String r10, byte[] r11, byte[] r12, AnonymousClass1 r13) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    protected Map c() {
        return this.f33058f;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public Integer d() {
        return this.f33054b;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public EncodedPayload e() {
        return this.f33055c;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof EventInternal) == false) goto L51;
        EventInternal r9 = (EventInternal) r8;
        if (this.f33053a.equals(r9.n()) == false) goto L51;
        Integer r3 = this.f33054b;
        if (r3 != null) goto L15;
        if (r9.d() != null) goto L51;
    L17:
        if (this.f33055c.equals(r9.e()) == false) goto L51;
        if (this.f33056d != r9.f()) goto L51;
        if (this.f33057e != r9.o()) goto L51;
        if (this.f33058f.equals(r9.c()) == false) goto L51;
        Integer r4 = this.f33059g;
        if (r4 != null) goto L30;
        if (r9.l() != null) goto L51;
    L31:
        String r5 = this.f33060h;
        if (r5 != null) goto L37;
        if (r9.m() != null) goto L51;
    L38:
        byte[] r6 = this.f33061i;
        boolean r7 = r9 instanceof AutoValue_EventInternal;
        if (r7 == false) goto L41;
        byte[] r10 = ((AutoValue_EventInternal) r9).f33061i;
    L43:
        if (Arrays.equals(r6, r10) == false) goto L51;
        byte[] r11 = this.f33062j;
        if (r7 == false) goto L47;
        byte[] r12 = ((AutoValue_EventInternal) r9).f33062j;
    L49:
        if (Arrays.equals(r11, r12) == false) goto L51;
        return true;
    L47:
        r12 = r9.h();
        goto L49
    L41:
        r10 = r9.g();
        goto L43
    L37:
        if (r5.equals(r9.m()) == false) goto L51;
    L30:
        if (r4.equals(r9.l()) == false) goto L51;
    L15:
        if (r3.equals(r9.d()) == true) goto L17;
    L51:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public long f() {
        return this.f33056d;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public byte[] g() {
        return this.f33061i;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public byte[] h() {
        return this.f33062j;
    }

    public int hashCode() {
        int r3 = (this.f33053a.hashCode() ^ 1000003) * 1000003;
        Integer r4 = this.f33054b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (((r3 ^ r6) * 1000003) ^ this.f33055c.hashCode()) * 1000003;
        long r8 = this.f33056d;
        int r9 = (r7 ^ ((int) (r8 ^ (r8 >>> 32)))) * 1000003;
        long r10 = this.f33057e;
        int r11 = (((r9 ^ ((int) (r10 ^ (r10 >>> 32)))) * 1000003) ^ this.f33058f.hashCode()) * 1000003;
        Integer r12 = this.f33059g;
        if (r12 != null) goto L9;
        int r13 = 0;
    L10:
        int r14 = (r11 ^ r13) * 1000003;
        String r15 = this.f33060h;
        if (r15 == null) goto L15;
        r5 = r15.hashCode();
    L15:
        return ((((r14 ^ r5) * 1000003) ^ Arrays.hashCode(this.f33061i)) * 1000003) ^ Arrays.hashCode(this.f33062j);
    L9:
        r13 = r12.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public Integer l() {
        return this.f33059g;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public String m() {
        return this.f33060h;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public String n() {
        return this.f33053a;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public long o() {
        return this.f33057e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f33053a + ", code=" + this.f33054b + ", encodedPayload=" + this.f33055c + ", eventMillis=" + this.f33056d + ", uptimeMillis=" + this.f33057e + ", autoMetadata=" + this.f33058f + ", productId=" + this.f33059g + ", pseudonymousId=" + this.f33060h + ", experimentIdsClear=" + Arrays.toString(this.f33061i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f33062j) + "}";
    }

    private AutoValue_EventInternal(String r3, Integer r4, EncodedPayload r5, long r6, long r7, Map r8, Integer r9, String r10, byte[] r11, byte[] r12) {
        this.f33053a = r3;
        this.f33054b = r4;
        this.f33055c = r5;
        this.f33056d = r6;
        this.f33057e = r7;
        this.f33058f = r8;
        this.f33059g = r9;
        this.f33060h = r10;
        this.f33061i = r11;
        this.f33062j = r12;
    }
}
