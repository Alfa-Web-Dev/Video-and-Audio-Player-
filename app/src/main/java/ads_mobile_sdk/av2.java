package ads_mobile_sdk;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ThreadContextElement;

/* JADX INFO: loaded from: classes.dex */
public final class av2 implements ThreadContextElement {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final zu2 f759b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal f760c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yu2 f761a;

    static {
        f759b = new zu2();
        f760c = new ThreadLocal();
    }

    public av2(yu2 r3) {
        Intrinsics.h(r3, "scope");
        this.f761a = r3;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final Object fold(Object r3, Function2 r4) {
        return ThreadContextElement.DefaultImpls.a(this, r3, r4);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(CoroutineContext.Key r3) {
        return ThreadContextElement.DefaultImpls.b(this, r3);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key getKey() {
        return f759b;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key r3) {
        return ThreadContextElement.DefaultImpls.c(this, r3);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext r3) {
        return ThreadContextElement.DefaultImpls.d(this, r3);
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public final void restoreThreadContext(CoroutineContext r3, Object r4) {
        yu2 r5 = (yu2) r4;
        Intrinsics.h(r3, "context");
        if (r5 != null) goto L6;
        f760c.remove();
        return;
    L6:
        f760c.set(r5);
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public final Object updateThreadContext(CoroutineContext r3) {
        Intrinsics.h(r3, "context");
        ThreadLocal r4 = f760c;
        yu2 r5 = (yu2) r4.get();
        r4.set(this.f761a);
        return r5;
    }

    public av2(String r3, ma3 r4, bv2 r5) {
        Intrinsics.h(r3, "preloadId");
        Intrinsics.h(r4, "requestType");
        Intrinsics.h(r5, "callbackType");
        this(new yu2(r3, r4, r5));
    }
}
