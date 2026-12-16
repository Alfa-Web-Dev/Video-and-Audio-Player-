package ads_mobile_sdk;

import androidx.datastore.core.DataStore;
import com.google.common.base.Splitter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes.dex */
public final class fm3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wv1 f4866a;

    public fm3(wv1 r3) {
        Intrinsics.h(r3, "dataStore");
        this.f4866a = r3;
    }

    public static Object a(fm3 r4, Continuation r5) {
        if ((r5 instanceof wl3) == false) goto L7;
        wl3 r3 = (wl3) r5;
        int r6 = r3.f17761c;
        if ((r6 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f17761c = r6 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f17759a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f17761c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L17:
        ul3 r10 = (ul3) r7;
        if (r10.A() == true) goto L20;
        return null;
    L20:
        return r10.w();
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        r3.f17761c = 1;
        r4.getClass();
        r7 = c(r4, r3);
        if (r7 != r8) goto L17;
        return r8;
    L7:
        r3 = new wl3(r4, r5);
        goto L8
    }

    public static Object b(fm3 r4, Continuation r5) {
        if ((r5 instanceof xl3) == false) goto L7;
        xl3 r3 = (xl3) r5;
        int r6 = r3.f18472c;
        if ((r6 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f18472c = r6 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f18470a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f18472c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L18:
        return Boxing.a(((ul3) r7).y());
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        r3.f18472c = 1;
        r4.getClass();
        r7 = c(r4, r3);
        if (r7 != r8) goto L18;
        return r8;
    L7:
        r3 = new xl3(r4, r5);
        goto L8
    }

    public static /* synthetic */ Object c(fm3 r4, Continuation r5) {
        if ((r5 instanceof yl3) == false) goto L7;
        yl3 r3 = (yl3) r5;
        int r6 = r3.f19180c;
        if ((r6 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f19180c = r6 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f19178a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f19180c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L17:
        ul3 r10 = (ul3) r7;
        if (r10 != null) goto L21;
        ul3 r11 = ul3.v();
        Intrinsics.g(r11, "getDefaultInstance(...)");
        return r11;
    L21:
        return r10;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        Flow r12 = ((DataStore) r4.f4866a.get()).getData();
        r3.f19180c = 1;
        r7 = FlowKt.y(r12, r3);
        if (r7 != r8) goto L17;
        return r8;
    L7:
        r3 = new yl3(r4, r5);
        goto L8
    }

    public static Object d(fm3 r4, Continuation r5) {
        if ((r5 instanceof zl3) == false) goto L7;
        zl3 r3 = (zl3) r5;
        int r6 = r3.f20121c;
        if ((r6 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f20121c = r6 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f20119a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f20121c;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L18:
        return Boxing.e(((ul3) r7).z());
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        r3.f20121c = 1;
        r4.getClass();
        r7 = c(r4, r3);
        if (r7 != r8) goto L18;
        return r8;
    L7:
        r3 = new zl3(r4, r5);
        goto L8
    }

    public final Object a(int r3, j r4) {
        Object r5 = a(this, new cm3(r3), r4);
        if (r5 != IntrinsicsKt.g()) goto L6;
        return r5;
    L6:
        return Unit.f86163a;
    }

    public static /* synthetic */ Object a(fm3 r4, Function1 r5, Continuation r6) {
        if ((r6 instanceof dm3) == false) goto L7;
        dm3 r3 = (dm3) r6;
        int r7 = r3.f3016c;
        if ((r7 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f3016c = r7 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f3014a;
        Object r9 = IntrinsicsKt.g();
        int r10 = r3.f3016c;
        if (r10 == 0) goto L15;
        if (r10 != 1) goto L14;
        ResultKt.b(r8);     // Catch: Throwable -> L19
    L23:
    L22:
        return Unit.f86163a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        ResultKt.b(r8);
        DataStore r11 = (DataStore) r4.f4866a.get();     // Catch: Throwable -> L19
        em3 r12 = new em3(r5, null);     // Catch: Throwable -> L19
        r3.f3016c = 1;     // Catch: Throwable -> L19
        if (r11.updateData(r12, r3) != r9) goto L23;
        return r9;
    L19:
        th = move-exception;
        Splitter r13 = j21.f7516a;
        j21.d("Failed to update shared settings: " + th);
    L7:
        r3 = new dm3(r4, r6);
        goto L8
    }
}
