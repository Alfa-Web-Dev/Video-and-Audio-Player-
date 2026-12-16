package ads_mobile_sdk;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class nl2 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ol2 f11042a;

    public nl2(ol2 r3) {
        this.f11042a = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context r3 = this.f11042a.f11748b;
        tl2 r4 = tl2.f15509h;
        monitor-enter(tl2.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (tl2.f15509h != null) goto L9;
        tl2.f15509h = new tl2(r3);     // Catch: Throwable -> L7
    L9:
        tl2 r5 = tl2.f15509h;     // Catch: Throwable -> L7
        monitor-exit(tl2.class);     // Catch: Throwable -> L7
        return r5;
    }
}
