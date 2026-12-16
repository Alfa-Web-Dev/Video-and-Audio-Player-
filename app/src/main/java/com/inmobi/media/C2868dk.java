package com.inmobi.media;

import android.content.ContentValues;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.dk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2868dk extends AbstractC2854d6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2934g9 f48165c;

    public C2868dk(C2934g9 r3) {
        Intrinsics.h(r3, "databaseHelper");
        super("telemetry", r3);
        this.f48165c = r3;
    }

    @Override // com.inmobi.media.AbstractC2854d6
    public final Object b(int r8, ContinuationImpl r9) {
        if ((r9 instanceof C2842ck) == false) goto L7;
        C2842ck r3 = (C2842ck) r9;
        int r4 = r3.f48108c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f48108c = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f48106a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f48108c;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r10);
    L17:
        List r11 = (List) r10;
        ArrayList r12 = new ArrayList(CollectionsKt.y(r11, 10));
        Iterator r13 = r11.iterator();
    L19:
        if (r13.hasNext() == false) goto L21;
        ContentValues r7 = (ContentValues) r13.next();
        Intrinsics.h(r7, "contentValues");
        String r14 = r7.getAsString("eventType");
        String r15 = r7.getAsString(HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        String r16 = r7.getAsString("eventSource");
        String r17 = r7.getAsString("ts");
        Intrinsics.g(r17, "getAsString(...)");
        long r18 = Long.parseLong(r17);
        Intrinsics.e(r14);
        Intrinsics.e(r16);
        C2893ek r19 = new C2893ek(r14, r15, r16);
        r19.f48437c = r18;
        Integer r20 = r7.getAsInteger("id");
        Intrinsics.g(r20, "getAsInteger(...)");
        r19.f48438d = r20.intValue();
        r12.add(r19);
        goto L19
    L21:
        return r12;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r10);
        C2934g9 r21 = this.f48165c;
        r3.f48108c = 1;
        r21.getClass();
        r10 = r21.a(new C2831c9(r21, "SELECT * FROM telemetry ORDER BY ts ASC LIMIT " + r8, null), r3);
        if (r10 != r5) goto L17;
        return r5;
    L7:
        r3 = new C2842ck(this, r9);
        goto L8
    }
}
