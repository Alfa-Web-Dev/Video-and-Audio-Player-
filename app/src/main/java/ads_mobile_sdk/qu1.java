package ads_mobile_sdk;

import com.google.common.base.Splitter;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class qu1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f13315a;

    public qu1(Map r3) {
        Intrinsics.h(r3, "modifiers");
        this.f13315a = r3;
    }

    public final Object a(ou1 r8, Continuation r9) {
        if ((r9 instanceof pu1) == false) goto L7;
        pu1 r3 = (pu1) r9;
        int r4 = r3.f12618e;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f12618e = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f12616c;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f12618e;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        Iterator r11 = r3.f12615b;
        Object r7 = r3.f12614a;
        ResultKt.b(r10);
    L16:
        if (r11.hasNext() == false) goto L21;
        Map.Entry r12 = (Map.Entry) r11.next();
        String r13 = (String) r12.getKey();
        ev1 r14 = (ev1) r12.getValue();
        Splitter r15 = j21.f7516a;
        j21.c("Configuring JsContext with modifier [" + r13 + "]");
        r3.f12614a = r7;
        r3.f12615b = r11;
        r3.f12618e = 1;
        if (r14.a(r7, r3) != r5) goto L16;
        return r5;
    L21:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r10);
        r7 = r8;
        r11 = this.f13315a.entrySet().iterator();
    L7:
        r3 = new pu1(this, r9);
        goto L8
    }
}
