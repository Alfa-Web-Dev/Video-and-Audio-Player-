package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: classes4.dex */
final class zzo extends zzp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f34745b;

    zzo(int r3, long r4) {
        this.f34744a = r3;
        this.f34745b = r4;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzp
    public final int a() {
        return this.f34744a;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzp
    public final long b() {
        return this.f34745b;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzp) == false) goto L12;
        zzp r9 = (zzp) r8;
        if (this.f34744a != r9.a()) goto L12;
        if (this.f34745b != r9.b()) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r3 = this.f34744a ^ 1000003;
        long r4 = this.f34745b;
        return (r3 * 1000003) ^ ((int) (r4 ^ (r4 >>> 32)));
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f34744a + ", eventTimestamp=" + this.f34745b + "}";
    }
}
