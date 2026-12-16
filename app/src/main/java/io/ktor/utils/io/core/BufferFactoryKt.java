package io.ktor.utils.io.core;

import io.ktor.utils.io.pool.ObjectPool;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\" \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, d2 = {"Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "a", "Lio/ktor/utils/io/pool/ObjectPool;", "()Lio/ktor/utils/io/pool/ObjectPool;", "DefaultChunkedBufferPool", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class BufferFactoryKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ObjectPool f84784a = null;

    static {
        f84784a = new DefaultBufferPool(0, 0, null, 7, null);
    }

    public static final ObjectPool a() {
        return f84784a;
    }
}
