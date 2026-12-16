package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_SendRequest extends SendRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TransportContext f33073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Event f33075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Transformer f33076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Encoding f33077e;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.AutoValue_SendRequest$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends SendRequest.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TransportContext f33078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f33079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Event f33080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Transformer f33081d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Encoding f33082e;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        public SendRequest a() {
            String r3 = "";
            if (this.f33078a != null) goto L6;
            r3 = " transportContext";
        L6:
            if (this.f33079b != null) goto L9;
            r3 = r3 + " transportName";
        L9:
            if (this.f33080c != null) goto L12;
            r3 = r3 + " event";
        L12:
            if (this.f33081d != null) goto L15;
            r3 = r3 + " transformer";
        L15:
            if (this.f33082e != null) goto L18;
            r3 = r3 + " encoding";
        L18:
            if (r3.isEmpty() == false) goto L22;
            return new AutoValue_SendRequest(this.f33078a, this.f33079b, this.f33080c, this.f33081d, this.f33082e, null);
        L22:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        SendRequest.Builder b(Encoding r3) {
            if (r3 == null) goto L6;
            this.f33082e = r3;
            return this;
        L6:
            throw new NullPointerException("Null encoding");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        SendRequest.Builder c(Event r3) {
            if (r3 == null) goto L6;
            this.f33080c = r3;
            return this;
        L6:
            throw new NullPointerException("Null event");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        SendRequest.Builder d(Transformer r3) {
            if (r3 == null) goto L6;
            this.f33081d = r3;
            return this;
        L6:
            throw new NullPointerException("Null transformer");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        public SendRequest.Builder e(TransportContext r3) {
            if (r3 == null) goto L6;
            this.f33078a = r3;
            return this;
        L6:
            throw new NullPointerException("Null transportContext");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        public SendRequest.Builder f(String r3) {
            if (r3 == null) goto L6;
            this.f33079b = r3;
            return this;
        L6:
            throw new NullPointerException("Null transportName");
        }
    }

    /* synthetic */ AutoValue_SendRequest(TransportContext r3, String r4, Event r5, Transformer r6, Encoding r7, AnonymousClass1 r8) {
        this(r3, r4, r5, r6, r7);
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    public Encoding b() {
        return this.f33077e;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    Event c() {
        return this.f33075c;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    Transformer e() {
        return this.f33076d;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendRequest) == false) goto L18;
        SendRequest r6 = (SendRequest) r5;
        if (this.f33073a.equals(r6.f()) == false) goto L18;
        if (this.f33074b.equals(r6.g()) == false) goto L18;
        if (this.f33075c.equals(r6.c()) == false) goto L18;
        if (this.f33076d.equals(r6.e()) == false) goto L18;
        if (this.f33077e.equals(r6.b()) == false) goto L18;
        return true;
    L18:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    public TransportContext f() {
        return this.f33073a;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    public String g() {
        return this.f33074b;
    }

    public int hashCode() {
        return ((((((((this.f33073a.hashCode() ^ 1000003) * 1000003) ^ this.f33074b.hashCode()) * 1000003) ^ this.f33075c.hashCode()) * 1000003) ^ this.f33076d.hashCode()) * 1000003) ^ this.f33077e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f33073a + ", transportName=" + this.f33074b + ", event=" + this.f33075c + ", transformer=" + this.f33076d + ", encoding=" + this.f33077e + "}";
    }

    private AutoValue_SendRequest(TransportContext r3, String r4, Event r5, Transformer r6, Encoding r7) {
        this.f33073a = r3;
        this.f33074b = r4;
        this.f33075c = r5;
        this.f33076d = r6;
        this.f33077e = r7;
    }
}
