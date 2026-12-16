package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_NetworkConnectionInfo extends NetworkConnectionInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NetworkConnectionInfo.NetworkType f32963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NetworkConnectionInfo.MobileSubtype f32964b;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_NetworkConnectionInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends NetworkConnectionInfo.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private NetworkConnectionInfo.NetworkType f32965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private NetworkConnectionInfo.MobileSubtype f32966b;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.Builder
        public NetworkConnectionInfo a() {
            return new AutoValue_NetworkConnectionInfo(this.f32965a, this.f32966b, null);
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.Builder
        public NetworkConnectionInfo.Builder b(NetworkConnectionInfo.MobileSubtype r3) {
            this.f32966b = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.Builder
        public NetworkConnectionInfo.Builder c(NetworkConnectionInfo.NetworkType r3) {
            this.f32965a = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_NetworkConnectionInfo(NetworkConnectionInfo.NetworkType r3, NetworkConnectionInfo.MobileSubtype r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo
    public NetworkConnectionInfo.MobileSubtype b() {
        return this.f32964b;
    }

    @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo
    public NetworkConnectionInfo.NetworkType c() {
        return this.f32963a;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NetworkConnectionInfo) == false) goto L22;
        NetworkConnectionInfo r6 = (NetworkConnectionInfo) r5;
        NetworkConnectionInfo.NetworkType r3 = this.f32963a;
        if (r3 != null) goto L13;
        if (r6.c() != null) goto L22;
    L14:
        NetworkConnectionInfo.MobileSubtype r4 = this.f32964b;
        if (r4 != null) goto L20;
        if (r6.b() != null) goto L22;
    L21:
        return true;
    L20:
        if (r4.equals(r6.b()) == false) goto L22;
    L13:
        if (r3.equals(r6.c()) == true) goto L14;
    L22:
        return false;
    }

    public int hashCode() {
        NetworkConnectionInfo.NetworkType r3 = this.f32963a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = (r5 ^ 1000003) * 1000003;
        NetworkConnectionInfo.MobileSubtype r7 = this.f32964b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f32963a + ", mobileSubtype=" + this.f32964b + "}";
    }

    private AutoValue_NetworkConnectionInfo(NetworkConnectionInfo.NetworkType r3, NetworkConnectionInfo.MobileSubtype r4) {
        this.f32963a = r3;
        this.f32964b = r4;
    }
}
