package io.ktor.client.utils;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0003\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "a", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "ktor-client-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ExceptionUtilsJvmKt {
    public static final Throwable a(Throwable r3) {
        Intrinsics.h(r3, "<this>");
        Throwable r4 = r3;
    L4:
        if ((r4 instanceof CancellationException) == false) goto L9;
        CancellationException r5 = (CancellationException) r4;
        if (Intrinsics.c(r4, r5.getCause()) == true) goto L10;
        r4 = r5.getCause();
    L10:
        return r3;
    L9:
        if (r4 == null) goto L10;
        return r4;
    }
}
