package io.ktor.utils.io.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.io.pool.DirectByteBufferPool;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.Metadata;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0002\"\u0014\u0010\b\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0002\" \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\" \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0007\u0010\r\" \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0005\u0010\r¨\u0006\u0014"}, d2 = {"", "a", "I", "()I", "BUFFER_SIZE", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "BUFFER_POOL_SIZE", "c", "BUFFER_OBJECT_POOL_SIZE", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "d", "Lio/ktor/utils/io/pool/ObjectPool;", "()Lio/ktor/utils/io/pool/ObjectPool;", "BufferPool", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "e", "BufferObjectPool", "f", "BufferObjectNoPool", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ObjectPoolKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f84866a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f84867b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f84868c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ObjectPool f84869d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ObjectPool f84870e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ObjectPool f84871f = null;

    static {
        int r3 = UtilsKt.a(DataTypes.OBJ_BUFFER_SIZE, 4096);
        f84866a = r3;
        int r4 = UtilsKt.a("BufferPoolSize", 2048);
        f84867b = r4;
        final int r5 = UtilsKt.a("BufferObjectPoolSize", 1024);
        f84868c = r5;
        f84869d = new DirectByteBufferPool(r4, r3);
        f84870e = new ObjectPoolKt$BufferObjectPool$1(r5);
        f84871f = new ObjectPoolKt$BufferObjectNoPool$1();
    }

    public static final int a() {
        return f84866a;
    }

    public static final ObjectPool b() {
        return f84871f;
    }

    public static final ObjectPool c() {
        return f84870e;
    }

    public static final ObjectPool d() {
        return f84869d;
    }
}
