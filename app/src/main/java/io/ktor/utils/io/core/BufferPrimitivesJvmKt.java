package io.ktor.utils.io.core;

import io.ktor.utils.io.bits.MemoryJvmKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/utils/io/core/Buffer;", "Ljava/nio/ByteBuffer;", "source", "", "a", "(Lio/ktor/utils/io/core/Buffer;Ljava/nio/ByteBuffer;)V", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class BufferPrimitivesJvmKt {
    public static final void a(Buffer r4, ByteBuffer r5) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, "source");
        int r3 = r5.remaining();
        ByteBuffer r6 = r4.h();
        int r7 = r4.k();
        int r8 = r4.g() - r7;
        if (r8 < r3) goto L7;
        MemoryJvmKt.c(r5, r6, r7);
        r4.a(r3);
        return;
    L7:
        throw new InsufficientSpaceException("buffer content", r3, r8);
    }
}
