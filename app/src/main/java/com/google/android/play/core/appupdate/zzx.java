package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: classes4.dex */
final class zzx extends AppUpdateOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f34299b;

    /* synthetic */ zzx(int r3, boolean r4, zzw r5) {
        this.f34298a = r3;
        this.f34299b = r4;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions
    public final boolean a() {
        return this.f34299b;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions
    public final int b() {
        return this.f34298a;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AppUpdateOptions) == false) goto L12;
        AppUpdateOptions r6 = (AppUpdateOptions) r5;
        if (this.f34298a != r6.b()) goto L12;
        if (this.f34299b != r6.a()) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r3 = this.f34298a ^ 1000003;
        if (true == this.f34299b) goto L5;
        int r4 = 1237;
    L7:
        return (r3 * 1000003) ^ r4;
    L5:
        r4 = 1231;
        goto L7
    }

    public final String toString() {
        return "AppUpdateOptions{appUpdateType=" + this.f34298a + ", allowAssetPackDeletion=" + this.f34299b + "}";
    }
}
