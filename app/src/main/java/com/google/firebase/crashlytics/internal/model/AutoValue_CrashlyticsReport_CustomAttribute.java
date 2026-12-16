package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_CustomAttribute extends CrashlyticsReport.CustomAttribute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42475b;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_CustomAttribute$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.CustomAttribute.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42477b;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder
        public CrashlyticsReport.CustomAttribute a() {
            String r3 = this.f42476a;
            if (r3 == null) goto L9;
            String r4 = this.f42477b;
            if (r4 == null) goto L9;
            return new AutoValue_CrashlyticsReport_CustomAttribute(r3, r4, null);
        L9:
            StringBuilder r5 = new StringBuilder();
            if (this.f42476a != null) goto L13;
            r5.append(" key");
        L13:
            if (this.f42477b != null) goto L16;
            r5.append(" value");
        L16:
            throw new IllegalStateException("Missing required properties:" + r5);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder
        public CrashlyticsReport.CustomAttribute.Builder b(String r3) {
            if (r3 == null) goto L6;
            this.f42476a = r3;
            return this;
        L6:
            throw new NullPointerException("Null key");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder
        public CrashlyticsReport.CustomAttribute.Builder c(String r3) {
            if (r3 == null) goto L6;
            this.f42477b = r3;
            return this;
        L6:
            throw new NullPointerException("Null value");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_CustomAttribute(String r3, String r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute
    public String b() {
        return this.f42474a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute
    public String c() {
        return this.f42475b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.CustomAttribute) == false) goto L12;
        CrashlyticsReport.CustomAttribute r6 = (CrashlyticsReport.CustomAttribute) r5;
        if (this.f42474a.equals(r6.b()) == false) goto L12;
        if (this.f42475b.equals(r6.c()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return ((this.f42474a.hashCode() ^ 1000003) * 1000003) ^ this.f42475b.hashCode();
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f42474a + ", value=" + this.f42475b + "}";
    }

    private AutoValue_CrashlyticsReport_CustomAttribute(String r3, String r4) {
        this.f42474a = r3;
        this.f42475b = r4;
    }
}
