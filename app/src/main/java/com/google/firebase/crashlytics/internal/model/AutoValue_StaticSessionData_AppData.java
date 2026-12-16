package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.DevelopmentPlatformProvider;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_StaticSessionData_AppData extends StaticSessionData.AppData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f42684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f42685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final DevelopmentPlatformProvider f42686f;

    AutoValue_StaticSessionData_AppData(String r3, String r4, String r5, String r6, int r7, DevelopmentPlatformProvider r8) {
        if (r3 == null) goto L23;
        this.f42681a = r3;
        if (r4 == null) goto L21;
        this.f42682b = r4;
        if (r5 == null) goto L19;
        this.f42683c = r5;
        if (r6 == null) goto L17;
        this.f42684d = r6;
        this.f42685e = r7;
        if (r8 == null) goto L15;
        this.f42686f = r8;
        return;
    L15:
        throw new NullPointerException("Null developmentPlatformProvider");
    L17:
        throw new NullPointerException("Null installUuid");
    L19:
        throw new NullPointerException("Null versionName");
    L21:
        throw new NullPointerException("Null versionCode");
    L23:
        throw new NullPointerException("Null appIdentifier");
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public String a() {
        return this.f42681a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public int c() {
        return this.f42685e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public DevelopmentPlatformProvider d() {
        return this.f42686f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public String e() {
        return this.f42684d;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StaticSessionData.AppData) == false) goto L20;
        StaticSessionData.AppData r6 = (StaticSessionData.AppData) r5;
        if (this.f42681a.equals(r6.a()) == false) goto L20;
        if (this.f42682b.equals(r6.f()) == false) goto L20;
        if (this.f42683c.equals(r6.g()) == false) goto L20;
        if (this.f42684d.equals(r6.e()) == false) goto L20;
        if (this.f42685e != r6.c()) goto L20;
        if (this.f42686f.equals(r6.d()) == false) goto L20;
        return true;
    L20:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public String f() {
        return this.f42682b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    public String g() {
        return this.f42683c;
    }

    public int hashCode() {
        return ((((((((((this.f42681a.hashCode() ^ 1000003) * 1000003) ^ this.f42682b.hashCode()) * 1000003) ^ this.f42683c.hashCode()) * 1000003) ^ this.f42684d.hashCode()) * 1000003) ^ this.f42685e) * 1000003) ^ this.f42686f.hashCode();
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f42681a + ", versionCode=" + this.f42682b + ", versionName=" + this.f42683c + ", installUuid=" + this.f42684d + ", deliveryMechanism=" + this.f42685e + ", developmentPlatformProvider=" + this.f42686f + "}";
    }
}
