package io.ktor.utils.io.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.bits.MemoryJvmKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u000e\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a-\u0010\u001c\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001f\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u001d\u001a#\u0010!\u001a\u00020\u0004*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"\u001a!\u0010$\u001a\u00020\u0011*\u00020\u00002\u0006\u0010#\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lio/ktor/utils/io/core/Buffer;", "", "g", "(Lio/ktor/utils/io/core/Buffer;)S", "", "e", "(Lio/ktor/utils/io/core/Buffer;)I", "", "f", "(Lio/ktor/utils/io/core/Buffer;)J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/Buffer;)F", "", "a", "(Lio/ktor/utils/io/core/Buffer;)D", "value", "", CmcdData.STREAM_TYPE_LIVE, "(Lio/ktor/utils/io/core/Buffer;S)V", "j", "(Lio/ktor/utils/io/core/Buffer;I)V", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/utils/io/core/Buffer;J)V", "", "destination", "offset", "length", "d", "(Lio/ktor/utils/io/core/Buffer;[BII)V", "source", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "dst", "c", "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/Buffer;I)I", "src", CmcdData.STREAMING_FORMAT_HLS, "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/Buffer;I)V", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class BufferPrimitivesKt {
    public static final double a(Buffer r4) {
        Intrinsics.h(r4, "<this>");
        ByteBuffer r3 = r4.h();
        int r5 = r4.i();
        if ((r4.k() - r5) < 8) goto L7;
        Double r6 = Double.valueOf(r3.getDouble(r5));
        r4.c(8);
        return r6.doubleValue();
    L7:
        throw new EOFException("Not enough bytes to read a long floating point number of size 8.");
    }

    public static final float b(Buffer r4) {
        Intrinsics.h(r4, "<this>");
        ByteBuffer r3 = r4.h();
        int r5 = r4.i();
        if ((r4.k() - r5) < 4) goto L7;
        Float r6 = Float.valueOf(r3.getFloat(r5));
        r4.c(4);
        return r6.floatValue();
    L7:
        throw new EOFException("Not enough bytes to read a floating point number of size 4.");
    }

    public static final int c(Buffer r4, Buffer r5, int r6) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, "dst");
        if (r6 < 0) goto L15;
        if (r6 > (r5.g() - r5.k())) goto L13;
        ByteBuffer r3 = r4.h();
        int r7 = r4.i();
        if ((r4.k() - r7) < r6) goto L11;
        Memory.d(r3, r5.h(), r7, r6, r5.k());
        r5.a(r6);
        Unit r8 = Unit.f86163a;
        r4.c(r6);
        return r6;
    L11:
        throw new EOFException("Not enough bytes to read a buffer content of size " + r6 + '.');
    L13:
        throw new IllegalArgumentException("Failed requirement.");
    L15:
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final void d(Buffer r3, byte[] r4, int r5, int r6) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        ByteBuffer r7 = r3.h();
        int r8 = r3.i();
        if ((r3.k() - r8) < r6) goto L7;
        MemoryJvmKt.b(r7, r4, r8, r6, r5);
        Unit r9 = Unit.f86163a;
        r3.c(r6);
        return;
    L7:
        throw new EOFException("Not enough bytes to read a byte array of size " + r6 + '.');
    }

    public static final int e(Buffer r4) {
        Intrinsics.h(r4, "<this>");
        ByteBuffer r3 = r4.h();
        int r5 = r4.i();
        if ((r4.k() - r5) < 4) goto L7;
        Integer r6 = Integer.valueOf(r3.getInt(r5));
        r4.c(4);
        return r6.intValue();
    L7:
        throw new EOFException("Not enough bytes to read a regular integer of size 4.");
    }

    public static final long f(Buffer r4) {
        Intrinsics.h(r4, "<this>");
        ByteBuffer r3 = r4.h();
        int r5 = r4.i();
        if ((r4.k() - r5) < 8) goto L7;
        Long r6 = Long.valueOf(r3.getLong(r5));
        r4.c(8);
        return r6.longValue();
    L7:
        throw new EOFException("Not enough bytes to read a long integer of size 8.");
    }

    public static final short g(Buffer r4) {
        Intrinsics.h(r4, "<this>");
        ByteBuffer r3 = r4.h();
        int r5 = r4.i();
        if ((r4.k() - r5) < 2) goto L7;
        Short r6 = Short.valueOf(r3.getShort(r5));
        r4.c(2);
        return r6.shortValue();
    L7:
        throw new EOFException("Not enough bytes to read a short integer of size 2.");
    }

    public static final void h(Buffer r4, Buffer r5, int r6) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, "src");
        if (r6 < 0) goto L19;
        if (r6 > (r5.k() - r5.i())) goto L17;
        if (r6 > (r4.g() - r4.k())) goto L15;
        ByteBuffer r3 = r4.h();
        int r7 = r4.k();
        int r8 = r4.g() - r7;
        if (r8 < r6) goto L13;
        Memory.d(r5.h(), r3, r5.i(), r6, r7);
        r5.c(r6);
        r4.a(r6);
        return;
    L13:
        throw new InsufficientSpaceException("buffer readable content", r6, r8);
    L15:
        throw new IllegalArgumentException(("length shouldn't be greater than the destination write remaining space: " + r6 + " > " + (r4.g() - r4.k())).toString());
    L17:
        throw new IllegalArgumentException(("length shouldn't be greater than the source read remaining: " + r6 + " > " + (r5.k() - r5.i())).toString());
    L19:
        throw new IllegalArgumentException(("length shouldn't be negative: " + r6).toString());
    }

    public static final void i(Buffer r3, byte[] r4, int r5, int r6) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "source");
        ByteBuffer r7 = r3.h();
        int r8 = r3.k();
        int r9 = r3.g() - r8;
        if (r9 < r6) goto L7;
        ByteBuffer r10 = ByteBuffer.wrap(r4, r5, r6).slice().order(java.nio.ByteOrder.BIG_ENDIAN);
        Intrinsics.g(r10, "wrap(this, offset, lengt…der(ByteOrder.BIG_ENDIAN)");
        Memory.d(Memory.c(r10), r7, 0, r6, r8);
        r3.a(r6);
        return;
    L7:
        throw new InsufficientSpaceException("byte array", r6, r9);
    }

    public static final void j(Buffer r4, int r5) {
        Intrinsics.h(r4, "<this>");
        ByteBuffer r3 = r4.h();
        int r6 = r4.k();
        int r7 = r4.g() - r6;
        if (r7 < 4) goto L7;
        r3.putInt(r6, r5);
        r4.a(4);
        return;
    L7:
        throw new InsufficientSpaceException("regular integer", 4, r7);
    }

    public static final void k(Buffer r4, long r5) {
        Intrinsics.h(r4, "<this>");
        ByteBuffer r3 = r4.h();
        int r6 = r4.k();
        int r7 = r4.g() - r6;
        if (r7 < 8) goto L7;
        r3.putLong(r6, r5);
        r4.a(8);
        return;
    L7:
        throw new InsufficientSpaceException("long integer", 8, r7);
    }

    public static final void l(Buffer r4, short r5) {
        Intrinsics.h(r4, "<this>");
        ByteBuffer r3 = r4.h();
        int r6 = r4.k();
        int r7 = r4.g() - r6;
        if (r7 < 2) goto L7;
        r3.putShort(r6, r5);
        r4.a(2);
        return;
    L7:
        throw new InsufficientSpaceException("short integer", 2, r7);
    }
}
