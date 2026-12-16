package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch extends CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42470c;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f42473c;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder
        public CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch a() {
            String r3 = this.f42471a;
            if (r3 == null) goto L11;
            String r4 = this.f42472b;
            if (r4 == null) goto L11;
            String r5 = this.f42473c;
            if (r5 == null) goto L11;
            return new AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch(r3, r4, r5, null);
        L11:
            StringBuilder r6 = new StringBuilder();
            if (this.f42471a != null) goto L15;
            r6.append(" arch");
        L15:
            if (this.f42472b != null) goto L18;
            r6.append(" libraryName");
        L18:
            if (this.f42473c != null) goto L21;
            r6.append(" buildId");
        L21:
            throw new IllegalStateException("Missing required properties:" + r6);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder
        public CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder b(String r3) {
            if (r3 == null) goto L6;
            this.f42471a = r3;
            return this;
        L6:
            throw new NullPointerException("Null arch");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder
        public CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder c(String r3) {
            if (r3 == null) goto L6;
            this.f42473c = r3;
            return this;
        L6:
            throw new NullPointerException("Null buildId");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder
        public CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder d(String r3) {
            if (r3 == null) goto L6;
            this.f42472b = r3;
            return this;
        L6:
            throw new NullPointerException("Null libraryName");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch(String r3, String r4, String r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch
    public String b() {
        return this.f42468a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch
    public String c() {
        return this.f42470c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch
    public String d() {
        return this.f42469b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch) == false) goto L14;
        CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch r6 = (CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch) r5;
        if (this.f42468a.equals(r6.b()) == false) goto L14;
        if (this.f42469b.equals(r6.d()) == false) goto L14;
        if (this.f42470c.equals(r6.c()) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        return ((((this.f42468a.hashCode() ^ 1000003) * 1000003) ^ this.f42469b.hashCode()) * 1000003) ^ this.f42470c.hashCode();
    }

    public String toString() {
        return "BuildIdMappingForArch{arch=" + this.f42468a + ", libraryName=" + this.f42469b + ", buildId=" + this.f42470c + "}";
    }

    private AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch(String r3, String r4, String r5) {
        this.f42468a = r3;
        this.f42469b = r4;
        this.f42470c = r5;
    }
}
