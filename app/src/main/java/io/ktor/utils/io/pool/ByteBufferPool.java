package io.ktor.utils.io.pool;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lio/ktor/utils/io/pool/ByteBufferPool;", "Lio/ktor/utils/io/pool/DefaultPool;", "Ljava/nio/ByteBuffer;", "", "capacity", "bufferSize", "<init>", "(II)V", "p", "()Ljava/nio/ByteBuffer;", "instance", "n", "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "", CampaignEx.JSON_KEY_AD_Q, "(Ljava/nio/ByteBuffer;)V", CmcdData.STREAMING_FORMAT_HLS, "I", "getBufferSize", "()I", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ByteBufferPool extends DefaultPool<ByteBuffer> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f85005h;

    public /* synthetic */ ByteBufferPool(int r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = 2000;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = 4096;
    L8:
        this(r3, r4);
    }

    @Override // io.ktor.utils.io.pool.DefaultPool
    public /* bridge */ /* synthetic */ Object b(Object r3) {
        return n((ByteBuffer) r3);
    }

    @Override // io.ktor.utils.io.pool.DefaultPool
    public /* bridge */ /* synthetic */ Object h() {
        return p();
    }

    @Override // io.ktor.utils.io.pool.DefaultPool
    public /* bridge */ /* synthetic */ void m(Object r3) {
        q((ByteBuffer) r3);
    }

    protected ByteBuffer n(ByteBuffer r3) {
        Intrinsics.h(r3, "instance");
        r3.clear();
        r3.order(ByteOrder.BIG_ENDIAN);
        return r3;
    }

    protected ByteBuffer p() {
        ByteBuffer r3 = ByteBuffer.allocate(this.f85005h);
        Intrinsics.e(r3);
        return r3;
    }

    protected void q(ByteBuffer r4) {
        Intrinsics.h(r4, "instance");
        if (r4.capacity() != this.f85005h) goto L10;
        if (r4.isDirect() == true) goto L8;
        return;
    L8:
        throw new IllegalStateException("Check failed.");
    L10:
        throw new IllegalStateException("Check failed.");
    }

    public ByteBufferPool(int r3, int r4) {
        super(r3);
        this.f85005h = r4;
    }
}
