package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
final class StructuralMessageInfo implements MessageInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ProtoSyntax f40687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f40688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f40689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FieldInfo[] f40690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MessageLite f40691e;

    public static final class Builder {
    }

    public int[] a() {
        return this.f40689c;
    }

    public FieldInfo[] b() {
        return this.f40690d;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public MessageLite getDefaultInstance() {
        return this.f40691e;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public ProtoSyntax getSyntax() {
        return this.f40687a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        return this.f40688b;
    }
}
