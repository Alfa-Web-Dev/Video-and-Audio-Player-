package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y50 extends FunctionReferenceImpl implements Function2, SuspendFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y50 f18807a = null;

    static {
        f18807a = new y50();
    }

    public y50() {
        super(2, a60.class, "lockWithoutOwner", "lockWithoutOwner(Lkotlinx/coroutines/sync/Mutex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r3, Object r4) {
        Object r5 = ((Mutex) r3).lock(null, (Continuation) r4);
        if (r5 != IntrinsicsKt.g()) goto L6;
        return r5;
    L6:
        return Unit.f86163a;
    }
}
