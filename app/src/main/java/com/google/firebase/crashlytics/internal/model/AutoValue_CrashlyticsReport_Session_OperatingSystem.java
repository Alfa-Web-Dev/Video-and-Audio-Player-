package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_OperatingSystem extends CrashlyticsReport.Session.OperatingSystem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f42670d;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_OperatingSystem$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.OperatingSystem.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f42671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f42673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f42674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f42675e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem a() {
            if (this.f42675e != 3) goto L11;
            String r4 = this.f42672b;
            if (r4 == null) goto L11;
            String r5 = this.f42673c;
            if (r5 == null) goto L11;
            return new AutoValue_CrashlyticsReport_Session_OperatingSystem(this.f42671a, r4, r5, this.f42674d, null);
        L11:
            StringBuilder r3 = new StringBuilder();
            if ((this.f42675e & 1) != 0) goto L15;
            r3.append(" platform");
        L15:
            if (this.f42672b != null) goto L18;
            r3.append(" version");
        L18:
            if (this.f42673c != null) goto L21;
            r3.append(" buildVersion");
        L21:
            if ((this.f42675e & 2) != 0) goto L24;
            r3.append(" jailbroken");
        L24:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder b(String r3) {
            if (r3 == null) goto L6;
            this.f42673c = r3;
            return this;
        L6:
            throw new NullPointerException("Null buildVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder c(boolean r3) {
            this.f42674d = r3;
            this.f42675e = (byte) (this.f42675e | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder d(int r3) {
            this.f42671a = r3;
            this.f42675e = (byte) (this.f42675e | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder e(String r3) {
            if (r3 == null) goto L6;
            this.f42672b = r3;
            return this;
        L6:
            throw new NullPointerException("Null version");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_OperatingSystem(int r3, String r4, String r5, boolean r6, AnonymousClass1 r7) {
        this(r3, r4, r5, r6);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    public String b() {
        return this.f42669c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    public int c() {
        return this.f42667a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    public String d() {
        return this.f42668b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    public boolean e() {
        return this.f42670d;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.Session.OperatingSystem) == false) goto L16;
        CrashlyticsReport.Session.OperatingSystem r6 = (CrashlyticsReport.Session.OperatingSystem) r5;
        if (this.f42667a != r6.c()) goto L16;
        if (this.f42668b.equals(r6.d()) == false) goto L16;
        if (this.f42669c.equals(r6.b()) == false) goto L16;
        if (this.f42670d != r6.e()) goto L16;
        return true;
    L16:
        return false;
    }

    public int hashCode() {
        int r3 = (((((this.f42667a ^ 1000003) * 1000003) ^ this.f42668b.hashCode()) * 1000003) ^ this.f42669c.hashCode()) * 1000003;
        if (this.f42670d == false) goto L5;
        int r4 = 1231;
    L7:
        return r3 ^ r4;
    L5:
        r4 = 1237;
        goto L7
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f42667a + ", version=" + this.f42668b + ", buildVersion=" + this.f42669c + ", jailbroken=" + this.f42670d + "}";
    }

    private AutoValue_CrashlyticsReport_Session_OperatingSystem(int r3, String r4, String r5, boolean r6) {
        this.f42667a = r3;
        this.f42668b = r4;
        this.f42669c = r5;
        this.f42670d = r6;
    }
}
