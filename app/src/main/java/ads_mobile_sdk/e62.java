package ads_mobile_sdk;

import androidx.datastore.core.DataStore;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes.dex */
public final class e62 extends gf1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wv1 f3474c;

    public e62(wv1 r3) {
        Intrinsics.h(r3, "dataStore");
        super(w31.f17349w, false);
        this.f3474c = r3;
    }

    public final Object b(String r5, Continuation r6) {
        if ((r6 instanceof a62) == false) goto L7;
        a62 r3 = (a62) r6;
        int r4 = r3.f171d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f171d = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f169b;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f171d;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        r5 = r3.f168a;
        ResultKt.b(r7);
    L18:
        return ((x52) r7).v().get(r5);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        r3.f168a = r5;
        r3.f171d = 1;
        r7 = y(r3);
        if (r7 != r8) goto L18;
        return r8;
    L7:
        r3 = new a62(this, r6);
        goto L8
    }

    @Override // ads_mobile_sdk.gf1
    public final Object w(Continuation r5) {
        if ((r5 instanceof b62) == false) goto L7;
        b62 r3 = (b62) r5;
        int r4 = r3.f953c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f953c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f951a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f953c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L17:
        x52 r9 = (x52) r6;
        return new u21(Unit.f86163a);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        r3.f953c = 1;
        r6 = y(r3);
        if (r6 != r7) goto L17;
        return r7;
    L7:
        r3 = new b62(this, r5);
        goto L8
    }

    public final Object x(Continuation r5) {
        if ((r5 instanceof y52) == false) goto L7;
        y52 r3 = (y52) r5;
        int r4 = r3.f18812c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f18812c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f18810a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f18812c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L18:
        return Boxing.f(((x52) r6).w());
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        r3.f18812c = 1;
        r6 = y(r3);
        if (r6 != r7) goto L18;
        return r7;
    L7:
        r3 = new y52(this, r5);
        goto L8
    }

    public final Object y(Continuation r5) {
        if ((r5 instanceof z52) == false) goto L7;
        z52 r3 = (z52) r5;
        int r4 = r3.f19695c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f19695c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f19693a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f19695c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L17:
        x52 r9 = (x52) r6;
        if (r9 != null) goto L21;
        x52 r10 = x52.x();
        Intrinsics.g(r10, "getDefaultInstance(...)");
        return r10;
    L21:
        return r9;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        Flow r11 = ((DataStore) this.f3474c.get()).getData();
        r3.f19695c = 1;
        r6 = FlowKt.y(r11, r3);
        if (r6 != r7) goto L17;
        return r7;
    L7:
        r3 = new z52(this, r5);
        goto L8
    }
}
