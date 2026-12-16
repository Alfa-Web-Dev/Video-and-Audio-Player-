package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Device extends CrashlyticsReport.Session.Event.Device {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Double f42637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f42639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f42640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f42641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f42642f;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Device$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.Device.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Double f42643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f42644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f42645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f42646d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f42647e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f42648f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte f42649g;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device a() {
            if (this.f42649g == 31) goto L22;
            StringBuilder r3 = new StringBuilder();
            if ((this.f42649g & 1) != 0) goto L8;
            r3.append(" batteryVelocity");
        L8:
            if ((this.f42649g & 2) != 0) goto L11;
            r3.append(" proximityOn");
        L11:
            if ((this.f42649g & 4) != 0) goto L14;
            r3.append(" orientation");
        L14:
            if ((this.f42649g & 8) != 0) goto L17;
            r3.append(" ramUsed");
        L17:
            if ((this.f42649g & 16) != 0) goto L20;
            r3.append(" diskUsed");
        L20:
            throw new IllegalStateException("Missing required properties:" + r3);
        L22:
            return new AutoValue_CrashlyticsReport_Session_Event_Device(this.f42643a, this.f42644b, this.f42645c, this.f42646d, this.f42647e, this.f42648f, null);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder b(Double r3) {
            this.f42643a = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder c(int r3) {
            this.f42644b = r3;
            this.f42649g = (byte) (this.f42649g | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder d(long r3) {
            this.f42648f = r3;
            this.f42649g = (byte) (this.f42649g | 16);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder e(int r3) {
            this.f42646d = r3;
            this.f42649g = (byte) (this.f42649g | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder f(boolean r3) {
            this.f42645c = r3;
            this.f42649g = (byte) (this.f42649g | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder g(long r3) {
            this.f42647e = r3;
            this.f42649g = (byte) (this.f42649g | 8);
            return this;
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_Device(Double r3, int r4, boolean r5, int r6, long r7, long r8, AnonymousClass1 r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public Double b() {
        return this.f42637a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public int c() {
        return this.f42638b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public long d() {
        return this.f42642f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public int e() {
        return this.f42640d;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof CrashlyticsReport.Session.Event.Device) == false) goto L25;
        CrashlyticsReport.Session.Event.Device r9 = (CrashlyticsReport.Session.Event.Device) r8;
        Double r3 = this.f42637a;
        if (r3 != null) goto L13;
        if (r9.b() != null) goto L25;
    L15:
        if (this.f42638b != r9.c()) goto L25;
        if (this.f42639c != r9.g()) goto L25;
        if (this.f42640d != r9.e()) goto L25;
        if (this.f42641e != r9.f()) goto L25;
        if (this.f42642f != r9.d()) goto L25;
        return true;
    L13:
        if (r3.equals(r9.b()) == true) goto L15;
    L25:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public long f() {
        return this.f42641e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public boolean g() {
        return this.f42639c;
    }

    public int hashCode() {
        Double r3 = this.f42637a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L6:
        int r5 = (((r4 ^ 1000003) * 1000003) ^ this.f42638b) * 1000003;
        if (this.f42639c == false) goto L9;
        int r6 = 1231;
    L10:
        int r7 = (((r5 ^ r6) * 1000003) ^ this.f42640d) * 1000003;
        long r8 = this.f42641e;
        long r9 = this.f42642f;
        return ((r7 ^ ((int) (r8 ^ (r8 >>> 32)))) * 1000003) ^ ((int) (r9 ^ (r9 >>> 32)));
    L9:
        r6 = 1237;
        goto L10
    L5:
        r4 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f42637a + ", batteryVelocity=" + this.f42638b + ", proximityOn=" + this.f42639c + ", orientation=" + this.f42640d + ", ramUsed=" + this.f42641e + ", diskUsed=" + this.f42642f + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Device(Double r3, int r4, boolean r5, int r6, long r7, long r8) {
        this.f42637a = r3;
        this.f42638b = r4;
        this.f42639c = r5;
        this.f42640d = r6;
        this.f42641e = r7;
        this.f42642f = r8;
    }
}
