package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdResponse;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes5.dex */
public final class Yn extends R0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Le f47782b;

    public Yn(Le r3, C3108n9 r4) {
        Intrinsics.h(r3, "networkRequest");
        super(r4);
        this.f47782b = r3;
    }

    @Override // com.inmobi.media.R0
    public final Object a(Continuation r5) {
        if ((r5 instanceof Xn) == false) goto L7;
        Xn r3 = (Xn) r5;
        int r4 = r3.f47719c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f47719c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f47717a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f47719c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L17:
        Ne r9 = (Ne) r6;
        IntRange r10 = Se.f47427a;
        Intrinsics.h(r9, "<this>");
        return r9.d().S(Charsets.f90872b);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        C3223s0 r11 = C3223s0.f49194a;
        Le r12 = this.f47782b;
        r3.f47719c = 1;
        r6 = r11.a(r12, r3);
        if (r6 != r7) goto L17;
        return r7;
    L7:
        r3 = new Xn(this, (ContinuationImpl) r5);
        goto L8
    }

    @Override // com.inmobi.media.R0
    public final Unit a(AdResponse r3, Function1 r4) {
        Objects.toString(r3);
        V0.a(r3, this.f47328a, r4);
        return Unit.f86163a;
    }
}
