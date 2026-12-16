package com.google.android.datatransport.runtime.backends;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_BackendRequest extends BackendRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f33128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f33129b;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.backends.AutoValue_BackendRequest$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends BackendRequest.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable f33130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f33131b;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.Builder
        public BackendRequest a() {
            String r3 = "";
            if (this.f33130a != null) goto L6;
            r3 = " events";
        L6:
            if (r3.isEmpty() == false) goto L10;
            return new AutoValue_BackendRequest(this.f33130a, this.f33131b, null);
        L10:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.Builder
        public BackendRequest.Builder b(Iterable r3) {
            if (r3 == null) goto L6;
            this.f33130a = r3;
            return this;
        L6:
            throw new NullPointerException("Null events");
        }

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.Builder
        public BackendRequest.Builder c(byte[] r3) {
            this.f33131b = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_BackendRequest(Iterable r3, byte[] r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRequest
    public Iterable b() {
        return this.f33128a;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRequest
    public byte[] c() {
        return this.f33129b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BackendRequest) == false) goto L16;
        BackendRequest r6 = (BackendRequest) r5;
        if (this.f33128a.equals(r6.b()) == false) goto L16;
        byte[] r3 = this.f33129b;
        if ((r6 instanceof AutoValue_BackendRequest) == false) goto L12;
        byte[] r7 = ((AutoValue_BackendRequest) r6).f33129b;
    L14:
        if (Arrays.equals(r3, r7) == false) goto L16;
        return true;
    L12:
        r7 = r6.c();
    L16:
        return false;
    }

    public int hashCode() {
        return ((this.f33128a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f33129b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f33128a + ", extras=" + Arrays.toString(this.f33129b) + "}";
    }

    private AutoValue_BackendRequest(Iterable r3, byte[] r4) {
        this.f33128a = r3;
        this.f33129b = r4;
    }
}
