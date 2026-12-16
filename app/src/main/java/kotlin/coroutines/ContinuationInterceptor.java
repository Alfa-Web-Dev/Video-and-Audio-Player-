package kotlin.coroutines;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ)\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lkotlin/coroutines/ContinuationInterceptor;", "Lkotlin/coroutines/CoroutineContext$Element;", "T", "Lkotlin/coroutines/Continuation;", "continuation", "interceptContinuation", "(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "", "releaseInterceptedContinuation", "(Lkotlin/coroutines/Continuation;)V", "op", "Key", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ContinuationInterceptor extends CoroutineContext.Element {
    public static final Key op = null;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        public static CoroutineContext.Element a(ContinuationInterceptor r3, CoroutineContext.Key r4) {
            Intrinsics.h(r4, "key");
            if ((r4 instanceof AbstractCoroutineContextKey) == false) goto L11;
            AbstractCoroutineContextKey r5 = (AbstractCoroutineContextKey) r4;
            if (r5.a(r3.getKey()) == false) goto L9;
            CoroutineContext.Element r6 = r5.b(r3);
            if ((r6 instanceof CoroutineContext.Element) == false) goto L9;
            return r6;
        L9:
            return null;
        L11:
            if (ContinuationInterceptor.op != r4) goto L14;
            Intrinsics.f(r3, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
            return r3;
        L14:
            return null;
        }

        public static CoroutineContext b(ContinuationInterceptor r3, CoroutineContext.Key r4) {
            Intrinsics.h(r4, "key");
            if ((r4 instanceof AbstractCoroutineContextKey) == false) goto L11;
            AbstractCoroutineContextKey r5 = (AbstractCoroutineContextKey) r4;
            if (r5.a(r3.getKey()) == true) goto L7;
            return r3;
        L7:
            if (r5.b(r3) != null) goto L9;
            return r3;
        L9:
            return EmptyCoroutineContext.f86389a;
        L11:
            if (ContinuationInterceptor.op == r4) goto L13;
            return r3;
        L13:
            return EmptyCoroutineContext.f86389a;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/coroutines/ContinuationInterceptor$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlin/coroutines/ContinuationInterceptor;", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Key implements CoroutineContext.Key<ContinuationInterceptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Key f86386a = null;

        static {
            f86386a = new Key();
        }

        private Key() {
        }
    }

    static {
        op = Key.f86386a;
    }

    Continuation interceptContinuation(Continuation r3);

    void releaseInterceptedContinuation(Continuation r3);
}
