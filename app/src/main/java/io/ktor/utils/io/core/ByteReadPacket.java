package io.ktor.utils.io.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\nJ\r\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0004¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/utils/io/core/Input;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "head", "", "remaining", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "<init>", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;JLio/ktor/utils/io/pool/ObjectPool;)V", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/pool/ObjectPool;)V", "h1", "()Lio/ktor/utils/io/core/ByteReadPacket;", "D", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "Lio/ktor/utils/io/bits/Memory;", "destination", "", "offset", "length", "H", "(Ljava/nio/ByteBuffer;II)I", "", CampaignEx.JSON_KEY_AD_K, "()V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Companion", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ByteReadPacket extends Input {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Companion f84791i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ByteReadPacket f84792j = null;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/utils/io/core/ByteReadPacket$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/core/ByteReadPacket;", "Empty", "Lio/ktor/utils/io/core/ByteReadPacket;", "a", "()Lio/ktor/utils/io/core/ByteReadPacket;", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final ByteReadPacket a() {
            return ByteReadPacket.g1();
        }

        private Companion() {
        }
    }

    static {
        f84791i = new Companion(null);
        ChunkBuffer.Companion r3 = ChunkBuffer.f84826j;
        f84792j = new ByteReadPacket(r3.a(), 0, r3.b());
    }

    public ByteReadPacket(ChunkBuffer r3, long r4, ObjectPool r5) {
        Intrinsics.h(r3, "head");
        Intrinsics.h(r5, "pool");
        super(r3, r4, r5);
        s0();
    }

    public static final /* synthetic */ ByteReadPacket g1() {
        return f84792j;
    }

    @Override // io.ktor.utils.io.core.Input
    protected final ChunkBuffer D() {
        return null;
    }

    @Override // io.ktor.utils.io.core.Input
    protected final int H(ByteBuffer r3, int r4, int r5) {
        Intrinsics.h(r3, "destination");
        return 0;
    }

    public final ByteReadPacket h1() {
        return new ByteReadPacket(BuffersKt.a(O()), h0(), a0());
    }

    @Override // io.ktor.utils.io.core.Input
    protected final void k() {
    }

    public String toString() {
        return "ByteReadPacket(" + h0() + " bytes remaining)";
    }

    public ByteReadPacket(ChunkBuffer r3, ObjectPool r4) {
        Intrinsics.h(r3, "head");
        Intrinsics.h(r4, "pool");
        this(r3, BuffersKt.e(r3), r4);
    }
}
