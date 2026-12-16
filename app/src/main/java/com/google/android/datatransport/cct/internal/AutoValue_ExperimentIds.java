package com.google.android.datatransport.cct.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_ExperimentIds extends ExperimentIds {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f32922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f32923b;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_ExperimentIds$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends ExperimentIds.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f32924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f32925b;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.Builder
        public ExperimentIds a() {
            return new AutoValue_ExperimentIds(this.f32924a, this.f32925b, null);
        }

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.Builder
        public ExperimentIds.Builder b(byte[] r3) {
            this.f32924a = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.Builder
        public ExperimentIds.Builder c(byte[] r3) {
            this.f32925b = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_ExperimentIds(byte[] r3, byte[] r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    @Override // com.google.android.datatransport.cct.internal.ExperimentIds
    public byte[] b() {
        return this.f32922a;
    }

    @Override // com.google.android.datatransport.cct.internal.ExperimentIds
    public byte[] c() {
        return this.f32923b;
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof ExperimentIds) == false) goto L20;
        ExperimentIds r7 = (ExperimentIds) r6;
        byte[] r3 = this.f32922a;
        boolean r4 = r7 instanceof AutoValue_ExperimentIds;
        if (r4 == false) goto L10;
        byte[] r5 = ((AutoValue_ExperimentIds) r7).f32922a;
    L12:
        if (Arrays.equals(r3, r5) == false) goto L20;
        byte[] r8 = this.f32923b;
        if (r4 == false) goto L16;
        byte[] r9 = ((AutoValue_ExperimentIds) r7).f32923b;
    L18:
        if (Arrays.equals(r8, r9) == false) goto L20;
        return true;
    L16:
        r9 = r7.c();
        goto L18
    L10:
        r5 = r7.b();
    L20:
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f32922a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f32923b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f32922a) + ", encryptedBlob=" + Arrays.toString(this.f32923b) + "}";
    }

    private AutoValue_ExperimentIds(byte[] r3, byte[] r4) {
        this.f32922a = r3;
        this.f32923b = r4;
    }
}
