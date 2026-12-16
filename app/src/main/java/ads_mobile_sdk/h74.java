package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes.dex */
public interface h74 {
    static {
        Regex r3 = f74.f4383a;
    }

    default Object a() {
        return null;
    }

    Object a(ContinuationImpl r3);

    Object b(ContinuationImpl r3);

    static /* synthetic */ Object a(h74 r4, Continuation r5) {
        if ((r5 instanceof g74) == false) goto L7;
        g74 r3 = (g74) r5;
        int r6 = r3.f5395c;
        if ((r6 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f5395c = r6 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f5393a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f5395c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L17:
        String r10 = (String) r7;
        if (r10 != null) goto L20;
        return null;
    L20:
        MatchResult r11 = Regex.f(f74.f4383a, r10, 0, 2, null);
        if (r11 == null) goto L26;
        MatchResult.Destructured r12 = r11.a();
        if (r12 != null) goto L25;
        return null;
    L25:
        return (String) r12.a().c().get(1);
    L26:
        return null;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        r3.f5395c = 1;
        r7 = r4.a();
        if (r7 != r8) goto L17;
        return r8;
    L7:
        r3 = new g74(r4, r5);
        goto L8
    }
}
