package com.inmobi.media;

import android.content.ContentValues;
import com.google.android.gms.measurement.AppMeasurement;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class N9 extends AbstractC2854d6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2934g9 f47132c;

    public N9(C2934g9 r3) {
        Intrinsics.h(r3, "databaseHelper");
        super(AppMeasurement.CRASH_ORIGIN, r3);
        this.f47132c = r3;
    }

    @Override // com.inmobi.media.AbstractC2854d6
    public final Object b(int r9, ContinuationImpl r10) {
        if ((r10 instanceof M9) == false) goto L7;
        M9 r3 = (M9) r10;
        int r4 = r3.f47062c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f47062c = r4 - Integer.MIN_VALUE;
    L8:
        Object r11 = r3.f47060a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f47062c;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r11);
    L17:
        List r12 = (List) r11;
        ArrayList r13 = new ArrayList(CollectionsKt.y(r12, 10));
        Iterator r14 = r12.iterator();
    L19:
        if (r14.hasNext() == false) goto L21;
        ContentValues r7 = (ContentValues) r14.next();
        Intrinsics.h(r7, "contentValues");
        String r8 = r7.getAsString("eventId");
        String r15 = r7.getAsString("eventType");
        String r16 = r7.getAsString("componentType");
        String r17 = r7.getAsString(HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        String r18 = r7.getAsString("ts");
        Intrinsics.g(r18, "getAsString(...)");
        long r19 = Long.parseLong(r18);
        Intrinsics.e(r8);
        Intrinsics.e(r16);
        Intrinsics.e(r15);
        Q9 r20 = new Q9(r8, r16, r15, r17);
        r20.f48437c = r19;
        Integer r21 = r7.getAsInteger("id");
        Intrinsics.g(r21, "getAsInteger(...)");
        r20.f48438d = r21.intValue();
        r13.add(r20);
        goto L19
    L21:
        return r13;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r11);
        C2934g9 r110 = this.f47132c;
        r3.f47062c = 1;
        r110.getClass();
        r11 = r110.a(new C2831c9(r110, "SELECT * FROM crash ORDER BY ts ASC LIMIT " + r9, null), r3);
        if (r11 != r5) goto L17;
        return r5;
    L7:
        r3 = new M9(this, r10);
        goto L8
    }
}
