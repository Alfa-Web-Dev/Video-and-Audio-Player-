package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class UninitializedMessageException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f89505a;

    public UninitializedMessageException(MessageLite r3) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f89505a = null;
    }

    public InvalidProtocolBufferException d() {
        return new InvalidProtocolBufferException(getMessage());
    }
}
