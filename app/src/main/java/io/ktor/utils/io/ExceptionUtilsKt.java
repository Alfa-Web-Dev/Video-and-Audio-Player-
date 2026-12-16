package io.ktor.utils.io;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0003\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "a", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ExceptionUtilsKt {
    public static final Throwable a(Throwable r3) {
        Intrinsics.h(r3, "<this>");
        Throwable r4 = r3;
    L4:
        if ((r4 instanceof CancellationException) == false) goto L12;
        if (Intrinsics.c(r4, r4.getCause()) == true) goto L7;
        Throwable r5 = r4.getCause();
        if (r5 == null) goto L10;
        r4 = r5;
        goto L4
    L10:
        return r4;
    L7:
        return r3;
    L12:
        return r4;
    }
}
