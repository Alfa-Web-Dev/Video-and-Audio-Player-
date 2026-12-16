package ads_mobile_sdk;

import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class m12 extends hs0 implements o12 {
    public m12(CoroutineScope r3, Map r4, yj3 r5) {
        Intrinsics.h(r3, "backgroundScope");
        Intrinsics.h(r4, "listeners");
        Intrinsics.h(r5, "serialEventQueue");
        super(r3, r4, r5);
    }

    @Override // ads_mobile_sdk.o12
    public final Object e(Continuation r8) {
        Pair r9 = new Pair(MapsKt.j(), this.f6559b);
        Map r3 = (Map) r9.d();
        Map r10 = (Map) r9.g();
        if (r3.isEmpty() == true) goto L8;
        Iterator r4 = r3.entrySet().iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        Map.Entry r5 = (Map.Entry) r4.next();
        String r6 = (String) r5.getKey();
        js0 r7 = (js0) r5.getValue();
        yj3 r11 = this.f6560c;
        k12 r12 = new k12("onMraidUnload", r6, r7, null);
        r11.getClass();
        Intrinsics.h(r12, "task");
        r11.f19119b.mo3trySendJP2dKIU(r12);
    L8:
        Iterator r13 = r10.entrySet().iterator();
    L10:
        if (r13.hasNext() == false) goto L13;
        Map.Entry r14 = (Map.Entry) r13.next();
        String r15 = (String) r14.getKey();
        js0 r16 = (js0) r14.getValue();
        f34.a(this.f6558a, null, new l12("onMraidUnload", r15, r16, null), 3);
        goto L10
    L13:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.o12
    public final Unit f(Continuation r8) {
        Pair r9 = new Pair(MapsKt.j(), this.f6559b);
        Map r3 = (Map) r9.d();
        Map r10 = (Map) r9.g();
        if (r3.isEmpty() == true) goto L8;
        Iterator r4 = r3.entrySet().iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        Map.Entry r5 = (Map.Entry) r4.next();
        String r6 = (String) r5.getKey();
        js0 r7 = (js0) r5.getValue();
        yj3 r11 = this.f6560c;
        g12 r12 = new g12("onMraidAdResized", r6, r7, null);
        r11.getClass();
        Intrinsics.h(r12, "task");
        r11.f19119b.mo3trySendJP2dKIU(r12);
    L8:
        Iterator r13 = r10.entrySet().iterator();
    L10:
        if (r13.hasNext() == false) goto L13;
        Map.Entry r14 = (Map.Entry) r13.next();
        String r15 = (String) r14.getKey();
        js0 r16 = (js0) r14.getValue();
        f34.a(this.f6558a, null, new h12("onMraidAdResized", r15, r16, null), 3);
        goto L10
    L13:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.o12
    public final Unit j(Continuation r8) {
        Pair r9 = new Pair(MapsKt.j(), this.f6559b);
        Map r3 = (Map) r9.d();
        Map r10 = (Map) r9.g();
        if (r3.isEmpty() == true) goto L8;
        Iterator r4 = r3.entrySet().iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        Map.Entry r5 = (Map.Entry) r4.next();
        String r6 = (String) r5.getKey();
        js0 r7 = (js0) r5.getValue();
        yj3 r11 = this.f6560c;
        i12 r12 = new i12("onMraidResizedAdClosed", r6, r7, null);
        r11.getClass();
        Intrinsics.h(r12, "task");
        r11.f19119b.mo3trySendJP2dKIU(r12);
    L8:
        Iterator r13 = r10.entrySet().iterator();
    L10:
        if (r13.hasNext() == false) goto L13;
        Map.Entry r14 = (Map.Entry) r13.next();
        String r15 = (String) r14.getKey();
        js0 r16 = (js0) r14.getValue();
        f34.a(this.f6558a, null, new j12("onMraidResizedAdClosed", r15, r16, null), 3);
        goto L10
    L13:
        return Unit.f86163a;
    }
}
