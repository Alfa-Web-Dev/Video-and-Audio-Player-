package ads_mobile_sdk;

import java.util.Iterator;
import java.util.Timer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class jg2 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dt1 f7749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ct1 f7750b;

    public jg2(dt1 r3, ct1 r4) {
        this.f7749a = r3;
        this.f7750b = r4;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        dt1 r3 = this.f7749a;
        ct1 r4 = this.f7750b;
        Iterator r5 = r3.f3204e.values().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        ((x9) r5.next()).a();
        goto L4
    L6:
        Timer r6 = new Timer();
        r6.schedule(new bt1(r3, r4, r6), 1000);
        return Unit.f86163a;
    }
}
