package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class VersionSpecificBehaviorKt {
    public static final boolean a(BinaryVersion r3) {
        Intrinsics.h(r3, "version");
        if (r3.a() != 1) goto L7;
        if (r3.b() < 4) goto L7;
    L8:
        return true;
    L7:
        if (r3.a() > 1) goto L8;
        return false;
    }

    public static final boolean b(BinaryVersion r3) {
        Intrinsics.h(r3, "version");
        return a(r3);
    }
}
