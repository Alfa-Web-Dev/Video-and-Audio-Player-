package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class UninitializedMessageException extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f40706a;

    public UninitializedMessageException(MessageLite r3) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f40706a = null;
    }

    public InvalidProtocolBufferException d() {
        return new InvalidProtocolBufferException(getMessage());
    }
}
