package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes7.dex */
public final class ProtoBufUtilKt {
    public static final Object a(GeneratedMessageLite.ExtendableMessage r3, GeneratedMessageLite.GeneratedExtension r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "extension");
        if (r3.v(r4) == true) goto L5;
        return null;
    L5:
        return r3.s(r4);
    }

    public static final Object b(GeneratedMessageLite.ExtendableMessage r3, GeneratedMessageLite.GeneratedExtension r4, int r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "extension");
        if (r5 < r3.u(r4)) goto L5;
        return null;
    L5:
        return r3.t(r4, r5);
    }
}
