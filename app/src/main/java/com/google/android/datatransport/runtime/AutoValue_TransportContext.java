package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_TransportContext extends TransportContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f33084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f33085c;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.AutoValue_TransportContext$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends TransportContext.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f33086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f33087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Priority f33088c;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        public TransportContext a() {
            String r3 = "";
            if (this.f33086a != null) goto L6;
            r3 = " backendName";
        L6:
            if (this.f33088c != null) goto L9;
            r3 = r3 + " priority";
        L9:
            if (r3.isEmpty() == false) goto L13;
            return new AutoValue_TransportContext(this.f33086a, this.f33087b, this.f33088c, null);
        L13:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        public TransportContext.Builder b(String r3) {
            if (r3 == null) goto L6;
            this.f33086a = r3;
            return this;
        L6:
            throw new NullPointerException("Null backendName");
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        public TransportContext.Builder c(byte[] r3) {
            this.f33087b = r3;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        public TransportContext.Builder d(Priority r3) {
            if (r3 == null) goto L6;
            this.f33088c = r3;
            return this;
        L6:
            throw new NullPointerException("Null priority");
        }
    }

    /* synthetic */ AutoValue_TransportContext(String r3, byte[] r4, Priority r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    public String b() {
        return this.f33083a;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    public byte[] c() {
        return this.f33084b;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    public Priority d() {
        return this.f33085c;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TransportContext) == false) goto L18;
        TransportContext r6 = (TransportContext) r5;
        if (this.f33083a.equals(r6.b()) == false) goto L18;
        byte[] r3 = this.f33084b;
        if ((r6 instanceof AutoValue_TransportContext) == false) goto L12;
        byte[] r4 = ((AutoValue_TransportContext) r6).f33084b;
    L14:
        if (Arrays.equals(r3, r4) == false) goto L18;
        if (this.f33085c.equals(r6.d()) == false) goto L18;
        return true;
    L12:
        r4 = r6.c();
    L18:
        return false;
    }

    public int hashCode() {
        return ((((this.f33083a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f33084b)) * 1000003) ^ this.f33085c.hashCode();
    }

    private AutoValue_TransportContext(String r3, byte[] r4, Priority r5) {
        this.f33083a = r3;
        this.f33084b = r4;
        this.f33085c = r5;
    }
}
