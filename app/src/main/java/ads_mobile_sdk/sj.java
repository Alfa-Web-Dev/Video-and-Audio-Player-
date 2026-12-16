package ads_mobile_sdk;

import androidx.datastore.core.DataStore;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes.dex */
public final class sj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wv1 f14552a;

    public sj(wv1 r3) {
        Intrinsics.h(r3, "dataStore");
        this.f14552a = r3;
    }

    public final Object a(Continuation r5) {
        if ((r5 instanceof rj) == false) goto L7;
        rj r3 = (rj) r5;
        int r4 = r3.f13778c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f13778c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f13776a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f13778c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L17:
        oj r9 = (oj) r6;
        if (r9 != null) goto L20;
        return null;
    L20:
        return r9.w();
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        Flow r10 = ((DataStore) this.f14552a.get()).getData();
        r3.f13778c = 1;
        r6 = FlowKt.y(r10, r3);
        if (r6 != r7) goto L17;
        return r7;
    L7:
        r3 = new rj(this, r5);
        goto L8
    }
}
