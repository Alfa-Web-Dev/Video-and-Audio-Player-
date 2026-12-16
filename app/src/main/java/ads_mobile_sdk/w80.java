package ads_mobile_sdk;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class w80 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Throwable f17458a;

    public w80(Throwable r3) {
        this.f17458a = r3;
        super(0);
    }

    public final String a() {
        return "Cronet engine initialization failed. Falling back to Java provider: " + this.f17458a.getMessage();
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        return a();
    }
}
