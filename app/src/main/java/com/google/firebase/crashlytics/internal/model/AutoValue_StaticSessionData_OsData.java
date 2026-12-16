package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_StaticSessionData_OsData extends StaticSessionData.OsData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f42698c;

    AutoValue_StaticSessionData_OsData(String r3, String r4, boolean r5) {
        if (r3 == null) goto L11;
        this.f42696a = r3;
        if (r4 == null) goto L9;
        this.f42697b = r4;
        this.f42698c = r5;
        return;
    L9:
        throw new NullPointerException("Null osCodeName");
    L11:
        throw new NullPointerException("Null osRelease");
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.OsData
    public boolean b() {
        return this.f42698c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.OsData
    public String c() {
        return this.f42697b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.OsData
    public String d() {
        return this.f42696a;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StaticSessionData.OsData) == false) goto L14;
        StaticSessionData.OsData r6 = (StaticSessionData.OsData) r5;
        if (this.f42696a.equals(r6.d()) == false) goto L14;
        if (this.f42697b.equals(r6.c()) == false) goto L14;
        if (this.f42698c != r6.b()) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        int r3 = (((this.f42696a.hashCode() ^ 1000003) * 1000003) ^ this.f42697b.hashCode()) * 1000003;
        if (this.f42698c == false) goto L5;
        int r4 = 1231;
    L7:
        return r3 ^ r4;
    L5:
        r4 = 1237;
        goto L7
    }

    public String toString() {
        return "OsData{osRelease=" + this.f42696a + ", osCodeName=" + this.f42697b + ", isRooted=" + this.f42698c + "}";
    }
}
