package kotlinx.coroutines;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0084\u0001\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012O\b\u0002\u0010\u000f\u001aI\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u000e2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0095\u0001\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042O\b\u0002\u0010\u000f\u001aI\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010&R[\u0010\u000f\u001aI\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0011\u0010,\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b'\u0010+¨\u0006-"}, d2 = {"Lkotlinx/coroutines/CompletedContinuation;", "R", "", "result", "Lkotlinx/coroutines/CancelHandler;", "cancelHandler", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "value", "Lkotlin/coroutines/CoroutineContext;", "context", "", "onCancellation", "idempotentResume", "cancelCause", "<init>", "(Ljava/lang/Object;Lkotlinx/coroutines/CancelHandler;Lkotlin/jvm/functions/Function3;Ljava/lang/Object;Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/CancellableContinuationImpl;", "cont", "d", "(Lkotlinx/coroutines/CancellableContinuationImpl;Ljava/lang/Throwable;)V", "a", "(Ljava/lang/Object;Lkotlinx/coroutines/CancelHandler;Lkotlin/jvm/functions/Function3;Ljava/lang/Object;Ljava/lang/Throwable;)Lkotlinx/coroutines/CompletedContinuation;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CancelHandler;", "c", "Lkotlin/jvm/functions/Function3;", "e", "Ljava/lang/Throwable;", "()Z", AnalyticsEvents.PARAMETER_SHARE_OUTCOME_CANCELLED, "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
final class CompletedContinuation<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f91091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CancelHandler f91092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function3 f91093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f91094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f91095e;

    public CompletedContinuation(Object r3, CancelHandler r4, Function3 r5, Object r6, Throwable r7) {
        this.f91091a = r3;
        this.f91092b = r4;
        this.f91093c = r5;
        this.f91094d = r6;
        this.f91095e = r7;
    }

    public static /* synthetic */ CompletedContinuation b(CompletedContinuation r3, Object r4, CancelHandler r5, Function3 r6, Object r7, Throwable r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.f91091a;
    L6:
        if ((r9 & 2) == 0) goto L9;
        r5 = r3.f91092b;
    L9:
        if ((r9 & 4) == 0) goto L12;
        r6 = r3.f91093c;
    L12:
        if ((r9 & 8) == 0) goto L15;
        r7 = r3.f91094d;
    L15:
        if ((r9 & 16) == 0) goto L17;
        r8 = r3.f91095e;
    L17:
        Object r11 = r7;
        Throwable r12 = r8;
        Function3 r13 = r6;
        Object r14 = r4;
        return r3.a(r14, r5, r13, r11, r12);
    }

    public final CompletedContinuation a(Object r7, CancelHandler r8, Function3 r9, Object r10, Throwable r11) {
        return new CompletedContinuation(r7, r8, r9, r10, r11);
    }

    public final boolean c() {
        if (this.f91095e == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final void d(CancellableContinuationImpl r3, Throwable r4) {
        CancelHandler r5 = this.f91092b;
        if (r5 == null) goto L5;
        r3.n(r5, r4);
    L5:
        Function3 r6 = this.f91093c;
        if (r6 == null) goto L9;
        r3.p(r6, r4, this.f91091a);
        return;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CompletedContinuation) == true) goto L8;
        return false;
    L8:
        CompletedContinuation r6 = (CompletedContinuation) r5;
        if (Intrinsics.c(this.f91091a, r6.f91091a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f91092b, r6.f91092b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f91093c, r6.f91093c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f91094d, r6.f91094d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f91095e, r6.f91095e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        Object r3 = this.f91091a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        CancelHandler r7 = this.f91092b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        Function3 r10 = this.f91093c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        Object r13 = this.f91094d;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        Throwable r16 = this.f91095e;
        if (r16 == null) goto L23;
        r4 = r16.hashCode();
    L23:
        return r15 + r4;
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f91091a + ", cancelHandler=" + this.f91092b + ", onCancellation=" + this.f91093c + ", idempotentResume=" + this.f91094d + ", cancelCause=" + this.f91095e + ')';
    }

    public /* synthetic */ CompletedContinuation(Object r3, CancelHandler r4, Function3 r5, Object r6, Throwable r7, int r8, DefaultConstructorMarker r9) {
        if ((r8 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r8 & 4) == 0) goto L9;
        r5 = null;
    L9:
        if ((r8 & 8) == 0) goto L12;
        r6 = null;
    L12:
        if ((r8 & 16) == 0) goto L15;
        Throwable r10 = null;
    L14:
        Object r11 = r6;
        this(r3, r4, r5, r11, r10);
        return;
    L15:
        r10 = r7;
        goto L14
    }
}
