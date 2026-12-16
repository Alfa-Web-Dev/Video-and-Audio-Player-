package com.inmobi.media;

import android.content.ContentValues;
import com.inmobi.media.core.config.models.Config;
import com.inmobi.media.core.config.models.RootConfig;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.th, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3265th implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3315vh f49301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f49302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f49303c;

    public C3265th(C3315vh r3, FlowCollector r4, Ref.ObjectRef r5) {
        this.f49301a = r3;
        this.f49302b = r4;
        this.f49303c = r5;
    }

    public final Object a(AbstractC3153p4 r12, Continuation r13) {
        if ((r13 instanceof C3240sh) == false) goto L8;
        C3240sh r3 = (C3240sh) r13;
        int r4 = r3.f49245d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L8;
        r3.f49245d = r4 - Integer.MIN_VALUE;
    L7:
        C3240sh r6 = r3;
        Object r14 = r6.f49243b;
        Object r5 = IntrinsicsKt.g();
        int r7 = r6.f49245d;
        if (r7 == 0) goto L17;
        if (r7 == 1) goto L16;
        if (r7 != 2) goto L15;
        r12 = r6.f49242a;
        ResultKt.b(r14);
    L46:
        if ((((C3178q4) r12).f49046b instanceof RootConfig) == false) goto L51;
        Ref.ObjectRef r15 = this.f49303c;
        r15.f86630a = C3315vh.a(this.f49301a);
    L51:
        return Unit.f86163a;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r12 = r6.f49242a;
        ResultKt.b(r14);
    L42:
        FlowCollector r16 = this.f49302b;
        Config r8 = ((C3178q4) r12).f49046b;
        r6.f49242a = r12;
        r6.f49245d = 2;
        if (r16.emit(r8, r6) != r5) goto L46;
    L44:
        return r5;
    L17:
        ResultKt.b(r14);
        if ((r12 instanceof C3178q4) == false) goto L49;
        C3315vh r17 = this.f49301a;
        C3178q4 r9 = (C3178q4) r12;
        r6.f49242a = r12;
        r6.f49245d = 1;
        int r10 = r9.f49045a;
        if (r10 != 200) goto L30;
        C2774a4 r18 = r17.f49482a;
        Config r11 = r9.f49046b;
        C2934g9 r19 = r18.f47849a;
        Intrinsics.h(r11, "<this>");
        ContentValues r20 = new ContentValues();
        r20.put("config_value", r11.toJson().toString());
        r20.put("config_type", r11.getType());
        r20.put("update_ts", Long.valueOf(r11.getLastUpdateTimeStamp()));
        Object r110 = r19.a("config_db", r20, 5, r6);
        if (r110 == IntrinsicsKt.g()) goto L26;
        r110 = Unit.f86163a;
    L26:
        if (r110 == IntrinsicsKt.g()) goto L40;
        r110 = Unit.f86163a;
    L40:
        if (r110 != r5) goto L42;
    L30:
        if (r10 != 304) goto L39;
        C2774a4 r111 = r17.f49482a;
        String r21 = r9.f49046b.getType();
        long r22 = r9.f49046b.getLastUpdateTimeStamp();
        r111.getClass();
        ContentValues r23 = new ContentValues();
        r23.put("update_ts", Boxing.f(r22));
        r110 = C2934g9.a(r111.f47849a, "config_db", r23, "config_type=?", new String[]{r21}, r6, 16);
        if (r110 == IntrinsicsKt.g()) goto L36;
        r110 = Unit.f86163a;
    L36:
        if (r110 == IntrinsicsKt.g()) goto L40;
        r110 = Unit.f86163a;
        goto L40
    L39:
        r110 = Unit.f86163a;
        goto L40
    L49:
        if ((r12 instanceof C2800b4) == true) goto L51;
        throw new NoWhenBranchMatchedException();
    L8:
        r3 = new C3240sh(this, r13);
        goto L7
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* bridge */ /* synthetic */ Object emit(Object r3, Continuation r4) {
        return a((AbstractC3153p4) r3, r4);
    }
}
