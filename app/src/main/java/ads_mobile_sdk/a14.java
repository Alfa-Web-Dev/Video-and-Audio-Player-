package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.VideoController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class a14 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoController.VideoLifecycleCallbacks f89a;

    public a14(VideoController.VideoLifecycleCallbacks r3, Continuation r4) {
        this.f89a = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object r3, Continuation r4) {
        return new a14(this.f89a, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r3, Object r4) {
        CoroutineScope r5 = (CoroutineScope) r3;
        VideoController.VideoLifecycleCallbacks r6 = this.f89a;
        return new a14(r6, (Continuation) r4).invokeSuspend(Unit.f86163a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        IntrinsicsKt.g();
        ResultKt.b(r3);
        this.f89a.onVideoEnd();
        return Unit.f86163a;
    }
}
