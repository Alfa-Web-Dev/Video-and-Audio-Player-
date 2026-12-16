package kotlinx.coroutines.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0019\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u001b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000eR\u0013\u0010\u0003\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000eR\u0013\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001f8\u0002X\u0082\u0004R\u0013\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001f8\u0002X\u0082\u0004¨\u0006\""}, d2 = {"Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", "N", "", "prev", "<init>", "(Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;)V", "value", "", "o", "(Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;)Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "n", "g", "()Ljava/lang/Object;", "nextOrClosed", "d", "()Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", "aliveSegmentLeft", "e", "aliveSegmentRight", "f", "next", CmcdData.STREAM_TYPE_LIVE, "isTail", CmcdData.STREAMING_FORMAT_HLS, CampaignEx.JSON_KEY_AD_K, "isRemoved", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class ConcurrentLinkedListNode<N extends ConcurrentLinkedListNode<N>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f92634a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f92635b = null;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        f92634a = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_next$volatile");
        f92635b = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_prev$volatile");
    }

    public ConcurrentLinkedListNode(ConcurrentLinkedListNode r3) {
        this._prev$volatile = r3;
    }

    public static final /* synthetic */ Object a(ConcurrentLinkedListNode r3) {
        return r3.g();
    }

    private final ConcurrentLinkedListNode d() {
        ConcurrentLinkedListNode r3 = h();
    L3:
        if (r3 == null) goto L7;
        if (r3.k() == false) goto L7;
        r3 = (ConcurrentLinkedListNode) j().get(r3);
    L7:
        return r3;
    }

    private final ConcurrentLinkedListNode e() {
        ConcurrentLinkedListNode r3 = f();
        Intrinsics.e(r3);
    L4:
        if (r3.k() == false) goto L9;
        ConcurrentLinkedListNode r4 = r3.f();
        if (r4 == null) goto L9;
        r3 = r4;
    L9:
        return r3;
    }

    private final Object g() {
        return i().get(this);
    }

    private static final /* synthetic */ AtomicReferenceFieldUpdater i() {
        return f92634a;
    }

    private static final /* synthetic */ AtomicReferenceFieldUpdater j() {
        return f92635b;
    }

    public final void b() {
        j().set(this, null);
    }

    public final ConcurrentLinkedListNode f() {
        Object r3 = a(this);
        if (r3 != ConcurrentLinkedListKt.a()) goto L7;
        return null;
    L7:
        return (ConcurrentLinkedListNode) r3;
    }

    public final ConcurrentLinkedListNode h() {
        return (ConcurrentLinkedListNode) j().get(this);
    }

    public abstract boolean k();

    public final boolean l() {
        if (f() != null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean m() {
        return androidx.concurrent.futures.a.a(i(), this, null, ConcurrentLinkedListKt.a());
    }

    public final void n() {
        if (l() == true) goto L21;
    L5:
        ConcurrentLinkedListNode r3 = d();
        ConcurrentLinkedListNode r4 = e();
        AtomicReferenceFieldUpdater r5 = j();
    L6:
        Object r6 = r5.get(r4);
        if (((ConcurrentLinkedListNode) r6) != null) goto L9;
        ConcurrentLinkedListNode r7 = null;
    L11:
        if (androidx.concurrent.futures.a.a(r5, r4, r6, r7) == false) goto L6;
        if (r3 == null) goto L15;
        i().set(r3, r4);
    L15:
        if (r4.k() == false) goto L18;
        if (r4.l() == false) goto L5;
    L18:
        if (r3 == null) goto L31;
        if (r3.k() == true) goto L5;
        return;
    L31:
        return;
    L9:
        r7 = r3;
        goto L11
    }

    public final boolean o(ConcurrentLinkedListNode r3) {
        return androidx.concurrent.futures.a.a(i(), this, null, r3);
    }
}
