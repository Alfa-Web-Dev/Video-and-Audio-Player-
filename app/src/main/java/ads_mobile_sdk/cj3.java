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
public final class cj3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wv1 f2153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zy f2154b;

    public cj3(wv1 r3, zy r4) {
        Intrinsics.h(r3, "dataStore");
        Intrinsics.h(r4, "clock");
        this.f2153a = r3;
        this.f2154b = r4;
    }

    public static /* synthetic */ Object a(cj3 r4, Continuation r5) {
        if ((r5 instanceof xi3) == false) goto L7;
        xi3 r3 = (xi3) r5;
        int r6 = r3.f18380c;
        if ((r6 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f18380c = r6 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f18378a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f18380c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L17:
        vi3 r10 = (vi3) r7;
        if (r10 != null) goto L21;
        vi3 r11 = vi3.x();
        Intrinsics.g(r11, "getDefaultInstance(...)");
        return r11;
    L21:
        return r10;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        Flow r12 = ((DataStore) r4.f2153a.get()).getData();
        r3.f18380c = 1;
        r7 = FlowKt.y(r12, r3);
        if (r7 != r8) goto L17;
        return r8;
    L7:
        r3 = new xi3(r4, r5);
        goto L8
    }

    public static Object b(cj3 r5, String r6, Continuation r7) {
        if ((r7 instanceof aj3) == false) goto L7;
        aj3 r3 = (aj3) r7;
        int r4 = r3.f548c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f548c = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f546a;
        Object r9 = IntrinsicsKt.g();
        int r10 = r3.f548c;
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
        DataStore r11 = (DataStore) r5.f2153a.get();     // Catch: Exception -> L19
        bj3 r12 = new bj3(r5, r6, null);     // Catch: Exception -> L19
        r3.f548c = 1;     // Catch: Exception -> L19
        if (r11.updateData(r12, r3) != r9) goto L23;
        return r9;
    L19:
        e = move-exception;
        Intrinsics.h(e, "exception");
        z14 r13 = p24.a();
        r13.e().f3038m = false;
        r13.a(e);
    L7:
        r3 = new aj3(r5, r7);
        goto L8
    }

    public static Object a(cj3 r5, String r6, Continuation r7) {
        if ((r7 instanceof yi3) == false) goto L7;
        yi3 r3 = (yi3) r7;
        int r4 = r3.f19098c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f19098c = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f19096a;
        Object r9 = IntrinsicsKt.g();
        int r10 = r3.f19098c;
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
        DataStore r11 = (DataStore) r5.f2153a.get();     // Catch: Exception -> L19
        zi3 r12 = new zi3(r5, r6, null);     // Catch: Exception -> L19
        r3.f19098c = 1;     // Catch: Exception -> L19
        if (r11.updateData(r12, r3) != r9) goto L23;
        return r9;
    L19:
        e = move-exception;
        Intrinsics.h(e, "exception");
        z14 r13 = p24.a();
        r13.e().f3038m = false;
        r13.a(e);
    L7:
        r3 = new yi3(r5, r7);
        goto L8
    }
}
