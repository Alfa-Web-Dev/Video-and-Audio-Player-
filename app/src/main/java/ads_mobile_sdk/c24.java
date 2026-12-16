package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface c24 {
    static /* synthetic */ Object b(c24 r4, String r5, ng2 r6, Continuation r7) {
        if ((r7 instanceof b24) == false) goto L7;
        b24 r3 = (b24) r7;
        int r8 = r3.f863e;
        if ((r8 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f863e = r8 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f861c;
        Object r10 = IntrinsicsKt.g();
        int r11 = r3.f863e;
        if (r11 == 0) goto L18;
        if (r11 != 1) goto L17;
        String r12 = r3.f860b;
        c24 r13 = r3.f859a;
        ResultKt.b(r9);     // Catch: Exception -> L14
        return r9;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        ResultKt.b(r9);
        r3.f859a = r4;     // Catch: Exception -> L14
        r3.f860b = r5;     // Catch: Exception -> L14
        r3.f863e = 1;     // Catch: Exception -> L14
        Object r14 = r6.invoke(r3);     // Catch: Exception -> L14
        if (r14 != r10) goto L22;
        return r10;
    L22:
        return r14;
    L14:
        e = move-exception;
        ((i24) r4).a(r5, e);
        return null;
    L7:
        r3 = new b24(r4, r7);
        goto L8
    }

    default Object a(String r3, Function0 r4) {
        Intrinsics.h(r3, "label");
        Intrinsics.h(r4, "block");
        return r4.invoke();
    L5:
        e = move-exception;
        ((i24) this).a(r3, e);
        return null;
    }
}
