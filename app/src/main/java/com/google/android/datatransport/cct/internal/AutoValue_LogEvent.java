package com.google.android.datatransport.cct.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_LogEvent extends LogEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f32930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f32931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComplianceData f32932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f32933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f32934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f32935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f32936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final NetworkConnectionInfo f32937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ExperimentIds f32938i;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_LogEvent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends LogEvent.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f32939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f32940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ComplianceData f32941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f32942d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f32943e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f32944f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Long f32945g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private NetworkConnectionInfo f32946h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ExperimentIds f32947i;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent a() {
            String r3 = "";
            if (this.f32939a != null) goto L6;
            r3 = " eventTimeMs";
        L6:
            if (this.f32942d != null) goto L9;
            r3 = r3 + " eventUptimeMs";
        L9:
            if (this.f32945g != null) goto L12;
            r3 = r3 + " timezoneOffsetSeconds";
        L12:
            if (r3.isEmpty() == false) goto L16;
            return new AutoValue_LogEvent(this.f32939a.longValue(), this.f32940b, this.f32941c, this.f32942d.longValue(), this.f32943e, this.f32944f, this.f32945g.longValue(), this.f32946h, this.f32947i, null);
        L16:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder b(ComplianceData r3) {
            this.f32941c = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder c(Integer r3) {
            this.f32940b = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder d(long r3) {
            this.f32939a = Long.valueOf(r3);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder e(long r3) {
            this.f32942d = Long.valueOf(r3);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder f(ExperimentIds r3) {
            this.f32947i = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder g(NetworkConnectionInfo r3) {
            this.f32946h = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        LogEvent.Builder h(byte[] r3) {
            this.f32943e = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        LogEvent.Builder i(String r3) {
            this.f32944f = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder j(long r3) {
            this.f32945g = Long.valueOf(r3);
            return this;
        }
    }

    /* synthetic */ AutoValue_LogEvent(long r3, Integer r4, ComplianceData r5, long r6, byte[] r7, String r8, long r9, NetworkConnectionInfo r11, ExperimentIds r12, AnonymousClass1 r13) {
        this(r3, r4, r5, r6, r7, r8, r9, r11, r12);
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public ComplianceData b() {
        return this.f32932c;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public Integer c() {
        return this.f32931b;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public long d() {
        return this.f32930a;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public long e() {
        return this.f32933d;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof LogEvent) == false) goto L55;
        LogEvent r9 = (LogEvent) r8;
        if (this.f32930a != r9.d()) goto L55;
        Integer r3 = this.f32931b;
        if (r3 != null) goto L15;
        if (r9.c() != null) goto L55;
    L16:
        ComplianceData r4 = this.f32932c;
        if (r4 != null) goto L22;
        if (r9.b() != null) goto L55;
    L24:
        if (this.f32933d != r9.e()) goto L55;
        byte[] r5 = this.f32934e;
        if ((r9 instanceof AutoValue_LogEvent) == false) goto L28;
        byte[] r6 = ((AutoValue_LogEvent) r9).f32934e;
    L30:
        if (Arrays.equals(r5, r6) == false) goto L55;
        String r7 = this.f32935f;
        if (r7 != null) goto L37;
        if (r9.i() != null) goto L55;
    L39:
        if (this.f32936g != r9.j()) goto L55;
        NetworkConnectionInfo r10 = this.f32937h;
        if (r10 != null) goto L46;
        if (r9.g() != null) goto L55;
    L47:
        ExperimentIds r11 = this.f32938i;
        if (r11 != null) goto L53;
        if (r9.f() != null) goto L55;
    L54:
        return true;
    L53:
        if (r11.equals(r9.f()) == false) goto L55;
    L46:
        if (r10.equals(r9.g()) == false) goto L55;
    L37:
        if (r7.equals(r9.i()) == false) goto L55;
    L28:
        r6 = r9.h();
        goto L30
    L22:
        if (r4.equals(r9.b()) == false) goto L55;
    L15:
        if (r3.equals(r9.c()) == true) goto L16;
    L55:
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public ExperimentIds f() {
        return this.f32938i;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public NetworkConnectionInfo g() {
        return this.f32937h;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public byte[] h() {
        return this.f32934e;
    }

    public int hashCode() {
        long r3 = this.f32930a;
        int r4 = (((int) (r3 ^ (r3 >>> 32))) ^ 1000003) * 1000003;
        Integer r5 = this.f32931b;
        int r6 = 0;
        if (r5 != null) goto L5;
        int r7 = 0;
    L6:
        int r8 = (r4 ^ r7) * 1000003;
        ComplianceData r9 = this.f32932c;
        if (r9 != null) goto L9;
        int r10 = 0;
    L10:
        long r11 = this.f32933d;
        int r12 = (((((r8 ^ r10) * 1000003) ^ ((int) (r11 ^ (r11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f32934e)) * 1000003;
        String r13 = this.f32935f;
        if (r13 != null) goto L13;
        int r14 = 0;
    L14:
        long r15 = this.f32936g;
        int r16 = (((r12 ^ r14) * 1000003) ^ ((int) ((r15 >>> 32) ^ r15))) * 1000003;
        NetworkConnectionInfo r17 = this.f32937h;
        if (r17 != null) goto L17;
        int r18 = 0;
    L18:
        int r19 = (r16 ^ r18) * 1000003;
        ExperimentIds r20 = this.f32938i;
        if (r20 == null) goto L23;
        r6 = r20.hashCode();
    L23:
        return r19 ^ r6;
    L17:
        r18 = r17.hashCode();
        goto L18
    L13:
        r14 = r13.hashCode();
        goto L14
    L9:
        r10 = r9.hashCode();
        goto L10
    L5:
        r7 = r5.hashCode();
        goto L6
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public String i() {
        return this.f32935f;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public long j() {
        return this.f32936g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f32930a + ", eventCode=" + this.f32931b + ", complianceData=" + this.f32932c + ", eventUptimeMs=" + this.f32933d + ", sourceExtension=" + Arrays.toString(this.f32934e) + ", sourceExtensionJsonProto3=" + this.f32935f + ", timezoneOffsetSeconds=" + this.f32936g + ", networkConnectionInfo=" + this.f32937h + ", experimentIds=" + this.f32938i + "}";
    }

    private AutoValue_LogEvent(long r3, Integer r4, ComplianceData r5, long r6, byte[] r7, String r8, long r9, NetworkConnectionInfo r11, ExperimentIds r12) {
        this.f32930a = r3;
        this.f32931b = r4;
        this.f32932c = r5;
        this.f32933d = r6;
        this.f32934e = r7;
        this.f32935f = r8;
        this.f32936g = r9;
        this.f32937h = r11;
        this.f32938i = r12;
    }
}
