package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
final class RawMessageInfo implements MessageInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MessageLite f40629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f40630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f40631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f40632d;

    RawMessageInfo(MessageLite r4, String r5, Object[] r6) {
        this.f40629a = r4;
        this.f40630b = r5;
        this.f40631c = r6;
        char r7 = r5.charAt(0);
        if (r7 >= 55296) goto L6;
        this.f40632d = r7;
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
        this.f40632d = r8 | (r11 << r3);
    }

    Object[] a() {
        return this.f40631c;
    }

    String b() {
        return this.f40630b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public MessageLite getDefaultInstance() {
        return this.f40629a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public ProtoSyntax getSyntax() {
        int r3 = this.f40632d;
        if ((r3 & 1) == 0) goto L7;
        return ProtoSyntax.f40618a;
    L7:
        if ((r3 & 4) != 4) goto L11;
        return ProtoSyntax.f40620c;
    L11:
        return ProtoSyntax.f40619b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        if ((this.f40632d & 2) != 2) goto L6;
        return true;
    L6:
        return false;
    }
}
