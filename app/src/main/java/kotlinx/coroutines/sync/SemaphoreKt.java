package kotlinx.coroutines.sync;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.SystemPropsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086H\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011\"\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015\"\u0014\u0010\u001a\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015\"\u0014\u0010\u001c\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015\"\u0014\u0010\u001e\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011¨\u0006\u001f"}, d2 = {"", "permits", "acquiredPermits", "Lkotlinx/coroutines/sync/Semaphore;", "a", "(II)Lkotlinx/coroutines/sync/Semaphore;", "T", "Lkotlin/Function0;", "action", CampaignEx.JSON_KEY_AD_K, "(Lkotlinx/coroutines/sync/Semaphore;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "Lkotlinx/coroutines/sync/SemaphoreSegment;", "prev", "j", "(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", "I", "MAX_SPIN_CYCLES", "Lkotlinx/coroutines/internal/Symbol;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/internal/Symbol;", "PERMIT", "c", "TAKEN", "d", "BROKEN", "e", "CANCELLED", "f", "SEGMENT_SIZE", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SemaphoreKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f92867a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Symbol f92868b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Symbol f92869c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Symbol f92870d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Symbol f92871e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f92872f = 0;

    static {
        f92867a = SystemPropsKt.g("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
        f92868b = new Symbol("PERMIT");
        f92869c = new Symbol("TAKEN");
        f92870d = new Symbol("BROKEN");
        f92871e = new Symbol("CANCELLED");
        f92872f = SystemPropsKt.g("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);
    }

    public static final Semaphore a(int r3, int r4) {
        return new SemaphoreImpl(r3, r4);
    }

    public static /* synthetic */ Semaphore b(int r3, int r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r4 = 0;
    L6:
        return a(r3, r4);
    }

    public static final /* synthetic */ SemaphoreSegment c(long r3, SemaphoreSegment r4) {
        return j(r3, r4);
    }

    public static final /* synthetic */ Symbol d() {
        return f92870d;
    }

    public static final /* synthetic */ Symbol e() {
        return f92871e;
    }

    public static final /* synthetic */ int f() {
        return f92867a;
    }

    public static final /* synthetic */ Symbol g() {
        return f92868b;
    }

    public static final /* synthetic */ int h() {
        return f92872f;
    }

    public static final /* synthetic */ Symbol i() {
        return f92869c;
    }

    private static final SemaphoreSegment j(long r3, SemaphoreSegment r4) {
        return new SemaphoreSegment(r3, r4, 0);
    }

    public static final Object k(Semaphore r4, Function0 r5, Continuation r6) {
        if ((r6 instanceof SemaphoreKt$withPermit$1) == false) goto L7;
        SemaphoreKt$withPermit$1 r3 = (SemaphoreKt$withPermit$1) r6;
        int r7 = r3.f92876w;
        if ((r7 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f92876w = r7 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f92875v;
        Object r9 = IntrinsicsKt.g();
        int r10 = r3.f92876w;
        if (r10 == 0) goto L14;
        if (r10 != 1) goto L13;
        r5 = (Function0) r3.f92874u;
        r4 = (Semaphore) r3.f92873t;
        ResultKt.b(r8);
    L23:
        Object r11 = r5.invoke();     // Catch: Throwable -> L20
        InlineMarker.b(1);
        r4.release();
        InlineMarker.a(1);
        return r11;
    L20:
        th = move-exception;
        InlineMarker.b(1);
        r4.release();
        InlineMarker.a(1);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        r3.f92873t = r4;
        r3.f92874u = r5;
        r3.f92876w = 1;
        if (r4.b(r3) != r9) goto L23;
        return r9;
    L7:
        r3 = new SemaphoreKt$withPermit$1(r6);
        goto L8
    }
}
