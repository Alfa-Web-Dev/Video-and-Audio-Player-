package io.ktor.utils.io.bits;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.io.core.internal.NumbersKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\t\u0010\nJ&\u0010\f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"Lio/ktor/utils/io/bits/Memory;", "", "Ljava/nio/ByteBuffer;", "buffer", "c", "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "", "offset", "length", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/nio/ByteBuffer;II)Ljava/nio/ByteBuffer;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/nio/ByteBuffer;JJ)Ljava/nio/ByteBuffer;", "destination", "destinationOffset", "", "d", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;III)V", "e", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;JJJ)V", "", "j", "(Ljava/nio/ByteBuffer;)Ljava/lang/String;", "g", "(Ljava/nio/ByteBuffer;)I", "other", "", "f", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;)Z", "a", "Ljava/nio/ByteBuffer;", "getBuffer", "()Ljava/nio/ByteBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
@JvmInline
public final class Memory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f84771b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ByteBuffer f84772c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f84773a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, d2 = {"Lio/ktor/utils/io/bits/Memory$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/bits/Memory;", "Empty", "Ljava/nio/ByteBuffer;", "a", "()Ljava/nio/ByteBuffer;", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final ByteBuffer a() {
            return Memory.a();
        }

        private Companion() {
        }
    }

    static {
        f84771b = new Companion(null);
        ByteBuffer r3 = ByteBuffer.allocate(0).order(ByteOrder.BIG_ENDIAN);
        Intrinsics.g(r3, "allocate(0).order(ByteOrder.BIG_ENDIAN)");
        f84772c = c(r3);
    }

    private /* synthetic */ Memory(ByteBuffer r3) {
        this.f84773a = r3;
    }

    public static final /* synthetic */ ByteBuffer a() {
        return f84772c;
    }

    public static final /* synthetic */ Memory b(ByteBuffer r3) {
        return new Memory(r3);
    }

    public static ByteBuffer c(ByteBuffer r3) {
        Intrinsics.h(r3, "buffer");
        return r3;
    }

    public static final void d(ByteBuffer r3, ByteBuffer r4, int r5, int r6, int r7) {
        Intrinsics.h(r4, "destination");
        if (r3.hasArray() == true) goto L5;
    L12:
        ByteBuffer r8 = r3.duplicate();
        r8.position(r5);
        r8.limit(r5 + r6);
        ByteBuffer r9 = r4.duplicate();
        r9.position(r7);
        r9.put(r8);
        return;
    L5:
        if (r4.hasArray() == false) goto L12;
        if (r3.isReadOnly() == true) goto L12;
        if (r4.isReadOnly() == true) goto L12;
        System.arraycopy(r3.array(), r3.arrayOffset() + r5, r4.array(), r4.arrayOffset() + r7, r6);
    }

    public static final void e(ByteBuffer r3, ByteBuffer r4, long r5, long r7, long r9) {
        Intrinsics.h(r4, "destination");
        if (r5 >= 2147483647L) goto L14;
        int r6 = (int) r5;
        if (r7 >= 2147483647L) goto L12;
        int r8 = (int) r7;
        if (r9 >= 2147483647L) goto L10;
        d(r3, r4, r6, r8, (int) r9);
        return;
    L10:
        NumbersKt.a(r9, "destinationOffset");
        throw new KotlinNothingValueException();
    L12:
        NumbersKt.a(r7, "length");
        throw new KotlinNothingValueException();
    L14:
        NumbersKt.a(r5, "offset");
        throw new KotlinNothingValueException();
    }

    public static boolean f(ByteBuffer r3, Object r4) {
        if ((r4 instanceof Memory) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r3, ((Memory) r4).k()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    public static int g(ByteBuffer r3) {
        return r3.hashCode();
    }

    public static final ByteBuffer h(ByteBuffer r3, int r4, int r5) {
        return c(MemoryJvmKt.d(r3, r4, r5));
    }

    public static final ByteBuffer i(ByteBuffer r3, long r4, long r6) {
        if (r4 >= 2147483647L) goto L10;
        int r5 = (int) r4;
        if (r6 < 2147483647L) goto L7;
        NumbersKt.a(r6, "length");
        throw new KotlinNothingValueException();
    L7:
        return h(r3, r5, (int) r6);
    L10:
        NumbersKt.a(r4, "offset");
        throw new KotlinNothingValueException();
    }

    public static String j(ByteBuffer r3) {
        return "Memory(buffer=" + r3 + ')';
    }

    public boolean equals(Object r3) {
        return f(this.f84773a, r3);
    }

    public int hashCode() {
        return g(this.f84773a);
    }

    public final /* synthetic */ ByteBuffer k() {
        return this.f84773a;
    }

    public String toString() {
        return j(this.f84773a);
    }
}
