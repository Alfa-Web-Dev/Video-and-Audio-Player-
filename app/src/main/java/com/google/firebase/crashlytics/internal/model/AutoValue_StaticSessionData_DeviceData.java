package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_StaticSessionData_DeviceData extends StaticSessionData.DeviceData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f42690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f42691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f42692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f42693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f42694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f42695i;

    AutoValue_StaticSessionData_DeviceData(int r3, String r4, int r5, long r6, long r7, boolean r8, int r9, String r10, String r11) {
        this.f42687a = r3;
        if (r4 == null) goto L15;
        this.f42688b = r4;
        this.f42689c = r5;
        this.f42690d = r6;
        this.f42691e = r7;
        this.f42692f = r8;
        this.f42693g = r9;
        if (r10 == null) goto L13;
        this.f42694h = r10;
        if (r11 == null) goto L11;
        this.f42695i = r11;
        return;
    L11:
        throw new NullPointerException("Null modelClass");
    L13:
        throw new NullPointerException("Null manufacturer");
    L15:
        throw new NullPointerException("Null model");
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public int a() {
        return this.f42687a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public int b() {
        return this.f42689c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public long d() {
        return this.f42691e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public boolean e() {
        return this.f42692f;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof StaticSessionData.DeviceData) == false) goto L26;
        StaticSessionData.DeviceData r9 = (StaticSessionData.DeviceData) r8;
        if (this.f42687a != r9.a()) goto L26;
        if (this.f42688b.equals(r9.g()) == false) goto L26;
        if (this.f42689c != r9.b()) goto L26;
        if (this.f42690d != r9.j()) goto L26;
        if (this.f42691e != r9.d()) goto L26;
        if (this.f42692f != r9.e()) goto L26;
        if (this.f42693g != r9.i()) goto L26;
        if (this.f42694h.equals(r9.f()) == false) goto L26;
        if (this.f42695i.equals(r9.h()) == false) goto L26;
        return true;
    L26:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public String f() {
        return this.f42694h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public String g() {
        return this.f42688b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public String h() {
        return this.f42695i;
    }

    public int hashCode() {
        int r3 = (((((this.f42687a ^ 1000003) * 1000003) ^ this.f42688b.hashCode()) * 1000003) ^ this.f42689c) * 1000003;
        long r4 = this.f42690d;
        int r5 = (r3 ^ ((int) (r4 ^ (r4 >>> 32)))) * 1000003;
        long r6 = this.f42691e;
        int r7 = (r5 ^ ((int) (r6 ^ (r6 >>> 32)))) * 1000003;
        if (this.f42692f == false) goto L5;
        int r8 = 1231;
    L7:
        return ((((((r7 ^ r8) * 1000003) ^ this.f42693g) * 1000003) ^ this.f42694h.hashCode()) * 1000003) ^ this.f42695i.hashCode();
    L5:
        r8 = 1237;
        goto L7
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public int i() {
        return this.f42693g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.DeviceData
    public long j() {
        return this.f42690d;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f42687a + ", model=" + this.f42688b + ", availableProcessors=" + this.f42689c + ", totalRam=" + this.f42690d + ", diskSpace=" + this.f42691e + ", isEmulator=" + this.f42692f + ", state=" + this.f42693g + ", manufacturer=" + this.f42694h + ", modelClass=" + this.f42695i + "}";
    }
}
