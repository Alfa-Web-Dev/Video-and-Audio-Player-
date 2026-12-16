package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_StaticSessionData extends StaticSessionData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StaticSessionData.AppData f42678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StaticSessionData.OsData f42679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StaticSessionData.DeviceData f42680c;

    AutoValue_StaticSessionData(StaticSessionData.AppData r3, StaticSessionData.OsData r4, StaticSessionData.DeviceData r5) {
        if (r3 == null) goto L15;
        this.f42678a = r3;
        if (r4 == null) goto L13;
        this.f42679b = r4;
        if (r5 == null) goto L11;
        this.f42680c = r5;
        return;
    L11:
        throw new NullPointerException("Null deviceData");
    L13:
        throw new NullPointerException("Null osData");
    L15:
        throw new NullPointerException("Null appData");
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData
    public StaticSessionData.AppData a() {
        return this.f42678a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData
    public StaticSessionData.DeviceData c() {
        return this.f42680c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData
    public StaticSessionData.OsData d() {
        return this.f42679b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StaticSessionData) == false) goto L14;
        StaticSessionData r6 = (StaticSessionData) r5;
        if (this.f42678a.equals(r6.a()) == false) goto L14;
        if (this.f42679b.equals(r6.d()) == false) goto L14;
        if (this.f42680c.equals(r6.c()) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        return ((((this.f42678a.hashCode() ^ 1000003) * 1000003) ^ this.f42679b.hashCode()) * 1000003) ^ this.f42680c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f42678a + ", osData=" + this.f42679b + ", deviceData=" + this.f42680c + "}";
    }
}
