package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class ExceptionUtilsKt {
    public static final boolean a(Throwable r3) {
        Intrinsics.h(r3, "<this>");
        Class<?> r4 = r3.getClass();
    L4:
        if (Intrinsics.c(r4.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException") == true) goto L5;
        r4 = r4.getSuperclass();
        if (r4 != null) goto L4;
        return false;
    L5:
        return true;
    }

    public static final RuntimeException b(Throwable r3) {
        Intrinsics.h(r3, "e");
        throw r3;
    }
}
