package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Device extends CrashlyticsReport.Session.Device {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f42529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f42530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f42531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f42532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f42533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f42534i;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Device$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Device.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f42535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f42537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f42538d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f42539e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f42540f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f42541g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f42542h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f42543i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte f42544j;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device a() {
            if (this.f42544j != 63) goto L13;
            String r4 = this.f42536b;
            if (r4 == null) goto L13;
            String r12 = this.f42542h;
            if (r12 == null) goto L13;
            String r13 = this.f42543i;
            if (r13 == null) goto L13;
            return new AutoValue_CrashlyticsReport_Session_Device(this.f42535a, r4, this.f42537c, this.f42538d, this.f42539e, this.f42540f, this.f42541g, r12, r13, null);
        L13:
            StringBuilder r3 = new StringBuilder();
            if ((this.f42544j & 1) != 0) goto L17;
            r3.append(" arch");
        L17:
            if (this.f42536b != null) goto L20;
            r3.append(" model");
        L20:
            if ((this.f42544j & 2) != 0) goto L23;
            r3.append(" cores");
        L23:
            if ((this.f42544j & 4) != 0) goto L26;
            r3.append(" ram");
        L26:
            if ((this.f42544j & 8) != 0) goto L29;
            r3.append(" diskSpace");
        L29:
            if ((this.f42544j & 16) != 0) goto L32;
            r3.append(" simulator");
        L32:
            if ((this.f42544j & 32) != 0) goto L35;
            r3.append(" state");
        L35:
            if (this.f42542h != null) goto L38;
            r3.append(" manufacturer");
        L38:
            if (this.f42543i != null) goto L41;
            r3.append(" modelClass");
        L41:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder b(int r3) {
            this.f42535a = r3;
            this.f42544j = (byte) (this.f42544j | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder c(int r3) {
            this.f42537c = r3;
            this.f42544j = (byte) (this.f42544j | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder d(long r3) {
            this.f42539e = r3;
            this.f42544j = (byte) (this.f42544j | 8);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder e(String r3) {
            if (r3 == null) goto L6;
            this.f42542h = r3;
            return this;
        L6:
            throw new NullPointerException("Null manufacturer");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder f(String r3) {
            if (r3 == null) goto L6;
            this.f42536b = r3;
            return this;
        L6:
            throw new NullPointerException("Null model");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder g(String r3) {
            if (r3 == null) goto L6;
            this.f42543i = r3;
            return this;
        L6:
            throw new NullPointerException("Null modelClass");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder h(long r3) {
            this.f42538d = r3;
            this.f42544j = (byte) (this.f42544j | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder i(boolean r3) {
            this.f42540f = r3;
            this.f42544j = (byte) (this.f42544j | 16);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder j(int r3) {
            this.f42541g = r3;
            this.f42544j = (byte) (this.f42544j | 32);
            return this;
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Device(int r3, String r4, int r5, long r6, long r7, boolean r8, int r9, String r10, String r11, AnonymousClass1 r12) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public int b() {
        return this.f42526a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public int c() {
        return this.f42528c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public long d() {
        return this.f42530e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public String e() {
        return this.f42533h;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof CrashlyticsReport.Session.Device) == false) goto L26;
        CrashlyticsReport.Session.Device r9 = (CrashlyticsReport.Session.Device) r8;
        if (this.f42526a != r9.b()) goto L26;
        if (this.f42527b.equals(r9.f()) == false) goto L26;
        if (this.f42528c != r9.c()) goto L26;
        if (this.f42529d != r9.h()) goto L26;
        if (this.f42530e != r9.d()) goto L26;
        if (this.f42531f != r9.j()) goto L26;
        if (this.f42532g != r9.i()) goto L26;
        if (this.f42533h.equals(r9.e()) == false) goto L26;
        if (this.f42534i.equals(r9.g()) == false) goto L26;
        return true;
    L26:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public String f() {
        return this.f42527b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public String g() {
        return this.f42534i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public long h() {
        return this.f42529d;
    }

    public int hashCode() {
        int r3 = (((((this.f42526a ^ 1000003) * 1000003) ^ this.f42527b.hashCode()) * 1000003) ^ this.f42528c) * 1000003;
        long r4 = this.f42529d;
        int r5 = (r3 ^ ((int) (r4 ^ (r4 >>> 32)))) * 1000003;
        long r6 = this.f42530e;
        int r7 = (r5 ^ ((int) (r6 ^ (r6 >>> 32)))) * 1000003;
        if (this.f42531f == false) goto L5;
        int r8 = 1231;
    L7:
        return ((((((r7 ^ r8) * 1000003) ^ this.f42532g) * 1000003) ^ this.f42533h.hashCode()) * 1000003) ^ this.f42534i.hashCode();
    L5:
        r8 = 1237;
        goto L7
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public int i() {
        return this.f42532g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public boolean j() {
        return this.f42531f;
    }

    public String toString() {
        return "Device{arch=" + this.f42526a + ", model=" + this.f42527b + ", cores=" + this.f42528c + ", ram=" + this.f42529d + ", diskSpace=" + this.f42530e + ", simulator=" + this.f42531f + ", state=" + this.f42532g + ", manufacturer=" + this.f42533h + ", modelClass=" + this.f42534i + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Device(int r3, String r4, int r5, long r6, long r7, boolean r8, int r9, String r10, String r11) {
        this.f42526a = r3;
        this.f42527b = r4;
        this.f42528c = r5;
        this.f42529d = r6;
        this.f42530e = r7;
        this.f42531f = r8;
        this.f42532g = r9;
        this.f42533h = r10;
        this.f42534i = r11;
    }
}
