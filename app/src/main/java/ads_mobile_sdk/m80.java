package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.chromium.net.UrlRequest;

/* JADX INFO: loaded from: classes.dex */
public final class m80 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UrlRequest f10087a;

    public m80(UrlRequest r3) {
        this.f10087a = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        Throwable r4 = (Throwable) r3;
        this.f10087a.cancel();
        return Unit.f86163a;
    }
}
