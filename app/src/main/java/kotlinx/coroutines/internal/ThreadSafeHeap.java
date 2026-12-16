package kotlinx.coroutines.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;

/* JADX INFO: loaded from: classes7.dex */
@InternalCoroutinesApi
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082\u0010¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0011\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\bH\u0001¢\u0006\u0004\b\t\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR$\u0010$\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\fR\u0011\u0010'\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u000b\u0010)\u001a\u00020(8\u0002X\u0082\u0004¨\u0006*"}, d2 = {"Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "", "T", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", CmcdData.OBJECT_TYPE_MANIFEST, "(I)V", CmcdData.STREAM_TYPE_LIVE, "", "g", "()[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "j", "n", "(II)V", "f", "()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "node", "", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "a", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V", "[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "value", "c", "()I", CampaignEx.JSON_KEY_AD_K, "size", "e", "()Z", "isEmpty", "Lkotlinx/atomicfu/AtomicInt;", "_size", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class ThreadSafeHeap<T extends ThreadSafeHeapNode & Comparable<? super T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f92703b = null;
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ThreadSafeHeapNode[] f92704a;

    static {
        f92703b = AtomicIntegerFieldUpdater.newUpdater(ThreadSafeHeap.class, "_size$volatile");
    }

    public ThreadSafeHeap() {
    }

    private static final /* synthetic */ AtomicIntegerFieldUpdater d() {
        return f92703b;
    }

    private final ThreadSafeHeapNode[] g() {
        ThreadSafeHeapNode[] r3 = this.f92704a;
        if (r3 != null) goto L7;
        ThreadSafeHeapNode[] r4 = new ThreadSafeHeapNode[4];
        this.f92704a = r4;
        return r4;
    L7:
        if (c() < r3.length) goto L10;
        Object[] r5 = Arrays.copyOf(r3, c() * 2);
        Intrinsics.g(r5, "copyOf(...)");
        ThreadSafeHeapNode[] r6 = (ThreadSafeHeapNode[]) r5;
        this.f92704a = r6;
        return r6;
    L10:
        return r3;
    }

    private final void k(int r3) {
        d().set(this, r3);
    }

    private final void l(int r6) {
    L2:
        int r3 = r6 * 2;
        int r4 = r3 + 1;
        if (r4 >= c()) goto L13;
        ThreadSafeHeapNode[] r5 = this.f92704a;
        Intrinsics.e(r5);
        int r7 = r3 + 2;
        if (r7 >= c()) goto L10;
        ThreadSafeHeapNode r8 = r5[r7];
        Intrinsics.e(r8);
        ThreadSafeHeapNode r9 = r5[r4];
        Intrinsics.e(r9);
        if (((Comparable) r8).compareTo(r9) >= 0) goto L10;
    L11:
        ThreadSafeHeapNode r10 = r5[r6];
        Intrinsics.e(r10);
        ThreadSafeHeapNode r11 = r5[r7];
        Intrinsics.e(r11);
        if (((Comparable) r10).compareTo(r11) <= 0) goto L17;
        n(r6, r7);
        r6 = r7;
        goto L2
    L17:
        return;
    L10:
        r7 = r4;
        goto L11
    }

    private final void m(int r4) {
    L2:
        if (r4 <= 0) goto L6;
        ThreadSafeHeapNode[] r3 = this.f92704a;
        Intrinsics.e(r3);
        int r5 = (r4 - 1) / 2;
        ThreadSafeHeapNode r6 = r3[r5];
        Intrinsics.e(r6);
        ThreadSafeHeapNode r7 = r3[r4];
        Intrinsics.e(r7);
        if (((Comparable) r6).compareTo(r7) <= 0) goto L10;
        n(r4, r5);
        r4 = r5;
        goto L2
    L10:
        return;
    }

    private final void n(int r4, int r5) {
        ThreadSafeHeapNode[] r3 = this.f92704a;
        Intrinsics.e(r3);
        ThreadSafeHeapNode r6 = r3[r5];
        Intrinsics.e(r6);
        ThreadSafeHeapNode r7 = r3[r4];
        Intrinsics.e(r7);
        r3[r4] = r6;
        r3[r5] = r7;
        r6.setIndex(r4);
        r7.setIndex(r5);
    }

    public final void a(ThreadSafeHeapNode r4) {
        r4.a(this);
        ThreadSafeHeapNode[] r3 = g();
        int r5 = c();
        k(r5 + 1);
        r3[r5] = r4;
        r4.setIndex(r5);
        m(r5);
    }

    public final ThreadSafeHeapNode b() {
        ThreadSafeHeapNode[] r3 = this.f92704a;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3[0];
    }

    public final int c() {
        return d().get(this);
    }

    public final boolean e() {
        if (c() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final ThreadSafeHeapNode f() {
        monitor-enter(this);
        ThreadSafeHeapNode r3 = b();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean h(ThreadSafeHeapNode r3) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (r3.d() != null) goto L6;
        boolean r4 = false;
    L8:
        monitor-exit(this);
        return r4;
    L6:
        i(r3.getIndex());     // Catch: Throwable -> L10
        r4 = true;
        goto L8
    }

    public final ThreadSafeHeapNode i(int r6) {
        ThreadSafeHeapNode[] r3 = this.f92704a;
        Intrinsics.e(r3);
        k(c() - 1);
        if (r6 >= c()) goto L10;
        n(r6, c());
        int r4 = (r6 - 1) / 2;
        if (r6 <= 0) goto L9;
        ThreadSafeHeapNode r5 = r3[r6];
        Intrinsics.e(r5);
        ThreadSafeHeapNode r7 = r3[r4];
        Intrinsics.e(r7);
        if (((Comparable) r5).compareTo(r7) >= 0) goto L9;
        n(r6, r4);
        m(r4);
    L9:
        l(r6);
    L10:
        ThreadSafeHeapNode r8 = r3[c()];
        Intrinsics.e(r8);
        r8.a(null);
        r8.setIndex(-1);
        r3[c()] = null;
        return r8;
    }

    public final ThreadSafeHeapNode j() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (c() <= 0) goto L9;
        ThreadSafeHeapNode r3 = i(0);     // Catch: Throwable -> L7
    L10:
        monitor-exit(this);
        return r3;
    L9:
        r3 = null;
        goto L10
    }
}
