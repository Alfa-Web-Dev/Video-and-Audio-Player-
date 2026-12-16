package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_ExternalPRequestContext extends ExternalPRequestContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f32926a;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_ExternalPRequestContext$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends ExternalPRequestContext.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f32927a;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.ExternalPRequestContext.Builder
        public ExternalPRequestContext a() {
            return new AutoValue_ExternalPRequestContext(this.f32927a, null);
        }

        @Override // com.google.android.datatransport.cct.internal.ExternalPRequestContext.Builder
        public ExternalPRequestContext.Builder b(Integer r3) {
            this.f32927a = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_ExternalPRequestContext(Integer r3, AnonymousClass1 r4) {
        this(r3);
    }

    @Override // com.google.android.datatransport.cct.internal.ExternalPRequestContext
    public Integer b() {
        return this.f32926a;
    }

    public boolean equals(Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof ExternalPRequestContext) == false) goto L14;
        Integer r3 = this.f32926a;
        Integer r5 = ((ExternalPRequestContext) r4).b();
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
        Integer r3 = this.f32926a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L7:
        return r4 ^ 1000003;
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f32926a + "}";
    }

    private AutoValue_ExternalPRequestContext(Integer r3) {
        this.f32926a = r3;
    }
}
