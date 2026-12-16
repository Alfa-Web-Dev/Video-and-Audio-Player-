package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_ClientInfo extends ClientInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClientInfo.ClientType f32914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AndroidClientInfo f32915b;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_ClientInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends ClientInfo.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ClientInfo.ClientType f32916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AndroidClientInfo f32917b;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.Builder
        public ClientInfo a() {
            return new AutoValue_ClientInfo(this.f32916a, this.f32917b, null);
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.Builder
        public ClientInfo.Builder b(AndroidClientInfo r3) {
            this.f32917b = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.Builder
        public ClientInfo.Builder c(ClientInfo.ClientType r3) {
            this.f32916a = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_ClientInfo(ClientInfo.ClientType r3, AndroidClientInfo r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    public AndroidClientInfo b() {
        return this.f32915b;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    public ClientInfo.ClientType c() {
        return this.f32914a;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClientInfo) == false) goto L22;
        ClientInfo r6 = (ClientInfo) r5;
        ClientInfo.ClientType r3 = this.f32914a;
        if (r3 != null) goto L13;
        if (r6.c() != null) goto L22;
    L14:
        AndroidClientInfo r4 = this.f32915b;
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
        ClientInfo.ClientType r3 = this.f32914a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = (r5 ^ 1000003) * 1000003;
        AndroidClientInfo r7 = this.f32915b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f32914a + ", androidClientInfo=" + this.f32915b + "}";
    }

    private AutoValue_ClientInfo(ClientInfo.ClientType r3, AndroidClientInfo r4) {
        this.f32914a = r3;
        this.f32915b = r4;
    }
}
