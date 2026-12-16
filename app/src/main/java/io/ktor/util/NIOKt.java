package io.ktor.util;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\u001a#\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljava/nio/ByteBuffer;", "destination", "", "limit", "c", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)I", "", "e", "(Ljava/nio/ByteBuffer;)[B", "size", "a", "(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;", "ktor-utils"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class NIOKt {
    public static final ByteBuffer a(ByteBuffer r3, int r4) {
        Intrinsics.h(r3, "<this>");
        ByteBuffer r5 = ByteBuffer.allocate(r4);
        ByteBuffer r6 = r3.slice();
        Intrinsics.g(r6, "this@copy.slice()");
        Intrinsics.g(r5, "this@apply");
        d(r6, r5, 0, 2, null);
        r5.clear();
        Intrinsics.g(r5, "allocate(size).apply {\n …ly)\n        clear()\n    }");
        return r5;
    }

    public static /* synthetic */ ByteBuffer b(ByteBuffer r3, int r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = r3.remaining();
    L6:
        return a(r3, r4);
    }

    public static final int c(ByteBuffer r3, ByteBuffer r4, int r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        int r6 = Math.min(r5, Math.min(r3.remaining(), r4.remaining()));
        if (r6 != r3.remaining()) goto L6;
        r4.put(r3);
        return r6;
    L6:
        int r7 = r3.limit();
        r3.limit(r3.position() + r6);
        r4.put(r3);
        r3.limit(r7);
        return r6;
    }

    public static /* synthetic */ int d(ByteBuffer r3, ByteBuffer r4, int r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = Integer.MAX_VALUE;
    L6:
        return c(r3, r4, r5);
    }

    public static final byte[] e(ByteBuffer r3) {
        Intrinsics.h(r3, "<this>");
        byte[] r4 = new byte[r3.remaining()];
        r3.get(r4);
        return r4;
    }
}
