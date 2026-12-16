package com.google.android.play.core.splitinstall.testing;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzc extends zzv {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f34788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f34789c;

    /* synthetic */ zzc(Integer r3, Map r4, zzb r5) {
        this.f34788b = r3;
        this.f34789c = r4;
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzv
    public final Integer a() {
        return this.f34788b;
    }

    @Override // com.google.android.play.core.splitinstall.testing.zzv
    public final Map b() {
        return this.f34789c;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzv) == false) goto L17;
        zzv r6 = (zzv) r5;
        Integer r3 = this.f34788b;
        if (r3 != null) goto L13;
        if (r6.a() != null) goto L17;
    L15:
        if (this.f34789c.equals(r6.b()) == false) goto L17;
        return true;
    L13:
        if (r3.equals(r6.a()) == true) goto L15;
    L17:
        return false;
    }

    public final int hashCode() {
        Integer r3 = this.f34788b;
        if (r3 != null) goto L5;
        int r4 = 0;
    L7:
        return ((r4 ^ 1000003) * 1000003) ^ this.f34789c.hashCode();
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    public final String toString() {
        return "LocalTestingConfig{defaultSplitInstallErrorCode=" + this.f34788b + ", splitInstallErrorCodeByModule=" + String.valueOf(this.f34789c) + "}";
    }
}
