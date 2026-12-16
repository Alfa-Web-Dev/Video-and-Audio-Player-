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
public final class c14 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoController.VideoLifecycleCallbacks f1667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1668b;

    public c14(VideoController.VideoLifecycleCallbacks r3, Continuation r4, boolean r5) {
        this.f1667a = r3;
        this.f1668b = r5;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object r3, Continuation r4) {
        return new c14(this.f1667a, r4, this.f1668b);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r3, Object r4) {
        CoroutineScope r5 = (CoroutineScope) r3;
        VideoController.VideoLifecycleCallbacks r6 = this.f1667a;
        return new c14(r6, (Continuation) r4, this.f1668b).invokeSuspend(Unit.f86163a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        IntrinsicsKt.g();
        ResultKt.b(r3);
        this.f1667a.onVideoMute(this.f1668b);
        return Unit.f86163a;
    }
}
