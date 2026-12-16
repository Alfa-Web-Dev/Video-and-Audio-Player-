package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: classes4.dex */
final class zzv extends AppUpdateOptions.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f34295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f34297c;

    zzv() {
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions.Builder
    public final AppUpdateOptions a() {
        if (this.f34297c == 3) goto L13;
        StringBuilder r3 = new StringBuilder();
        if ((this.f34297c & 1) != 0) goto L8;
        r3.append(" appUpdateType");
    L8:
        if ((this.f34297c & 2) != 0) goto L11;
        r3.append(" allowAssetPackDeletion");
    L11:
        throw new IllegalStateException("Missing required properties:".concat(r3.toString()));
    L13:
        return new zzx(this.f34295a, this.f34296b, null);
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions.Builder
    public final AppUpdateOptions.Builder b(boolean r3) {
        this.f34296b = r3;
        this.f34297c = (byte) (this.f34297c | 2);
        return this;
    }

    public final AppUpdateOptions.Builder c(int r3) {
        this.f34295a = r3;
        this.f34297c = (byte) (this.f34297c | 1);
        return this;
    }
}
