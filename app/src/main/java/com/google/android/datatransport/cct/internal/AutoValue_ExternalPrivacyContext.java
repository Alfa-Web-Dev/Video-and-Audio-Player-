package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_ExternalPrivacyContext extends ExternalPrivacyContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExternalPRequestContext f32928a;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_ExternalPrivacyContext$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends ExternalPrivacyContext.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ExternalPRequestContext f32929a;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.ExternalPrivacyContext.Builder
        public ExternalPrivacyContext a() {
            return new AutoValue_ExternalPrivacyContext(this.f32929a, null);
        }

        @Override // com.google.android.datatransport.cct.internal.ExternalPrivacyContext.Builder
        public ExternalPrivacyContext.Builder b(ExternalPRequestContext r3) {
            this.f32929a = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_ExternalPrivacyContext(ExternalPRequestContext r3, AnonymousClass1 r4) {
        this(r3);
    }

    @Override // com.google.android.datatransport.cct.internal.ExternalPrivacyContext
    public ExternalPRequestContext b() {
        return this.f32928a;
    }

    public boolean equals(Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof ExternalPrivacyContext) == false) goto L14;
        ExternalPRequestContext r3 = this.f32928a;
        ExternalPRequestContext r5 = ((ExternalPrivacyContext) r4).b();
        if (r3 != null) goto L13;
        if (r5 != null) goto L11;
        return true;
    L11:
        return false;
    L13:
        return r3.equals(r5);
    L14:
        return false;
    }

    public int hashCode() {
        ExternalPRequestContext r3 = this.f32928a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L7:
        return r4 ^ 1000003;
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f32928a + "}";
    }

    private AutoValue_ExternalPrivacyContext(ExternalPRequestContext r3) {
        this.f32928a = r3;
    }
}
