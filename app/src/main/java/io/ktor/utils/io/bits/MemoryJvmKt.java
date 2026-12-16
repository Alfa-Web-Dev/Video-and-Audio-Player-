package io.ktor.utils.io.bits;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\f\u001a#\u0010\u000e\u001a\u00020\n*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, d2 = {"Lio/ktor/utils/io/bits/Memory;", "", "destination", "", "offset", "length", "destinationOffset", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteBuffer;[BIII)V", "Ljava/nio/ByteBuffer;", "a", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)V", "c", "d", "(Ljava/nio/ByteBuffer;II)Ljava/nio/ByteBuffer;", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class MemoryJvmKt {
    public static final void a(ByteBuffer r4, ByteBuffer r5, int r6) {
        Intrinsics.h(r4, "$this$copyTo");
        Intrinsics.h(r5, "destination");
        int r3 = r5.remaining();
        if (r4.hasArray() == true) goto L5;
    L12:
        ByteBuffer r7 = r4.duplicate();
        r7.limit(r3 + r6);
        r7.position(r6);
        r5.put(r7);
        return;
    L5:
        if (r4.isReadOnly() == true) goto L12;
        if (r5.hasArray() == false) goto L12;
        if (r5.isReadOnly() == true) goto L12;
        int r8 = r5.position();
        System.arraycopy(r4.array(), r4.arrayOffset() + r6, r5.array(), r5.arrayOffset() + r8, r3);
        r5.position(r8 + r3);
    }

    public static final void b(ByteBuffer r3, byte[] r4, int r5, int r6, int r7) {
        Intrinsics.h(r3, "$this$copyTo");
        Intrinsics.h(r4, "destination");
        if (r3.hasArray() == true) goto L5;
    L8:
        r3.duplicate().get(r4, r7, r6);
        return;
    L5:
        if (r3.isReadOnly() == true) goto L8;
        System.arraycopy(r3.array(), r3.arrayOffset() + r5, r4, r7, r6);
    }

    public static final void c(ByteBuffer r3, ByteBuffer r4, int r5) {
        Intrinsics.h(r3, "$this$copyTo");
        Intrinsics.h(r4, "destination");
        if (r3.hasArray() == true) goto L5;
    L8:
        d(r4, r5, r3.remaining()).put(r3);
        return;
    L5:
        if (r3.isReadOnly() == true) goto L8;
        byte[] r6 = r3.array();
        Intrinsics.g(r6, "array()");
        int r7 = r3.arrayOffset() + r3.position();
        int r8 = r3.remaining();
        ByteBuffer r9 = ByteBuffer.wrap(r6, r7, r8).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.g(r9, "wrap(this, offset, lengt…der(ByteOrder.BIG_ENDIAN)");
        Memory.d(Memory.c(r9), r4, 0, r8, r5);
        r3.position(r3.limit());
    }

    public static final ByteBuffer d(ByteBuffer r3, int r4, int r5) {
        Intrinsics.h(r3, "<this>");
        ByteBuffer r6 = r3.duplicate();
        Intrinsics.g(r6, "");
        r6.position(r4);
        r6.limit(r4 + r5);
        ByteBuffer r7 = r6.slice();
        Intrinsics.g(r7, "");
        return r7;
    }
}
