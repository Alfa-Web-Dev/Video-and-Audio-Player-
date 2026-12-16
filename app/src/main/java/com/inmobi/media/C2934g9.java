package com.inmobi.media;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.g9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2934g9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3357x9 f48323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3029k5 f48324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SQLiteDatabase f48325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SQLiteDatabase f48326d;

    public C2934g9(C3357x9 r3, C3029k5 r4) {
        Intrinsics.h(r3, "sqLiteOpenHelper");
        Intrinsics.h(r4, "databaseConfig");
        this.f48323a = r3;
        this.f48324b = r4;
    }

    public final Object a(String r3, ContentValues r4, int r5, ContinuationImpl r6) {
        Object r7 = a(new C2908f9(this, new C2857d9(r3, r4, r5, null), null), r6);
        if (r7 != IntrinsicsKt.g()) goto L6;
        return r7;
    L6:
        return Unit.f86163a;
    }

    public static Object a(C2934g9 r8, String r9, ContentValues r10, String r11, String[] r12, ContinuationImpl r13, int r14) {
        if ((r14 & 4) == 0) goto L5;
        String r5 = null;
    L7:
        if ((r14 & 8) == 0) goto L9;
        String[] r6 = null;
    L10:
        r8.getClass();
        Object r15 = r8.a(new C2908f9(r8, new C2882e9(r9, r10, r5, r6, null), null), r13);
        if (r15 != IntrinsicsKt.g()) goto L14;
        return r15;
    L14:
        return Unit.f86163a;
    L9:
        r6 = r12;
        goto L10
    L5:
        r5 = r11;
        goto L7
    }

    public static /* synthetic */ Object a(C2934g9 r3, String r4, String r5, ContinuationImpl r6, int r7) {
        if ((r7 & 2) == 0) goto L6;
        r5 = null;
    L6:
        return r3.a(r4, r5, null, r6);
    }

    public final Object a(String r3, String r4, String[] r5, Continuation r6) {
        Object r7 = a(new C2908f9(this, new Z8(r3, r4, r5, null), null), r6);
        if (r7 != IntrinsicsKt.g()) goto L6;
        return r7;
    L6:
        return Unit.f86163a;
    }

    public final Object a(String r3, ContinuationImpl r4) {
        Object r5 = a(new C2908f9(this, new C2779a9(r3, null), null), r4);
        if (r5 != IntrinsicsKt.g()) goto L6;
        return r5;
    L6:
        return Unit.f86163a;
    }

    public final Object a(Function1 r5, Continuation r6) {
        if ((r6 instanceof C2805b9) == false) goto L7;
        C2805b9 r3 = (C2805b9) r6;
        int r4 = r3.f47959d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f47959d = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f47957b;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f47959d;
        if (r9 != 0) goto L11;
        ResultKt.b(r7);
    L22:
        r3.f47956a = null;
        r3.f47959d = 2;
        Object r10 = r5.invoke(r3);
        if (r10 != r8) goto L25;
        return r8;
    L25:
        return r10;
    L11:
        if (r9 == 1) goto L17;
        if (r9 != 2) goto L16;
        ResultKt.b(r7);
        return r7;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        r5 = r3.f47956a;
        ResultKt.b(r7);
        if (r7 == null) goto L22;
        return r7;
    L7:
        r3 = new C2805b9(this, r6);
        goto L8
    }
}
