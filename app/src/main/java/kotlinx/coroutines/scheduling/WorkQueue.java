package kotlinx.coroutines.scheduling;

import androidx.concurrent.futures.a;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0017\u001a\u00020\u00162\n\u0010\n\u001a\u00060\bj\u0002`\t2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001f*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010\u001eJ!\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\r¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u00020\u00162\n\u0010\n\u001a\u00060\bj\u0002`\t2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014¢\u0006\u0004\b&\u0010\u0018J\u000f\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010\u001eJ\u0015\u0010)\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010,R\u0014\u00100\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004038\u0002X\u0082\u0004R\u000b\u00106\u001a\u0002058\u0002X\u0082\u0004R\u000b\u00107\u001a\u0002058\u0002X\u0082\u0004R\u000b\u00108\u001a\u0002058\u0002X\u0082\u0004¨\u00069"}, d2 = {"Lkotlinx/coroutines/scheduling/WorkQueue;", "", "<init>", "()V", "Lkotlinx/coroutines/scheduling/Task;", "task", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/scheduling/Task;)Lkotlinx/coroutines/scheduling/Task;", "", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "p", "(I)Lkotlinx/coroutines/scheduling/Task;", "", "onlyBlocking", "o", "(Z)Lkotlinx/coroutines/scheduling/Task;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, CampaignEx.JSON_KEY_AD_Q, "(IZ)Lkotlinx/coroutines/scheduling/Task;", "Lkotlin/jvm/internal/Ref$ObjectRef;", "stolenTaskRef", "", CmcdData.STREAMING_FORMAT_SS, "(ILkotlin/jvm/internal/Ref$ObjectRef;)J", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "queue", "n", "(Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", CmcdData.OBJECT_TYPE_MANIFEST, "()Lkotlinx/coroutines/scheduling/Task;", "", "c", "(Lkotlinx/coroutines/scheduling/Task;)V", CampaignEx.JSON_KEY_AD_K, "fair", "a", "(Lkotlinx/coroutines/scheduling/Task;Z)Lkotlinx/coroutines/scheduling/Task;", "r", CmcdData.STREAM_TYPE_LIVE, "globalQueue", "j", "(Lkotlinx/coroutines/scheduling/GlobalQueue;)V", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "e", "()I", "bufferSize", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "size", "Lkotlinx/atomicfu/AtomicRef;", "lastScheduledTask", "Lkotlinx/atomicfu/AtomicInt;", "producerIndex", "consumerIndex", "blockingTasksInBuffer", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class WorkQueue {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f92765b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f92766c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f92767d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f92768e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f92769a;
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        f92765b = AtomicReferenceFieldUpdater.newUpdater(WorkQueue.class, Object.class, "lastScheduledTask$volatile");
        f92766c = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "producerIndex$volatile");
        f92767d = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "consumerIndex$volatile");
        f92768e = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "blockingTasksInBuffer$volatile");
    }

    public WorkQueue() {
        this.f92769a = new AtomicReferenceArray(128);
    }

    private final Task b(Task r3) {
        if (e() != 127) goto L6;
        return r3;
    L6:
        if (r3.f92756b == false) goto L8;
        d().incrementAndGet(this);
    L8:
        int r4 = h().get(this) & 127;
    L10:
        if (this.f92769a.get(r4) == null) goto L12;
        Thread.yield();
        goto L10
    L12:
        this.f92769a.lazySet(r4, r3);
        h().incrementAndGet(this);
        return null;
    }

    private final void c(Task r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.f92756b == false) goto L8;
        d().decrementAndGet(this);
        return;
    }

    private static final /* synthetic */ AtomicIntegerFieldUpdater d() {
        return f92768e;
    }

    private final int e() {
        return h().get(this) - f().get(this);
    }

    private static final /* synthetic */ AtomicIntegerFieldUpdater f() {
        return f92767d;
    }

    private static final /* synthetic */ AtomicReferenceFieldUpdater g() {
        return f92765b;
    }

    private static final /* synthetic */ AtomicIntegerFieldUpdater h() {
        return f92766c;
    }

    private final Task m() {
    L2:
        int r3 = f().get(this);
        if ((r3 - h().get(this)) == 0) goto L4;
        int r4 = r3 & 127;
        if (f().compareAndSet(this, r3, r3 + 1) == false) goto L2;
        Task r5 = (Task) this.f92769a.getAndSet(r4, null);
        if (r5 == null) goto L2;
        c(r5);
        return r5;
    L4:
        return null;
    }

    private final boolean n(GlobalQueue r3) {
        Task r4 = m();
        if (r4 != null) goto L6;
        return false;
    L6:
        r3.a(r4);
        return true;
    }

    private final Task o(boolean r5) {
    L2:
        Task r3 = (Task) g().get(this);
        if (r3 == null) goto L10;
        if (r3.f92756b != r5) goto L10;
        if (a.a(g(), this, r3, null) == false) goto L2;
        return r3;
    L10:
        int r4 = f().get(this);
        int r6 = h().get(this);
    L11:
        if (r4 == r6) goto L19;
        if (r5 == true) goto L14;
    L16:
        r6 = r6 - 1;
        Task r7 = q(r6, r5);
        if (r7 == null) goto L11;
        return r7;
    L14:
        if (d().get(this) != 0) goto L16;
        return null;
    L19:
        return null;
    }

    private final Task p(int r5) {
        int r3 = f().get(this);
        int r4 = h().get(this);
        boolean r6 = true;
        if (r5 == 1) goto L7;
        r6 = false;
    L7:
        if (r3 == r4) goto L16;
        if (r6 == true) goto L10;
    L12:
        int r7 = r3 + 1;
        Task r8 = q(r3, r6);
        if (r8 != null) goto L15;
        r3 = r7;
        goto L7
    L15:
        return r8;
    L10:
        if (d().get(this) != 0) goto L12;
        return null;
    L16:
        return null;
    }

    private final Task q(int r4, boolean r5) {
        int r6 = r4 & 127;
        Task r3 = (Task) this.f92769a.get(r6);
        if (r3 != null) goto L5;
    L11:
        return null;
    L5:
        if (r3.f92756b != r5) goto L11;
        if (io.ktor.utils.io.pool.a.a(this.f92769a, r6, r3, null) == false) goto L11;
        if (r5 == false) goto L10;
        d().decrementAndGet(this);
    L10:
        return r3;
    }

    private final long s(int r7, Ref.ObjectRef r8) {
    L2:
        Task r3 = (Task) g().get(this);
        if (r3 == null) goto L4;
        if (r3.f92756b == false) goto L8;
        int r4 = 1;
    L10:
        if ((r4 & r7) == 0) goto L11;
        long r5 = TasksKt.f92763f.a() - r3.f92755a;
        long r6 = TasksKt.f92759b;
        if (r5 < r6) goto L15;
        if (a.a(g(), this, r3, null) == false) goto L2;
        r8.f86630a = r3;
        return -1;
    L15:
        return r6 - r5;
    L11:
        return -2;
    L8:
        r4 = 2;
        goto L10
    L4:
        return -2;
    }

    public final Task a(Task r3, boolean r4) {
        if (r4 == true) goto L4;
        Task r5 = (Task) g().getAndSet(this, r3);
        if (r5 != null) goto L10;
        return null;
    L10:
        return b(r5);
    L4:
        return b(r3);
    }

    public final int i() {
        if (g().get(this) == null) goto L7;
        return e() + 1;
    L7:
        return e();
    }

    public final void j(GlobalQueue r3) {
        Task r4 = (Task) g().getAndSet(this, null);
        if (r4 == null) goto L6;
        r3.a(r4);
    L6:
        if (n(r3) == true) goto L6;
    }

    public final Task k() {
        Task r3 = (Task) g().getAndSet(this, null);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return m();
    }

    public final Task l() {
        return o(true);
    }

    public final long r(int r3, Ref.ObjectRef r4) {
        if (r3 != 3) goto L5;
        Task r5 = m();
    L6:
        if (r5 == null) goto L10;
        r4.f86630a = r5;
        return -1;
    L10:
        return s(r3, r4);
    L5:
        r5 = p(r3);
        goto L6
    }
}
