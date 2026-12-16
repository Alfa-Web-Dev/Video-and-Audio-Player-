package kotlinx.coroutines.android;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0014\"\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroid/os/Looper;", "", "async", "Landroid/os/Handler;", "c", "(Landroid/os/Looper;Z)Landroid/os/Handler;", "Lkotlinx/coroutines/CancellableContinuation;", "", "cont", "", "f", "(Lkotlinx/coroutines/CancellableContinuation;)V", "Landroid/view/Choreographer;", "choreographer", "d", "(Landroid/view/Choreographer;Lkotlinx/coroutines/CancellableContinuation;)V", "Lkotlinx/coroutines/android/HandlerDispatcher;", "a", "Lkotlinx/coroutines/android/HandlerDispatcher;", "getMain$annotations", "()V", "Main", "Landroid/view/Choreographer;", "kotlinx-coroutines-android"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class HandlerDispatcherKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HandlerDispatcher f91221a = null;

    @Nullable
    private static volatile Choreographer choreographer;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object r3 = null;
        Object[] r4 = 0;
        Object[] r5 = 0;
        Result.Companion r6 = Result.f86128b;     // Catch: Throwable -> L5
        Object[] r7 = r5 == true ? 1 : 0;
        Object r8 = Result.b(new HandlerContext(c(Looper.getMainLooper(), true), r7, 2, r4 == true ? 1 : 0));     // Catch: Throwable -> L5
    L8:
        if (Result.h(r8) == true) goto L11;
        r3 = r8;
    L11:
        f91221a = (HandlerDispatcher) r3;
        return;
    L5:
        th = move-exception;
        Result.Companion r9 = Result.f86128b;
        r8 = Result.b(ResultKt.a(th));
        goto L8
    }

    public static /* synthetic */ void a(CancellableContinuation r3, long r4) {
        e(r3, r4);
    }

    public static final /* synthetic */ void b(CancellableContinuation r3) {
        f(r3);
    }

    public static final Handler c(Looper r4, boolean r5) {
        if (r5 == false) goto L13;
        if (Build.VERSION.SDK_INT < 28) goto L14;
        Object r6 = Handler.class.getDeclaredMethod("createAsync", new Class[]{Looper.class}).invoke(null, new Object[]{r4});
        Intrinsics.f(r6, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) r6;
    L14:
        Constructor r7 = Handler.class.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE});     // Catch: NoSuchMethodException -> L10
        return (Handler) r7.newInstance(new Object[]{r4, null, Boolean.TRUE});
    L11:
        return new Handler(r4);
    L13:
        return new Handler(r4);
    }

    private static final void d(Choreographer r3, final CancellableContinuation r4) {
        r3.postFrameCallback(new d(r4));
    }

    private static final void e(CancellableContinuation r3, long r4) {
        r3.v(Dispatchers.c(), Long.valueOf(r4));
    }

    private static final void f(CancellableContinuation r3) {
        Choreographer r4 = choreographer;
        if (r4 != null) goto L5;
        r4 = Choreographer.getInstance();
        Intrinsics.e(r4);
        choreographer = r4;
    L5:
        d(r4, r3);
    }
}
