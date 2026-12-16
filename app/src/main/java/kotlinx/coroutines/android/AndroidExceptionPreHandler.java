package kotlinx.coroutines.android;

import android.os.Build;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkotlinx/coroutines/android/AndroidExceptionPreHandler;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "<init>", "()V", "Ljava/lang/reflect/Method;", CmcdData.STREAM_TYPE_LIVE, "()Ljava/lang/reflect/Method;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "", "_preHandler", "Ljava/lang/Object;", "kotlinx-coroutines-android"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidExceptionPreHandler extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {

    @Nullable
    private volatile Object _preHandler;

    public AndroidExceptionPreHandler() {
        super(CoroutineExceptionHandler.qp);
        this._preHandler = this;
    }

    private final Method l() {
        Object r3 = this._preHandler;
        if (r3 != this) goto L5;
        Method r4 = null;
        Method r5 = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);     // Catch: Throwable -> L14
        if (Modifier.isPublic(r5.getModifiers()) == false) goto L12;
        if (Modifier.isStatic(r5.getModifiers()) == false) goto L12;
        r4 = r5;
    L12:
        this._preHandler = r4;
        return r4;
    L5:
        return (Method) r3;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext r3, Throwable r4) {
        int r5 = Build.VERSION.SDK_INT;
        if (26 <= r5) goto L5;
        return;
    L5:
        if (r5 >= 28) goto L17;
        Method r6 = l();
        Thread.UncaughtExceptionHandler r7 = null;
        if (r6 == null) goto L9;
        Object r8 = r6.invoke(null, null);
    L11:
        if ((r8 instanceof Thread.UncaughtExceptionHandler) == false) goto L13;
        r7 = (Thread.UncaughtExceptionHandler) r8;
    L13:
        if (r7 == null) goto L18;
        r7.uncaughtException(Thread.currentThread(), r4);
        return;
    L18:
        return;
    L9:
        r8 = null;
        goto L11
    }
}
