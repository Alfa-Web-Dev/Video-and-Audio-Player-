package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
class GeneratedMessageInfoFactory implements MessageInfoFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final GeneratedMessageInfoFactory f40453a = null;

    static {
        f40453a = new GeneratedMessageInfoFactory();
    }

    private GeneratedMessageInfoFactory() {
    }

    public static GeneratedMessageInfoFactory a() {
        return f40453a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
    public boolean isSupported(Class r3) {
        return GeneratedMessageLite.class.isAssignableFrom(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
    public MessageInfo messageInfoFor(Class r5) {
        if (GeneratedMessageLite.class.isAssignableFrom(r5) == false) goto L10;
        return (MessageInfo) GeneratedMessageLite.w(r5.asSubclass(GeneratedMessageLite.class)).j();
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for " + r5.getName(), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: " + r5.getName());
    }
}
