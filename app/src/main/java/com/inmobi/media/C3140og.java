package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3140og {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2934g9 f48904a;

    public C3140og(C2934g9 r3) {
        Intrinsics.h(r3, "databaseHelper");
        this.f48904a = r3;
    }

    public final Object a(Integer r5, String r6, long r7, ContinuationImpl r9) {
        if ((r9 instanceof C3115ng) == false) goto L7;
        C3115ng r3 = (C3115ng) r9;
        int r4 = r3.f48809c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f48809c = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f48807a;
        Object r8 = IntrinsicsKt.g();
        int r11 = r3.f48809c;
        if (r11 == 0) goto L14;
        if (r11 != 1) goto L13;
        ResultKt.b(r10);
    L22:
        Iterable r12 = (Iterable) r10;
        ArrayList r13 = new ArrayList(CollectionsKt.y(r12, 10));
        Iterator r14 = r12.iterator();
    L24:
        if (r14.hasNext() == false) goto L26;
        r13.add(AbstractC3165pg.a((ContentValues) r14.next()));
        goto L24
    L26:
        return r13;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r10);
        if (r5 == null) goto L18;
        String r15 = " LIMIT " + r5.intValue();
        if (r15 == null) goto L18;
    L19:
        String r16 = "SELECT * FROM pings WHERE priority='" + r6 + "' AND retry_count=0 AND time_created<" + r7 + " ORDER BY time_created ASC" + r15;
        C2934g9 r17 = this.f48904a;
        r3.f48809c = 1;
        r17.getClass();
        r10 = r17.a(new C2831c9(r17, r16, null), r3);
        if (r10 != r8) goto L22;
        return r8;
    L18:
        r15 = "";
    L7:
        r3 = new C3115ng(this, r9);
        goto L8
    }

    public final Object b(String r4, ContinuationImpl r5) {
        String r6 = "SELECT COUNT(*) FROM pings WHERE priority='" + r4 + "'";
        C2934g9 r3 = this.f48904a;
        r3.getClass();
        return r3.a(new Y8(r3, r6, null), r5);
    }

    public final Object b(String r7, Integer r8, ContinuationImpl r9) {
        if ((r9 instanceof C3090mg) == false) goto L7;
        C3090mg r3 = (C3090mg) r9;
        int r4 = r3.f48740c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f48740c = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f48738a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f48740c;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r10);
    L22:
        Iterable r11 = (Iterable) r10;
        ArrayList r12 = new ArrayList(CollectionsKt.y(r11, 10));
        Iterator r13 = r11.iterator();
    L24:
        if (r13.hasNext() == false) goto L26;
        r12.add(AbstractC3165pg.a((ContentValues) r13.next()));
        goto L24
    L26:
        return r12;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r10);
        long r14 = System.currentTimeMillis();
        if (r8 == null) goto L18;
        String r15 = " LIMIT " + r8.intValue();
        if (r15 == null) goto L18;
    L19:
        String r16 = "SELECT * FROM pings WHERE priority='" + r7 + "' AND retry_count>=1 AND retryAfter<=" + r14 + " ORDER BY time_created ASC" + r15;
        C2934g9 r17 = this.f48904a;
        r3.f48740c = 1;
        r17.getClass();
        r10 = r17.a(new C2831c9(r17, r16, null), r3);
        if (r10 != r5) goto L22;
        return r5;
    L18:
        r15 = "";
    L7:
        r3 = new C3090mg(this, r9);
        goto L8
    }

    public final Object a(String r7, Integer r8, ContinuationImpl r9) {
        if ((r9 instanceof C3065lg) == false) goto L7;
        C3065lg r3 = (C3065lg) r9;
        int r4 = r3.f48684c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f48684c = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f48682a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f48684c;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r10);
    L22:
        Iterable r11 = (Iterable) r10;
        ArrayList r12 = new ArrayList(CollectionsKt.y(r11, 10));
        Iterator r13 = r11.iterator();
    L24:
        if (r13.hasNext() == false) goto L26;
        r12.add(AbstractC3165pg.a((ContentValues) r13.next()));
        goto L24
    L26:
        return r12;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r10);
        long r14 = System.currentTimeMillis();
        if (r8 == null) goto L18;
        String r15 = " LIMIT " + r8.intValue();
        if (r15 == null) goto L18;
    L19:
        String r16 = "SELECT * FROM pings WHERE priority='" + r7 + "' AND retryAfter<=" + r14 + " ORDER BY time_created ASC" + r15;
        C2934g9 r17 = this.f48904a;
        r3.f48684c = 1;
        r17.getClass();
        r10 = r17.a(new C2831c9(r17, r16, null), r3);
        if (r10 != r5) goto L22;
        return r5;
    L18:
        r15 = "";
    L7:
        r3 = new C3065lg(this, r9);
        goto L8
    }

    public final Object a(String r6, ContinuationImpl r7) {
        if ((r7 instanceof C3040kg) == false) goto L7;
        C3040kg r3 = (C3040kg) r7;
        int r4 = r3.f48588d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f48588d = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f48586b;
        Object r5 = IntrinsicsKt.g();
        int r9 = r3.f48588d;
        if (r9 == 0) goto L17;
        if (r9 == 1) goto L16;
        if (r9 != 2) goto L15;
        Rf r10 = r3.f48585a;
        ResultKt.b(r8);
        return r10;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        ResultKt.b(r8);
    L20:
        Iterable r11 = (Iterable) r8;
        ArrayList r12 = new ArrayList(CollectionsKt.y(r11, 10));
        Iterator r13 = r11.iterator();
    L22:
        if (r13.hasNext() == false) goto L24;
        r12.add(AbstractC3165pg.a((ContentValues) r13.next()));
        goto L22
    L24:
        Rf r14 = (Rf) CollectionsKt.t0(r12);
        if (r14 == null) goto L29;
        C2934g9 r15 = this.f48904a;
        String[] r16 = {r14.f47362b};
        r3.f48585a = r14;
        r3.f48588d = 2;
        if (r15.a("pings", "id=?", r16, r3) != r5) goto L29;
    L28:
        return r5;
    L29:
        return r14;
    L17:
        ResultKt.b(r8);
        C2934g9 r17 = this.f48904a;
        r3.f48588d = 1;
        r17.getClass();
        r8 = r17.a(new C2831c9(r17, "SELECT * FROM pings WHERE priority='" + r6 + "' ORDER BY time_created ASC LIMIT 1", null), r3);
        if (r8 != r5) goto L20;
    L7:
        r3 = new C3040kg(this, r7);
        goto L8
    }

    public final Object a(long r3, ContinuationImpl r5) {
        String r4 = String.valueOf(System.currentTimeMillis() - r3);
        Object r6 = C2934g9.a(this.f48904a, "pings", "time_created<" + r4, r5, 4);
        if (r6 != IntrinsicsKt.g()) goto L6;
        return r6;
    L6:
        return Unit.f86163a;
    }
}
