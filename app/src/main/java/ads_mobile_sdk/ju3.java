package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ju3 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pu3 f8126a;

    public ju3(pu3 r3) {
        this.f8126a = r3;
        super(0);
    }

    public final void a() {
        pu3 r3 = this.f8126a;
        c24 r4 = pu3.b(r3);
        String r5 = "SqueezebackAdPresenter.close button click";
        Unit r6 = Unit.f86163a;
        pu3.g(r3);     // Catch: Exception -> L6
        yu3 r7 = pu3.a(r3);     // Catch: Exception -> L6
        if (r7 == null) goto L8;
        r7.a();     // Catch: Exception -> L6
    L8:
        r3.b();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        ((i24) r4).a(r5, e);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.f86163a;
    }
}
