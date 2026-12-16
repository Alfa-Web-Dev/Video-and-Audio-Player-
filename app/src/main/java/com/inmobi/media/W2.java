package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class W2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2934g9 f47631a;

    public W2(C2934g9 r3) {
        Intrinsics.h(r3, "databaseHelper");
        this.f47631a = r3;
    }

    public final Object a(int r18, int r19, ContinuationImpl r20) {
        if ((r20 instanceof T2) == false) goto L7;
        T2 r3 = (T2) r20;
        int r4 = r3.f47459c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f47459c = r4 - Integer.MIN_VALUE;
    L8:
        Object r5 = r3.f47457a;
        Object r6 = IntrinsicsKt.g();
        int r7 = r3.f47459c;
        if (r7 == 0) goto L14;
        if (r7 != 1) goto L13;
        ResultKt.b(r5);
    L17:
        Iterable r8 = (Iterable) r5;
        ArrayList r9 = new ArrayList(CollectionsKt.y(r8, 10));
        Iterator r10 = r8.iterator();
    L19:
        if (r10.hasNext() == false) goto L28;
        ContentValues r11 = (ContentValues) r10.next();
        Intrinsics.h(r11, "<this>");
        LinkedHashMap r12 = new LinkedHashMap();
        String r13 = r11.getAsString("track_extras");
        if (r13 == null) goto L27;
        JSONObject r14 = new JSONObject(r13);     // Catch: Exception -> L29
        Intrinsics.h(r14, "<this>");     // Catch: Exception -> L29
        LinkedHashMap r15 = new LinkedHashMap();     // Catch: Exception -> L29
        Iterator<String> r16 = r14.keys();     // Catch: Exception -> L29
    L24:
        if (r16.hasNext() == false) goto L26;
        String r17 = r16.next();     // Catch: Exception -> L29
        Object r21 = r14.get(r17);     // Catch: Exception -> L29
        Intrinsics.f(r21, "null cannot be cast to non-null type kotlin.String");     // Catch: Exception -> L29
        r15.put(r17, (String) r21);     // Catch: Exception -> L29
        goto L24
    L26:
        r12.putAll(r15);     // Catch: Exception -> L29
    L27:
        Integer r22 = r11.getAsInteger("id");
        Intrinsics.g(r22, "getAsInteger(...)");
        int r23 = r22.intValue();
        String r24 = r11.getAsString("url");
        Intrinsics.g(r24, "getAsString(...)");
        Boolean r25 = r11.getAsBoolean("follow_redirect");
        Intrinsics.g(r25, "getAsBoolean(...)");
        boolean r26 = r25.booleanValue();
        Boolean r110 = r11.getAsBoolean("ping_in_webview");
        Intrinsics.g(r110, "getAsBoolean(...)");
        boolean r111 = r110.booleanValue();
        Integer r112 = r11.getAsInteger("pending_attempts");
        Intrinsics.g(r112, "getAsInteger(...)");
        int r113 = r112.intValue();
        Long r27 = r11.getAsLong("ts");
        Intrinsics.g(r27, "getAsLong(...)");
        long r114 = r27.longValue();
        Long r28 = r11.getAsLong("created_ts");
        Intrinsics.g(r28, "getAsLong(...)");
        r9.add(new S2(r23, r24, r12, r26, r111, r113, r114, r28.longValue()));
        goto L19
    L28:
        return r9;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r5);
        String r29 = "SELECT * FROM click WHERE ts < " + (System.currentTimeMillis() - ((long) r19)) + " ORDER BY ts ASC LIMIT " + r18;
        C2934g9 r30 = this.f47631a;
        r3.f47459c = 1;
        r30.getClass();
        r5 = r30.a(new C2831c9(r30, r29, null), r3);
        if (r5 != r6) goto L17;
        return r6;
    L7:
        r3 = new T2(this, r20);
        goto L8
    }

    public final Object a(ContinuationImpl r7) {
        if ((r7 instanceof U2) == false) goto L7;
        U2 r3 = (U2) r7;
        int r4 = r3.f47520c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f47520c = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f47518a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f47520c;
        boolean r9 = true;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r8);
    L18:
        if (((Number) r8).intValue() != 0) goto L22;
        r9 = false;
    L22:
        return Boxing.a(r9);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        C2934g9 r10 = this.f47631a;
        r3.f47520c = 1;
        r10.getClass();
        r8 = r10.a(new Y8(r10, "SELECT COUNT(*) FROM click", null), r3);
        if (r8 != r5) goto L18;
        return r5;
    L7:
        r3 = new U2(this, r7);
        goto L8
    }
}
