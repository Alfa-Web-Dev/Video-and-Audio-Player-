package io.ktor.utils.io.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003\"\u001a\u0010\t\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\n"}, d2 = {"Ljava/nio/ByteBuffer;", "a", "Ljava/nio/ByteBuffer;", "()Ljava/nio/ByteBuffer;", "EmptyByteBuffer", "Lio/ktor/utils/io/internal/RingBufferCapacity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/internal/RingBufferCapacity;", "()Lio/ktor/utils/io/internal/RingBufferCapacity;", "EmptyCapacity", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ReadWriteBufferStateKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ByteBuffer f84889a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final RingBufferCapacity f84890b = null;

    static {
        ByteBuffer r3 = ByteBuffer.allocate(0);
        Intrinsics.g(r3, "allocate(0)");
        f84889a = r3;
        f84890b = new RingBufferCapacity(0);
    }

    public static final ByteBuffer a() {
        return f84889a;
    }

    public static final RingBufferCapacity b() {
        return f84890b;
    }
}
