package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_ComplianceData extends ComplianceData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExternalPrivacyContext f32918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ComplianceData.ProductIdOrigin f32919b;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_ComplianceData$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends ComplianceData.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ExternalPrivacyContext f32920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ComplianceData.ProductIdOrigin f32921b;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.Builder
        public ComplianceData a() {
            return new AutoValue_ComplianceData(this.f32920a, this.f32921b, null);
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.Builder
        public ComplianceData.Builder b(ExternalPrivacyContext r3) {
            this.f32920a = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.Builder
        public ComplianceData.Builder c(ComplianceData.ProductIdOrigin r3) {
            this.f32921b = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_ComplianceData(ExternalPrivacyContext r3, ComplianceData.ProductIdOrigin r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    public ExternalPrivacyContext b() {
        return this.f32918a;
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    public ComplianceData.ProductIdOrigin c() {
        return this.f32919b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ComplianceData) == false) goto L22;
        ComplianceData r6 = (ComplianceData) r5;
        ExternalPrivacyContext r3 = this.f32918a;
        if (r3 != null) goto L13;
        if (r6.b() != null) goto L22;
    L14:
        ComplianceData.ProductIdOrigin r4 = this.f32919b;
        if (r4 != null) goto L20;
        if (r6.c() != null) goto L22;
    L21:
        return true;
    L20:
        if (r4.equals(r6.c()) == false) goto L22;
    L13:
        if (r3.equals(r6.b()) == true) goto L14;
    L22:
        return false;
    }

    public int hashCode() {
        ExternalPrivacyContext r3 = this.f32918a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = (r5 ^ 1000003) * 1000003;
        ComplianceData.ProductIdOrigin r7 = this.f32919b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f32918a + ", productIdOrigin=" + this.f32919b + "}";
    }

    private AutoValue_ComplianceData(ExternalPrivacyContext r3, ComplianceData.ProductIdOrigin r4) {
        this.f32918a = r3;
        this.f32919b = r4;
    }
}
