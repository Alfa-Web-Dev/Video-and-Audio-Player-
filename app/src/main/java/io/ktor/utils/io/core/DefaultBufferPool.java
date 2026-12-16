package io.ktor.utils.io.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.io.bits.Allocator;
import io.ktor.utils.io.bits.DefaultAllocator;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.pool.DefaultPool;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lio/ktor/utils/io/core/DefaultBufferPool;", "Lio/ktor/utils/io/pool/DefaultPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "", "bufferSize", "capacity", "Lio/ktor/utils/io/bits/Allocator;", "allocator", "<init>", "(IILio/ktor/utils/io/bits/Allocator;)V", CampaignEx.JSON_KEY_AD_Q, "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "instance", "", "p", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "r", "n", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", CmcdData.STREAMING_FORMAT_HLS, "I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lio/ktor/utils/io/bits/Allocator;", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DefaultBufferPool extends DefaultPool<ChunkBuffer> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f84798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Allocator f84799i;

    public /* synthetic */ DefaultBufferPool(int r3, int r4, Allocator r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r3 = 4096;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r4 = 1000;
    L9:
        if ((r6 & 4) == 0) goto L11;
        r5 = DefaultAllocator.f84770a;
    L11:
        this(r3, r4, r5);
    }

    @Override // io.ktor.utils.io.pool.DefaultPool
    public /* bridge */ /* synthetic */ Object b(Object r3) {
        return n((ChunkBuffer) r3);
    }

    @Override // io.ktor.utils.io.pool.DefaultPool
    public /* bridge */ /* synthetic */ void c(Object r3) {
        p((ChunkBuffer) r3);
    }

    @Override // io.ktor.utils.io.pool.DefaultPool
    public /* bridge */ /* synthetic */ Object h() {
        return q();
    }

    @Override // io.ktor.utils.io.pool.DefaultPool
    public /* bridge */ /* synthetic */ void m(Object r3) {
        r((ChunkBuffer) r3);
    }

    protected ChunkBuffer n(ChunkBuffer r3) {
        Intrinsics.h(r3, "instance");
        ChunkBuffer r4 = (ChunkBuffer) super.b(r3);
        r4.K();
        r4.r();
        return r4;
    }

    protected void p(ChunkBuffer r3) {
        Intrinsics.h(r3, "instance");
        this.f84799i.a(r3.h());
        super.c(r3);
        r3.J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected ChunkBuffer q() {
        return new ChunkBuffer(this.f84799i.b(this.f84798h), null, this, 0 == true ? 1 : 0);
    }

    protected void r(ChunkBuffer r3) {
        Intrinsics.h(r3, "instance");
        super.m(r3);
        if (r3 == ChunkBuffer.f84826j.a()) goto L22;
        if (r3 == Buffer.f84777g.a()) goto L20;
        if (r3.F() != 0) goto L18;
        if (r3.D() != null) goto L16;
        if (r3.E() != null) goto L14;
        return;
    L14:
        throw new IllegalStateException("Recycled instance shouldn't be a view or another buffer.");
    L16:
        throw new IllegalStateException("Recycled instance shouldn't be a part of a chain.");
    L18:
        throw new IllegalStateException("Unable to clear buffer: it is still in use.");
    L20:
        throw new IllegalStateException("Empty instance couldn't be recycled");
    L22:
        throw new IllegalStateException("ChunkBuffer.Empty couldn't be recycled");
    }

    public DefaultBufferPool(int r3, int r4, Allocator r5) {
        Intrinsics.h(r5, "allocator");
        super(r4);
        this.f84798h = r3;
        this.f84799i = r5;
    }
}
