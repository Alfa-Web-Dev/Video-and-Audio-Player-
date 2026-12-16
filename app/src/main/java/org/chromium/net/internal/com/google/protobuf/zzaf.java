package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
final class zzaf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f98345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f98346b;

    zzaf(Object r3, int r4) {
        this.f98345a = r3;
        this.f98346b = r4;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzaf) == true) goto L5;
        return false;
    L5:
        zzaf r5 = (zzaf) r4;
        if (this.f98345a == r5.f98345a) goto L8;
    L11:
        return false;
    L8:
        if (this.f98346b != r5.f98346b) goto L11;
        return true;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f98345a) * 65535) + this.f98346b;
    }
}
