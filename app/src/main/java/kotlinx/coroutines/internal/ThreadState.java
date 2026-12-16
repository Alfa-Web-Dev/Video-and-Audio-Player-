package kotlinx.coroutines.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ThreadContextElement;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R$\u0010\u0016\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lkotlinx/coroutines/internal/ThreadState;", "", "Lkotlin/coroutines/CoroutineContext;", "context", "", "n", "<init>", "(Lkotlin/coroutines/CoroutineContext;I)V", "Lkotlinx/coroutines/ThreadContextElement;", "element", "value", "", "a", "(Lkotlinx/coroutines/ThreadContextElement;Ljava/lang/Object;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/coroutines/CoroutineContext;", "", "[Ljava/lang/Object;", "values", "c", "[Lkotlinx/coroutines/ThreadContextElement;", "elements", "d", "I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ThreadState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f92705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f92706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThreadContextElement[] f92707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f92708d;

    public ThreadState(CoroutineContext r3, int r4) {
        this.f92705a = r3;
        this.f92706b = new Object[r4];
        this.f92707c = new ThreadContextElement[r4];
    }

    public final void a(ThreadContextElement r3, Object r4) {
        Object[] r5 = this.f92706b;
        int r6 = this.f92708d;
        r5[r6] = r4;
        ThreadContextElement[] r7 = this.f92707c;
        this.f92708d = r6 + 1;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        r7[r6] = r3;
    }

    public final void b(CoroutineContext r5) {
        int r3 = this.f92707c.length - 1;
        if (r3 < 0) goto L8;
    L4:
        int r4 = r3 - 1;
        ThreadContextElement r6 = this.f92707c[r3];
        Intrinsics.e(r6);
        r6.restoreThreadContext(r5, this.f92706b[r3]);
        if (r4 < 0) goto L10;
        r3 = r4;
        goto L4
    L10:
        return;
    }
}
