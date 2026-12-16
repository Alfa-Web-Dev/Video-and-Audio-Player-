package io.ktor.utils.io.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "", "dst", "", "dstOffset", "", "a", "(Ljava/lang/String;[CI)V", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class StringsJVMKt {
    public static final void a(String r3, char[] r4, int r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "dst");
        r3.getChars(0, r3.length(), r4, r5);
    }
}
