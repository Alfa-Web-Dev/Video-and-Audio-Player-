package ads_mobile_sdk;

import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f8244a;

    public k(Map r3) {
        Intrinsics.h(r3, "actionHandlers");
        this.f8244a = r3;
    }

    public final Object a(ek3 r7, Continuation r8) {
        if ((r8 instanceof j) == false) goto L7;
        j r3 = (j) r8;
        int r4 = r3.f7460e;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f7460e = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f7458c;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f7460e;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        Iterator r10 = r3.f7457b;
        k r11 = r3.f7456a;
        ResultKt.b(r9);
    L16:
        if (r10.hasNext() == false) goto L25;
        ck3 r12 = (ck3) r10.next();
        JsonObject r13 = r12.f2171b;
        if (r13 == null) goto L16;
        m r14 = (m) r11.f8244a.get(r12.f2170a);
        if (r14 == null) goto L16;
        r3.f7456a = r11;
        r3.f7457b = r10;
        r3.f7460e = 1;
        if (r14.a(r13, r3) != r5) goto L16;
        return r5;
    L25:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r9);
        r10 = r7.f3886c.iterator();
        r11 = this;
    L7:
        r3 = new j(this, r8);
        goto L8
    }
}
