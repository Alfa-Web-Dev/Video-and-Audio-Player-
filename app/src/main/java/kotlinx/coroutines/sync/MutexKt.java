package kotlinx.coroutines.sync;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aA\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0005*\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086H\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r\"\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0011"}, d2 = {"", "locked", "Lkotlinx/coroutines/sync/Mutex;", "a", "(Z)Lkotlinx/coroutines/sync/Mutex;", "T", "", "owner", "Lkotlin/Function0;", "action", "e", "(Lkotlinx/coroutines/sync/Mutex;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/Symbol;", "Lkotlinx/coroutines/internal/Symbol;", "NO_OWNER", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ON_LOCK_ALREADY_LOCKED_BY_OWNER", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MutexKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Symbol f92851a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Symbol f92852b = null;

    static {
        f92851a = new Symbol("NO_OWNER");
        f92852b = new Symbol("ALREADY_LOCKED_BY_OWNER");
    }

    public static final Mutex a(boolean r3) {
        return new MutexImpl(r3);
    }

    public static /* synthetic */ Mutex b(boolean r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r3 = false;
    L6:
        return a(r3);
    }

    public static final /* synthetic */ Symbol c() {
        return f92851a;
    }

    public static final /* synthetic */ Symbol d() {
        return f92852b;
    }

    public static final Object e(Mutex r4, Object r5, Function0 r6, Continuation r7) {
        if ((r7 instanceof MutexKt$withLock$1) == false) goto L7;
        MutexKt$withLock$1 r3 = (MutexKt$withLock$1) r7;
        int r8 = r3.f92857x;
        if ((r8 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f92857x = r8 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f92856w;
        Object r10 = IntrinsicsKt.g();
        int r11 = r3.f92857x;
        if (r11 == 0) goto L14;
        if (r11 != 1) goto L13;
        r6 = (Function0) r3.f92855v;
        r5 = r3.f92854u;
        r4 = (Mutex) r3.f92853t;
        ResultKt.b(r9);
    L23:
        Object r12 = r6.invoke();     // Catch: Throwable -> L20
        InlineMarker.b(1);
        r4.unlock(r5);
        InlineMarker.a(1);
        return r12;
    L20:
        th = move-exception;
        InlineMarker.b(1);
        r4.unlock(r5);
        InlineMarker.a(1);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r9);
        r3.f92853t = r4;
        r3.f92854u = r5;
        r3.f92855v = r6;
        r3.f92857x = 1;
        if (r4.lock(r5, r3) != r10) goto L23;
        return r10;
    L7:
        r3 = new MutexKt$withLock$1(r7);
        goto L8
    }
}
