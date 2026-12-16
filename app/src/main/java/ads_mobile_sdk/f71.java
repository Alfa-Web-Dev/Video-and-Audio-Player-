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
public final class f71 implements ev1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f4369a;

    public f71(Map r3) {
        Intrinsics.h(r3, "handlers");
        this.f4369a = r3;
    }

    public final Object a(ou1 r9, Continuation r10) {
        if ((r10 instanceof e71) == false) goto L7;
        e71 r3 = (e71) r10;
        int r4 = r3.f3502e;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f3502e = r4 - Integer.MIN_VALUE;
    L8:
        Object r11 = r3.f3500c;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f3502e;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        Iterator r12 = r3.f3499b;
        ou1 r7 = r3.f3498a;
        ResultKt.b(r11);
    L16:
        if (r12.hasNext() == false) goto L21;
        Map.Entry r13 = (Map.Entry) r12.next();
        String r8 = (String) r13.getKey();
        d71 r14 = (d71) r13.getValue();
        Splitter r15 = j21.f7516a;
        j21.c("Installing gmsg handler for [" + r8 + "] adKey: [" + r14.k() + "]");
        r3.f3498a = r7;
        r3.f3499b = r12;
        r3.f3502e = 1;
        if (r7.a(r8, r14, r3) != r5) goto L16;
        return r5;
    L21:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r11);
        r7 = r9;
        r12 = this.f4369a.entrySet().iterator();
    L7:
        r3 = new e71(this, r10);
        goto L8
    }

    @Override // ads_mobile_sdk.ev1
    public final /* bridge */ /* synthetic */ Object a(Object r3, pu1 r4) {
        return a((ou1) r3, r4);
    }
}
