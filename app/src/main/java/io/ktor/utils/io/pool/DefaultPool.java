package io.ktor.utils.io.pool;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.muxer.MuxerUtil;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\b&\u0018\u0000 ,*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001-B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0007J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00028\u0000H$¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0014\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\rJ\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u0017J\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lio/ktor/utils/io/pool/DefaultPool;", "", "T", "Lio/ktor/utils/io/pool/ObjectPool;", "", "capacity", "<init>", "(I)V", "instance", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Object;)Z", CampaignEx.JSON_KEY_AD_K, "()Ljava/lang/Object;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "j", "d", "()I", CmcdData.STREAMING_FORMAT_HLS, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/Object;)V", "c", "H0", "Z", "dispose", "()V", "a", "I", "getCapacity", "", ViewHierarchyConstants.DIMENSION_TOP_KEY, "J", "maxIndex", "shift", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "instances", "", "e", "[I", "next", "f", "Companion", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class DefaultPool<T> implements ObjectPool<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f85006f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicLongFieldUpdater f85007g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f85009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f85010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReferenceArray f85011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f85012e;
    private volatile long top;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0018\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lio/ktor/utils/io/pool/DefaultPool$Companion;", "", "()V", "Top", "Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;", "Lio/ktor/utils/io/pool/DefaultPool;", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f85006f = new Companion(null);
        AtomicLongFieldUpdater r3 = AtomicLongFieldUpdater.newUpdater(DefaultPool.class, DefaultPool$Companion$Top$1.f85013b.getName());
        Intrinsics.g(r3, "newUpdater(Owner::class.java, p.name)");
        f85007g = r3;
    }

    public DefaultPool(int r3) {
        this.f85008a = r3;
        if (r3 <= 0) goto L11;
        if (r3 > 536870911) goto L9;
        int r4 = Integer.highestOneBit((r3 * 4) - 1) * 2;
        this.f85009b = r4;
        this.f85010c = Integer.numberOfLeadingZeros(r4) + 1;
        this.f85011d = new AtomicReferenceArray(r4 + 1);
        this.f85012e = new int[r4 + 1];
        return;
    L9:
        throw new IllegalArgumentException(("capacity should be less or equal to 536870911 but it is " + r3).toString());
    L11:
        throw new IllegalArgumentException(("capacity should be positive but it is " + r3).toString());
    }

    public static final /* synthetic */ long a(DefaultPool r3) {
        return r3.top;
    }

    private final int d() {
    L2:
        long r3 = this.top;
        if (r3 == 0) goto L4;
        long r4 = ((r3 >> 32) & MuxerUtil.UNSIGNED_INT_MAX_VALUE) + 1;
        int r6 = (int) (MuxerUtil.UNSIGNED_INT_MAX_VALUE & r3);
        if (r6 == 0) goto L7;
        long r5 = (r4 << 32) | ((long) this.f85012e[r6]);
        if (f85007g.compareAndSet(this, r3, r5) == false) goto L2;
        return r6;
    L7:
        return 0;
    L4:
        return 0;
    }

    private final void j(int r11) {
        if (r11 <= 0) goto L7;
    L3:
        long r3 = this.top;
        long r4 = ((r3 >> 32) & MuxerUtil.UNSIGNED_INT_MAX_VALUE) + 1;
        int r5 = (int) (MuxerUtil.UNSIGNED_INT_MAX_VALUE & r3);
        this.f85012e[r11] = r5;
        AtomicLongFieldUpdater r6 = f85007g;
        if (r6.compareAndSet(this, r3, (r4 << 32) | ((long) r11)) == false) goto L3;
        return;
    L7:
        throw new IllegalArgumentException("index should be positive");
    }

    private final Object k() {
        int r3 = d();
        if (r3 != 0) goto L6;
        return null;
    L6:
        return this.f85011d.getAndSet(r3, null);
    }

    private final boolean l(Object r7) {
        int r3 = ((System.identityHashCode(r7) * (-1640531527)) >>> this.f85010c) + 1;
        int r4 = 0;
    L4:
        if (r4 >= 8) goto L13;
        if (a.a(this.f85011d, r3, null, r7) == true) goto L7;
        r3 = r3 - 1;
        if (r3 != 0) goto L12;
        r3 = this.f85009b;
    L12:
        r4 = r4 + 1;
        goto L4
    L7:
        j(r3);
        return true;
    L13:
        return false;
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final Object H0() {
        Object r3 = k();
        if (r3 == null) goto L9;
        Object r4 = b(r3);
        if (r4 == null) goto L9;
        return r4;
    L9:
        return h();
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void Z(Object r3) {
        Intrinsics.h(r3, "instance");
        m(r3);
        if (l(r3) == true) goto L6;
        c(r3);
        return;
    }

    protected Object b(Object r3) {
        Intrinsics.h(r3, "instance");
        return r3;
    }

    protected void c(Object r3) {
        Intrinsics.h(r3, "instance");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ObjectPool.DefaultImpls.a(this);
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void dispose() {
    L2:
        Object r3 = k();
        if (r3 == null) goto L4;
        c(r3);
        goto L2
    }

    protected abstract Object h();

    protected void m(Object r3) {
        Intrinsics.h(r3, "instance");
    }
}
