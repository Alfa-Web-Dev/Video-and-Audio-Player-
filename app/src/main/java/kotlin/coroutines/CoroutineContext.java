package kotlin.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001:\u0002\u0011\u0012J(\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H¦\u0002¢\u0006\u0002\u0010\u0007J5\u0010\b\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u0002H\t2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\t0\fH&¢\u0006\u0002\u0010\rJ\u0011\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0002J\u0014\u0010\u0010\u001a\u00020\u00002\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H&¨\u0006\u0013"}, d2 = {"Lkotlin/coroutines/CoroutineContext;", "", "get", ExifInterface.LONGITUDE_EAST, "Lkotlin/coroutines/CoroutineContext$Element;", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "plus", "context", "minusKey", "Key", "Element", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CoroutineContext {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ CoroutineContext a(CoroutineContext r3, Element r4) {
            return c(r3, r4);
        }

        public static CoroutineContext b(CoroutineContext r3, CoroutineContext r4) {
            Intrinsics.h(r4, "context");
            if (r4 != EmptyCoroutineContext.f86389a) goto L6;
            return r3;
        L6:
            return (CoroutineContext) r4.fold(r3, new c());
        }

        private static CoroutineContext c(CoroutineContext r3, Element r4) {
            Intrinsics.h(r3, "acc");
            Intrinsics.h(r4, "element");
            CoroutineContext r5 = r3.minusKey(r4.getKey());
            EmptyCoroutineContext r6 = EmptyCoroutineContext.f86389a;
            if (r5 == r6) goto L5;
            ContinuationInterceptor.Key r7 = ContinuationInterceptor.op;
            ContinuationInterceptor r8 = (ContinuationInterceptor) r5.get(r7);
            if (r8 == null) goto L9;
            CoroutineContext r9 = r5.minusKey(r7);
            if (r9 != r6) goto L15;
            return new CombinedContext(r4, r8);
        L15:
            return new CombinedContext(new CombinedContext(r9, r4), r8);
        L9:
            return new CombinedContext(r5, r4);
        L5:
            return r4;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0006\u001a\u0004\u0018\u0001H\u0007\"\b\b\u0000\u0010\u0007*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0003H\u0096\u0002¢\u0006\u0002\u0010\bJ5\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u0002H\n2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002H\n0\rH\u0016¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016R\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010"}, d2 = {"Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext;", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "get", ExifInterface.LONGITUDE_EAST, "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "minusKey", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Element extends CoroutineContext {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            public static Object a(Element r3, Object r4, Function2 r5) {
                Intrinsics.h(r5, "operation");
                return r5.invoke(r4, r3);
            }

            public static Element b(Element r3, Key r4) {
                Intrinsics.h(r4, "key");
                if (Intrinsics.c(r3.getKey(), r4) == false) goto L6;
                Intrinsics.f(r3, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return r3;
            L6:
                return null;
            }

            public static CoroutineContext c(Element r3, Key r4) {
                Intrinsics.h(r4, "key");
                if (Intrinsics.c(r3.getKey(), r4) == false) goto L7;
                return EmptyCoroutineContext.f86389a;
            L7:
                return r3;
            }

            public static CoroutineContext d(Element r3, CoroutineContext r4) {
                Intrinsics.h(r4, "context");
                return DefaultImpls.b(r3, r4);
            }
        }

        @Override // kotlin.coroutines.CoroutineContext
        Object fold(Object r3, Function2 r4);

        @Override // kotlin.coroutines.CoroutineContext
        Element get(Key r3);

        Key getKey();

        @Override // kotlin.coroutines.CoroutineContext
        CoroutineContext minusKey(Key r3);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/coroutines/CoroutineContext$Key;", ExifInterface.LONGITUDE_EAST, "Lkotlin/coroutines/CoroutineContext$Element;", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Key<E extends Element> {
    }

    Object fold(Object r3, Function2 r4);

    Element get(Key r3);

    CoroutineContext minusKey(Key r3);

    CoroutineContext plus(CoroutineContext r3);
}
