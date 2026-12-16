package io.ktor.utils.io.core.internal;

import androidx.concurrent.futures.a;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.Buffer;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u0000 +2\u00020\u0001:\u0001,B,\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0014R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR(\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR(\u0010&\u001a\u0004\u0018\u00010\u00002\b\u0010#\u001a\u0004\u0018\u00010\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010\fR\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006-"}, d2 = {"Lio/ktor/utils/io/core/internal/ChunkBuffer;", "Lio/ktor/utils/io/core/Buffer;", "Lio/ktor/utils/io/bits/Memory;", "memory", "origin", "Lio/ktor/utils/io/pool/ObjectPool;", "parentPool", "<init>", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/pool/ObjectPool;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "chunk", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "B", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "C", "pool", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lio/ktor/utils/io/pool/ObjectPool;)V", "J", "()V", "z", "K", "", "H", "()Z", "r", CmcdData.STREAMING_FORMAT_HLS, "Lio/ktor/utils/io/pool/ObjectPool;", "getParentPool$ktor_io", "()Lio/ktor/utils/io/pool/ObjectPool;", "<set-?>", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lio/ktor/utils/io/core/internal/ChunkBuffer;", ExifInterface.LONGITUDE_EAST, "newValue", "D", "I", "next", "", "F", "()I", "referenceCount", "j", "Companion", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class ChunkBuffer extends Buffer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Companion f84826j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f84827k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f84828l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ObjectPool f84829m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ObjectPool f84830n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final ChunkBuffer f84831o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final ObjectPool f84832p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final ObjectPool f84833q = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ObjectPool f84834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ChunkBuffer f84835i;

    @NotNull
    private volatile /* synthetic */ Object nextRef;

    @NotNull
    private volatile /* synthetic */ int refCount;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lio/ktor/utils/io/core/internal/ChunkBuffer$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "Pool", "Lio/ktor/utils/io/pool/ObjectPool;", "c", "()Lio/ktor/utils/io/pool/ObjectPool;", "EmptyPool", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Empty", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "a", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final ChunkBuffer a() {
            return ChunkBuffer.w();
        }

        public final ObjectPool b() {
            return ChunkBuffer.x();
        }

        public final ObjectPool c() {
            return ChunkBuffer.y();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        f84826j = new Companion(null);
        f84829m = new ChunkBuffer$Companion$Pool$1();
        ObjectPool<ChunkBuffer> r3 = new ChunkBuffer$Companion$EmptyPool$1();
        f84830n = r3;
        f84831o = new ChunkBuffer(Memory.f84771b.a(), 0 == true ? 1 : 0, r3, 0 == true ? 1 : 0);
        f84832p = new ChunkBuffer$Companion$NoPool$1();
        f84833q = new ChunkBuffer$Companion$NoPoolManuallyManaged$1();
        f84827k = AtomicReferenceFieldUpdater.newUpdater(ChunkBuffer.class, Object.class, "nextRef");
        f84828l = AtomicIntegerFieldUpdater.newUpdater(ChunkBuffer.class, "refCount");
    }

    public /* synthetic */ ChunkBuffer(ByteBuffer r3, ChunkBuffer r4, ObjectPool r5, DefaultConstructorMarker r6) {
        this(r3, r4, r5);
    }

    private final void A(ChunkBuffer r3) {
        if (a.a(f84827k, this, null, r3) == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("This chunk has already a next chunk.");
    }

    public static final /* synthetic */ ChunkBuffer w() {
        return f84831o;
    }

    public static final /* synthetic */ ObjectPool x() {
        return f84830n;
    }

    public static final /* synthetic */ ObjectPool y() {
        return f84829m;
    }

    public final ChunkBuffer B() {
        return (ChunkBuffer) f84827k.getAndSet(this, null);
    }

    public ChunkBuffer C() {
        ChunkBuffer r3 = this.f84835i;
        if (r3 != null) goto L5;
        r3 = this;
    L5:
        r3.z();
        ChunkBuffer r4 = new ChunkBuffer(h(), r3, this.f84834h, null);
        e(r4);
        return r4;
    }

    public final ChunkBuffer D() {
        return (ChunkBuffer) this.nextRef;
    }

    public final ChunkBuffer E() {
        return this.f84835i;
    }

    public final int F() {
        return this.refCount;
    }

    public void G(ObjectPool r3) {
        Intrinsics.h(r3, "pool");
        if (H() == false) goto L14;
        ChunkBuffer r4 = this.f84835i;
        if (r4 == null) goto L8;
        J();
        r4.G(r3);
        return;
    L8:
        ObjectPool r5 = this.f84834h;
        if (r5 == null) goto L12;
        r3 = r5;
    L12:
        r3.Z(this);
        return;
    }

    public final boolean H() {
    L2:
        int r3 = this.refCount;
        if (r3 <= 0) goto L12;
        int r4 = r3 - 1;
        if (f84828l.compareAndSet(this, r3, r4) == false) goto L2;
        if (r4 != 0) goto L9;
        return true;
    L9:
        return false;
    L12:
        throw new IllegalStateException("Unable to release: it is already released.");
    }

    public final void I(ChunkBuffer r3) {
        if (r3 != null) goto L5;
        B();
        return;
    L5:
        A(r3);
    }

    public final void J() {
        if (f84828l.compareAndSet(this, 0, -1) == false) goto L7;
        B();
        this.f84835i = null;
        return;
    L7:
        throw new IllegalStateException("Unable to unlink: buffer is in use.");
    }

    public final void K() {
    L2:
        int r3 = this.refCount;
        if (r3 < 0) goto L12;
        if (r3 > 0) goto L10;
        if (f84828l.compareAndSet(this, r3, 1) == false) goto L2;
        return;
    L10:
        throw new IllegalStateException("This instance is already in use but somehow appeared in the pool.");
    L12:
        throw new IllegalStateException("This instance is already disposed and couldn't be borrowed.");
    }

    @Override // io.ktor.utils.io.core.Buffer
    public final void r() {
        if (this.f84835i != null) goto L7;
        super.r();
        this.nextRef = null;
        return;
    L7:
        throw new IllegalArgumentException("Unable to reset buffer with origin");
    }

    public final void z() {
    L2:
        int r3 = this.refCount;
        if (r3 <= 0) goto L9;
        AtomicIntegerFieldUpdater r4 = f84828l;
        if (r4.compareAndSet(this, r3, r3 + 1) == false) goto L2;
        return;
    L9:
        throw new IllegalStateException("Unable to acquire chunk: it is already released.");
    }

    private ChunkBuffer(ByteBuffer r3, ChunkBuffer r4, ObjectPool r5) {
        super(r3, null);
        this.f84834h = r5;
        if (r4 == this) goto L7;
        this.nextRef = null;
        this.refCount = 1;
        this.f84835i = r4;
        return;
    L7:
        throw new IllegalArgumentException("A chunk couldn't be a view of itself.");
    }
}
