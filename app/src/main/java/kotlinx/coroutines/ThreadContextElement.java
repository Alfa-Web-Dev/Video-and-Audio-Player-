package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/ThreadContextElement;", ExifInterface.LATITUDE_SOUTH, "Lkotlin/coroutines/CoroutineContext$Element;", "updateThreadContext", "context", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/Object;", "restoreThreadContext", "", "oldState", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ThreadContextElement<S> extends CoroutineContext.Element {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object a(ThreadContextElement r3, Object r4, Function2 r5) {
            return CoroutineContext.Element.DefaultImpls.a(r3, r4, r5);
        }

        public static CoroutineContext.Element b(ThreadContextElement r3, CoroutineContext.Key r4) {
            return CoroutineContext.Element.DefaultImpls.b(r3, r4);
        }

        public static CoroutineContext c(ThreadContextElement r3, CoroutineContext.Key r4) {
            return CoroutineContext.Element.DefaultImpls.c(r3, r4);
        }

        public static CoroutineContext d(ThreadContextElement r3, CoroutineContext r4) {
            return CoroutineContext.Element.DefaultImpls.d(r3, r4);
        }
    }

    void restoreThreadContext(CoroutineContext r3, Object r4);

    Object updateThreadContext(CoroutineContext r3);
}
