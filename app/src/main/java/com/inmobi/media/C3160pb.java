package com.inmobi.media;

import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: renamed from: com.inmobi.media.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3160pb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mutex[] f48970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f48971b;

    public C3160pb() {
        Mutex[] r3 = new Mutex[16];
        int r4 = 0;
    L3:
        if (r4 >= 16) goto L5;
        r3[r4] = MutexKt.b(false, 1, null);
        r4 = r4 + 1;
        goto L3
    L5:
        this.f48970a = r3;
        this.f48971b = new LinkedHashMap();
    }

    public final Object a(String r9, ho r10, ContinuationImpl r11) {
        if ((r11 instanceof C3110nb) == false) goto L7;
        C3110nb r3 = (C3110nb) r11;
        int r4 = r3.f48794f;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f48794f = r4 - Integer.MIN_VALUE;
    L8:
        Object r12 = r3.f48792d;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f48794f;
        if (r6 == 0) goto L20;
        if (r6 == 1) goto L19;
        if (r6 != 2) goto L18;
        Mutex r13 = (Mutex) r3.f48790b;
        String r14 = r3.f48789a;
        ResultKt.b(r12);     // Catch: Throwable -> L15
    L33:
        this.f48971b.put(r14, r12);     // Catch: Throwable -> L15
        Object r7 = r12;
        Mutex r15 = r13;
    L37:
        r15.unlock(null);
        return r7;
    L15:
        th = th;
    L39:
        r13.unlock(null);
        throw th;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        Mutex r16 = r3.f48791c;
        Function1 r17 = (Function1) r3.f48790b;
        String r8 = r3.f48789a;
        ResultKt.b(r12);
        r15 = r16;
        r9 = r8;
        Function1 r18 = r17;
    L41:
        r7 = this.f48971b.get(r9);     // Catch: Throwable -> L35
        if (r7 != null) goto L37;
        r3.f48789a = r9;     // Catch: Throwable -> L35
        r3.f48790b = r15;     // Catch: Throwable -> L35
        r3.f48791c = null;     // Catch: Throwable -> L35
        r3.f48794f = 2;     // Catch: Throwable -> L35
        Object r19 = r18.invoke(r3);     // Catch: Throwable -> L35
        if (r19 != r5) goto L32;
    L31:
        return r5;
    L32:
        r14 = r9;
        r13 = r15;
        r12 = r19;
    L35:
        th = th;
        r13 = r15;
        goto L39
    L20:
        ResultKt.b(r12);
        if (r9 == null) goto L23;
        int r110 = r9.hashCode();
    L24:
        r15 = this.f48970a[Math.floorMod(r110, 16)];
        r3.f48789a = r9;
        r3.f48790b = r10;
        r3.f48791c = r15;
        r3.f48794f = 1;
        r18 = r10;
        if (r15.lock(null, r3) != r5) goto L41;
    L23:
        r110 = 0;
    L7:
        r3 = new C3110nb(this, r11);
        goto L8
    }

    public final String toString() {
        String r3 = this.f48971b.toString();
        Intrinsics.g(r3, "toString(...)");
        return r3;
    }

    public final Object a(String r7, ContinuationImpl r8) {
        if ((r8 instanceof C3135ob) == false) goto L7;
        C3135ob r3 = (C3135ob) r8;
        int r4 = r3.f48887e;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f48887e = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f48885c;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f48887e;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        Mutex r10 = r3.f48884b;
        String r11 = r3.f48883a;
        ResultKt.b(r9);
    L28:
        this.f48971b.remove(r11);     // Catch: Throwable -> L25
        r10.unlock(null);
        return Unit.f86163a;
    L25:
        th = move-exception;
        r10.unlock(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r9);
        if (r7 == null) goto L17;
        int r12 = r7.hashCode();
    L18:
        Mutex r13 = this.f48970a[Math.floorMod(r12, 16)];
        r3.f48883a = r7;
        r3.f48884b = r13;
        r3.f48887e = 1;
        if (r13.lock(null, r3) != r5) goto L21;
        return r5;
    L21:
        r11 = r7;
        r10 = r13;
        goto L28
    L17:
        r12 = 0;
    L7:
        r3 = new C3135ob(this, r8);
        goto L8
    }
}
