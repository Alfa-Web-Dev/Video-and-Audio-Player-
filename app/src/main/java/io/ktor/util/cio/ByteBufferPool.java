package io.ktor.util.cio;

import androidx.core.view.InputDeviceCompat;
import io.ktor.util.InternalAPI;
import io.ktor.utils.io.pool.DefaultPool;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@InternalAPI
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/util/cio/ByteBufferPool;", "Lio/ktor/utils/io/pool/DefaultPool;", "Ljava/nio/ByteBuffer;", "p", "()Ljava/nio/ByteBuffer;", "instance", "n", "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ByteBufferPool extends DefaultPool<ByteBuffer> {
    @Override // io.ktor.utils.io.pool.DefaultPool
    public /* bridge */ /* synthetic */ Object b(Object r3) {
        return n((ByteBuffer) r3);
    }

    @Override // io.ktor.utils.io.pool.DefaultPool
    public /* bridge */ /* synthetic */ Object h() {
        return p();
    }

    protected ByteBuffer n(ByteBuffer r3) {
        Intrinsics.h(r3, "instance");
        r3.clear();
        return r3;
    }

    protected ByteBuffer p() {
        ByteBuffer r3 = ByteBuffer.allocate(InputDeviceCompat.SOURCE_TOUCHSCREEN);
        Intrinsics.g(r3, "allocate(DEFAULT_BUFFER_SIZE)");
        return r3;
    }
}
