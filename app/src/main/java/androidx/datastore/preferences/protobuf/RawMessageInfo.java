package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class RawMessageInfo implements MessageInfo {
    private static final int IS_EDITION_BIT = 4;
    private static final int IS_PROTO2_BIT = 1;
    private final MessageLite defaultInstance;
    private final int flags;
    private final String info;
    private final Object[] objects;

    RawMessageInfo(MessageLite r4, String r5, Object[] r6) {
        this.defaultInstance = r4;
        this.info = r5;
        this.objects = r6;
        char r7 = r5.charAt(0);
        if (r7 >= 55296) goto L6;
        this.flags = r7;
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
        this.flags = r8 | (r11 << r3);
    }

    @Override // androidx.datastore.preferences.protobuf.MessageInfo
    public MessageLite getDefaultInstance() {
        return this.defaultInstance;
    }

    Object[] getObjects() {
        return this.objects;
    }

    String getStringInfo() {
        return this.info;
    }

    @Override // androidx.datastore.preferences.protobuf.MessageInfo
    public ProtoSyntax getSyntax() {
        int r3 = this.flags;
        if ((r3 & 1) == 0) goto L7;
        return ProtoSyntax.PROTO2;
    L7:
        if ((r3 & 4) != 4) goto L11;
        return ProtoSyntax.EDITIONS;
    L11:
        return ProtoSyntax.PROTO3;
    }

    @Override // androidx.datastore.preferences.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        if ((this.flags & 2) != 2) goto L6;
        return true;
    L6:
        return false;
    }
}
