package io.ktor.utils.io.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "name", "", "default", "a", "(Ljava/lang/String;I)I", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class AtomicKt {
    public static final int a(String r3, int r4) {
        Intrinsics.h(r3, "name");
        String r5 = System.getProperty("io.ktor.utils.io." + r3);     // Catch: SecurityException -> L5
    L6:
        if (r5 == null) goto L13;
        Integer r6 = StringsKt.y(r5);
        if (r6 != null) goto L10;
        return r4;
    L10:
        return r6.intValue();
    L13:
        return r4;
    L5:
        r5 = null;
        goto L6
    }
}
