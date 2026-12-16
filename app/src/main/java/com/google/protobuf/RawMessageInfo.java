package com.google.protobuf;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
final class RawMessageInfo implements MessageInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MessageLite f45363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f45365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45366d;

    RawMessageInfo(MessageLite r4, String r5, Object[] r6) {
        this.f45363a = r4;
        this.f45364b = r5;
        this.f45365c = r6;
        char r7 = r5.charAt(0);
        if (r7 >= 55296) goto L6;
        this.f45366d = r7;
        return;
    L6:
        int r8 = r7 & 8191;
        int r3 = 13;
        int r9 = 1;
    L7:
        int r10 = r9 + 1;
        char r11 = r5.charAt(r9);
        if (r11 < 55296) goto L10;
        r8 = r8 | ((r11 & 8191) << r3);
        r3 = r3 + 13;
        r9 = r10;
        goto L7
    L10:
        this.f45366d = r8 | (r11 << r3);
    }

    Object[] a() {
        return this.f45365c;
    }

    String b() {
        return this.f45364b;
    }

    @Override // com.google.protobuf.MessageInfo
    public MessageLite getDefaultInstance() {
        return this.f45363a;
    }

    @Override // com.google.protobuf.MessageInfo
    public ProtoSyntax getSyntax() {
        int r3 = this.f45366d;
        if ((r3 & 1) == 0) goto L7;
        return ProtoSyntax.PROTO2;
    L7:
        if ((r3 & 4) != 4) goto L11;
        return ProtoSyntax.EDITIONS;
    L11:
        return ProtoSyntax.PROTO3;
    }

    @Override // com.google.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        if ((this.f45366d & 2) != 2) goto L6;
        return true;
    L6:
        return false;
    }
}
