package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_InstallIdProvider_InstallIds extends InstallIdProvider.InstallIds {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42022c;

    AutoValue_InstallIdProvider_InstallIds(String r3, String r4, String r5) {
        if (r3 == null) goto L7;
        this.f42020a = r3;
        this.f42021b = r4;
        this.f42022c = r5;
        return;
    L7:
        throw new NullPointerException("Null crashlyticsInstallId");
    }

    @Override // com.google.firebase.crashlytics.internal.common.InstallIdProvider.InstallIds
    public String c() {
        return this.f42020a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InstallIdProvider.InstallIds
    public String d() {
        return this.f42022c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InstallIdProvider.InstallIds
    public String e() {
        return this.f42021b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InstallIdProvider.InstallIds) == false) goto L24;
        InstallIdProvider.InstallIds r6 = (InstallIdProvider.InstallIds) r5;
        if (this.f42020a.equals(r6.c()) == false) goto L24;
        String r3 = this.f42021b;
        if (r3 != null) goto L15;
        if (r6.e() != null) goto L24;
    L16:
        String r4 = this.f42022c;
        if (r4 != null) goto L22;
        if (r6.d() != null) goto L24;
    L23:
        return true;
    L22:
        if (r4.equals(r6.d()) == false) goto L24;
    L15:
        if (r3.equals(r6.e()) == true) goto L16;
    L24:
        return false;
    }

    public int hashCode() {
        int r3 = (this.f42020a.hashCode() ^ 1000003) * 1000003;
        String r4 = this.f42021b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 ^ r6) * 1000003;
        String r8 = this.f42022c;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 ^ r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.f42020a + ", firebaseInstallationId=" + this.f42021b + ", firebaseAuthenticationToken=" + this.f42022c + "}";
    }
}
