package ads_mobile_sdk;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ml2 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ol2 f10389a;

    public ml2(ol2 r3) {
        this.f10389a = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context r3 = this.f10389a.f11748b;
        rl2 r4 = rl2.f13873h;
        monitor-enter(rl2.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (rl2.f13873h != null) goto L9;
        rl2.f13873h = new rl2(r3);     // Catch: Throwable -> L7
    L9:
        rl2 r5 = rl2.f13873h;     // Catch: Throwable -> L7
        monitor-exit(rl2.class);     // Catch: Throwable -> L7
        return r5;
    }
}
