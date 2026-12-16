package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
public class LazyFieldLite {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteString f40548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExtensionRegistryLite f40549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile MessageLite f40550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile ByteString f40551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f40552e;

    public int a(int r3) {
        return ((CodedOutputStream.U(1) * 2) + CodedOutputStream.V(2, r3)) + b(3);
    }

    public int b(int r3) {
        return CodedOutputStream.U(r3) + c();
    }

    public int c() {
        return CodedOutputStream.E(e());
    }

    protected void d(MessageLite r4) {
        if (this.f40550c != null) goto L27;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L7:
        if (this.f40550c == null) goto L24;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L24:
        if (this.f40548a == null) goto L15;
        this.f40550c = (MessageLite) r4.getParserForType().a(this.f40548a, this.f40549b);     // Catch: Throwable -> L10 InvalidProtocolBufferException -> L17
        this.f40551d = this.f40548a;     // Catch: Throwable -> L10 InvalidProtocolBufferException -> L17
    L23:
    L19:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
        goto L18
    L15:
        this.f40550c = r4;     // Catch: Throwable -> L10 InvalidProtocolBufferException -> L17
        this.f40551d = ByteString.f40052b;     // Catch: Throwable -> L10 InvalidProtocolBufferException -> L17
    L18:
        this.f40552e = true;     // Catch: Throwable -> L10
        this.f40550c = r4;     // Catch: Throwable -> L10
        this.f40551d = ByteString.f40052b;     // Catch: Throwable -> L10
        goto L19
    }

    public int e() {
        if (this.f40551d != null) goto L5;
        ByteString r3 = this.f40548a;
        if (r3 == null) goto L11;
        return r3.size();
    L11:
        if (this.f40550c != null) goto L13;
        return 0;
    L13:
        return this.f40550c.getSerializedSize();
    L5:
        return this.f40551d.size();
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof LazyFieldLite) == true) goto L9;
        return false;
    L9:
        LazyFieldLite r4 = (LazyFieldLite) r3;
        MessageLite r5 = this.f40550c;
        MessageLite r6 = r4.f40550c;
        if (r5 != null) goto L14;
        if (r6 != null) goto L14;
        return h().equals(r4.h());
    L14:
        if (r5 == null) goto L18;
        if (r6 == null) goto L18;
        return r5.equals(r6);
    L18:
        if (r5 == null) goto L22;
        return r5.equals(r4.f(r5.getDefaultInstanceForType()));
    L22:
        return f(r6.getDefaultInstanceForType()).equals(r6);
    }

    public MessageLite f(MessageLite r3) {
        d(r3);
        return this.f40550c;
    }

    public MessageLite g(MessageLite r3) {
        MessageLite r4 = this.f40550c;
        this.f40548a = null;
        this.f40551d = null;
        this.f40550c = r3;
        return r4;
    }

    public ByteString h() {
        if (this.f40551d != null) goto L5;
        ByteString r3 = this.f40548a;
        if (r3 == null) goto L9;
        return r3;
    L9:
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L11:
        if (this.f40551d == null) goto L18;
        ByteString r4 = this.f40551d;     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return r4;
    L18:
        if (this.f40550c != null) goto L20;
        this.f40551d = ByteString.f40052b;     // Catch: Throwable -> L15
    L21:
        ByteString r5 = this.f40551d;     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return r5;
    L20:
        this.f40551d = this.f40550c.toByteString();     // Catch: Throwable -> L15
        goto L21
    L5:
        return this.f40551d;
    }

    public int hashCode() {
        return 1;
    }
}
