package com.inmobi.media;

import android.content.ContentValues;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class C4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2934g9 f46358a;

    public C4(C2934g9 r3) {
        Intrinsics.h(r3, "databaseHelper");
        this.f46358a = r3;
    }

    public final Object a(int r3, long r4, J4 r6) {
        Object r5 = this.f46358a.a("DELETE FROM c_data WHERE id NOT IN (SELECT id FROM (SELECT id FROM c_data WHERE timestamp > " + r4 + " ORDER BY timestamp DESC LIMIT " + r3 + ") foo);", r6);
        if (r5 != IntrinsicsKt.g()) goto L6;
        return r5;
    L6:
        return Unit.f86163a;
    }

    public final Object a(ContinuationImpl r7) {
        if ((r7 instanceof A4) == false) goto L7;
        A4 r3 = (A4) r7;
        int r4 = r3.f46253c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f46253c = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f46251a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f46253c;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r8);
    L17:
        Iterable r9 = (Iterable) r8;
        ArrayList r10 = new ArrayList(CollectionsKt.y(r9, 10));
        Iterator r11 = r9.iterator();
    L19:
        if (r11.hasNext() == false) goto L21;
        ContentValues r12 = (ContentValues) r11.next();
        Intrinsics.h(r12, "<this>");
        String r13 = r12.getAsString("e_data");
        Intrinsics.g(r13, "getAsString(...)");
        Long r14 = r12.getAsLong(CampaignEx.JSON_KEY_TIMESTAMP);
        Intrinsics.g(r14, "getAsLong(...)");
        r10.add(new W5(r13, r14.longValue()));
        goto L19
    L21:
        return r10;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        C2934g9 r15 = this.f46358a;
        r3.f46253c = 1;
        r15.getClass();
        r8 = r15.a(new C2831c9(r15, "SELECT * FROM c_data", null), r3);
        if (r8 != r5) goto L17;
        return r5;
    L7:
        r3 = new A4(this, r7);
        goto L8
    }
}
