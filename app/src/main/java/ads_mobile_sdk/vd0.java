package ads_mobile_sdk;

import androidx.datastore.core.DataStore;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes.dex */
public final class vd0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wv1 f16632a;

    public vd0(wv1 r3) {
        Intrinsics.h(r3, "dataStore");
        this.f16632a = r3;
    }

    public static /* synthetic */ Object a(vd0 r4, Continuation r5) {
        if ((r5 instanceof qd0) == false) goto L7;
        qd0 r3 = (qd0) r5;
        int r6 = r3.f12989c;
        if ((r6 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f12989c = r6 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f12987a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f12989c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L17:
        od0 r10 = (od0) r7;
        if (r10 != null) goto L21;
        od0 r11 = od0.w();
        Intrinsics.g(r11, "getDefaultInstance(...)");
        return r11;
    L21:
        return r10;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        Flow r12 = ((DataStore) r4.f16632a.get()).getData();
        r3.f12989c = 1;
        r7 = FlowKt.y(r12, r3);
        if (r7 != r8) goto L17;
        return r8;
    L7:
        r3 = new qd0(r4, r5);
        goto L8
    }

    public final Object a(Continuation r6) {
        if ((r6 instanceof rd0) == false) goto L7;
        rd0 r3 = (rd0) r6;
        int r4 = r3.f13634c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f13634c = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f13632a;
        Object r5 = IntrinsicsKt.g();
        int r8 = r3.f13634c;
        if (r8 == 0) goto L17;
        if (r8 != 1) goto L16;
        ResultKt.b(r7);     // Catch: Exception -> L13
    L24:
    L23:
        return Unit.f86163a;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        ResultKt.b(r7);
        DataStore r9 = (DataStore) this.f16632a.get();     // Catch: Exception -> L13
        sd0 r10 = new sd0(null);     // Catch: Exception -> L13
        r3.f13634c = 1;     // Catch: Exception -> L13
        if (r9.updateData(r10, r3) != r5) goto L24;
        return r5;
    L13:
        e = move-exception;
        Intrinsics.h(e, "exception");
        z14 r11 = p24.a();
        r11.e().f3038m = false;
        r11.a(e);
    L7:
        r3 = new rd0(this, r6);
        goto L8
    }

    public static Object a(vd0 r4, od0 r5, Continuation r6) {
        if ((r6 instanceof td0) == false) goto L7;
        td0 r3 = (td0) r6;
        int r7 = r3.f15282c;
        if ((r7 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f15282c = r7 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f15280a;
        Object r9 = IntrinsicsKt.g();
        int r10 = r3.f15282c;
        if (r10 == 0) goto L15;
        if (r10 != 1) goto L14;
        ResultKt.b(r8);     // Catch: Exception -> L19
    L23:
    L22:
        return Unit.f86163a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        ResultKt.b(r8);
        DataStore r11 = (DataStore) r4.f16632a.get();     // Catch: Exception -> L19
        ud0 r12 = new ud0(r5, null);     // Catch: Exception -> L19
        r3.f15282c = 1;     // Catch: Exception -> L19
        if (r11.updateData(r12, r3) != r9) goto L23;
        return r9;
    L19:
        e = move-exception;
        Intrinsics.h(e, "exception");
        z14 r13 = p24.a();
        r13.e().f3038m = false;
        r13.a(e);
    L7:
        r3 = new td0(r4, r6);
        goto L8
    }
}
