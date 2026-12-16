package io.ktor.util.pipeline;

import io.ktor.utils.io.ExceptionUtilsJvmKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a\u001d\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"", "cause", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Ljava/lang/Throwable;", "ktor-utils"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class StackTraceRecoverJvmKt {
    public static final Throwable a(Throwable r3, Throwable r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 != null) goto L5;
    L12:
        return r3;
    L5:
        if (Intrinsics.c(r3.getCause(), r4) == true) goto L12;
        Throwable r5 = ExceptionUtilsJvmKt.e(r3, r4);
        if (r5 != null) goto L10;
        return r3;
    L10:
        r5.setStackTrace(r3.getStackTrace());
        return r5;
    }
}
