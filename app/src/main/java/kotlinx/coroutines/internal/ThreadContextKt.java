package kotlinx.coroutines.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ThreadContextElement;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"*\u0010\u0014\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"2\u0010\u0017\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013\"&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00180\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, d2 = {"Lkotlin/coroutines/CoroutineContext;", "context", "", "g", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/Object;", "countOrElement", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;", "oldState", "", "f", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "Lkotlinx/coroutines/internal/Symbol;", "a", "Lkotlinx/coroutines/internal/Symbol;", "NO_THREAD_ELEMENTS", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function2;", "countAll", "Lkotlinx/coroutines/ThreadContextElement;", "c", "findOne", "Lkotlinx/coroutines/internal/ThreadState;", "d", "updateState", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ThreadContextKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Symbol f92695a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function2 f92696b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Function2 f92697c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Function2 f92698d = null;

    static {
        f92695a = new Symbol("NO_THREAD_ELEMENTS");
        f92696b = new f();
        f92697c = new g();
        f92698d = new h();
    }

    public static /* synthetic */ ThreadContextElement a(ThreadContextElement r3, CoroutineContext.Element r4) {
        return e(r3, r4);
    }

    public static /* synthetic */ Object b(Object r3, CoroutineContext.Element r4) {
        return d(r3, r4);
    }

    public static /* synthetic */ ThreadState c(ThreadState r3, CoroutineContext.Element r4) {
        return h(r3, r4);
    }

    private static final Object d(Object r3, CoroutineContext.Element r4) {
        if ((r4 instanceof ThreadContextElement) == true) goto L5;
        return r3;
    L5:
        if ((r3 instanceof Integer) == false) goto L7;
        Integer r5 = (Integer) r3;
    L9:
        if (r5 == null) goto L11;
        int r6 = r5.intValue();
    L12:
        if (r6 != 0) goto L15;
        return r4;
    L15:
        return Integer.valueOf(r6 + 1);
    L11:
        r6 = 1;
        goto L12
    L7:
        r5 = null;
        goto L9
    }

    private static final ThreadContextElement e(ThreadContextElement r3, CoroutineContext.Element r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        if ((r4 instanceof ThreadContextElement) == true) goto L7;
        return null;
    L7:
        return (ThreadContextElement) r4;
    }

    public static final void f(CoroutineContext r3, Object r4) {
        if (r4 != f92695a) goto L6;
        return;
    L6:
        if ((r4 instanceof ThreadState) == false) goto L9;
        ((ThreadState) r4).b(r3);
        return;
    L9:
        Object r5 = r3.fold(null, f92697c);
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((ThreadContextElement) r5).restoreThreadContext(r3, r4);
    }

    public static final Object g(CoroutineContext r3) {
        Object r4 = r3.fold(0, f92696b);
        Intrinsics.e(r4);
        return r4;
    }

    private static final ThreadState h(ThreadState r3, CoroutineContext.Element r4) {
        if ((r4 instanceof ThreadContextElement) == false) goto L5;
        ThreadContextElement r5 = (ThreadContextElement) r4;
        r3.a(r5, r5.updateThreadContext(r3.f92705a));
    L5:
        return r3;
    }

    public static final Object i(CoroutineContext r3, Object r4) {
        if (r4 != null) goto L5;
        r4 = g(r3);
    L5:
        if (r4 != 0) goto L9;
        return f92695a;
    L9:
        if ((r4 instanceof Integer) == true) goto L11;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((ThreadContextElement) r4).updateThreadContext(r3);
    L11:
        return r3.fold(new ThreadState(r3, ((Number) r4).intValue()), f92698d);
    }
}
