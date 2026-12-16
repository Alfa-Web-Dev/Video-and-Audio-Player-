package ads_mobile_sdk;

import android.os.SystemClock;
import com.google.gson.JsonObject;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes.dex */
public final class ea3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zy f3569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Mutex f3570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f3571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f3572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f3573e;

    public ea3(zy r3) {
        Intrinsics.h(r3, "clock");
        this.f3569a = r3;
        this.f3570b = MutexKt.b(false, 1, null);
        this.f3571c = new LinkedHashMap();
        this.f3572d = new LinkedHashMap();
        this.f3573e = new HashSet();
    }

    public static Object a(ea3 r6, String r7, ma3 r8, Continuation r9) {
        if ((r9 instanceof y93) == false) goto L7;
        y93 r3 = (y93) r9;
        int r4 = r3.f18889f;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f18889f = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f18887d;
        Object r5 = IntrinsicsKt.g();
        int r11 = r3.f18889f;
        if (r11 == 0) goto L14;
        if (r11 != 1) goto L13;
        Mutex r12 = r3.f18886c;
        String r13 = r3.f18885b;
        ea3 r14 = r3.f18884a;
        ResultKt.b(r10);
        Mutex r15 = r12;
        r6 = r14;
    L33:
        p14 r16 = (p14) r6.f3572d.get(r13);     // Catch: Throwable -> L26
        if (r16 == null) goto L28;
        yt0 r17 = r16.f12019e;     // Catch: Throwable -> L26
        if (r17 == null) goto L28;
    L29:
        r15.unlock(null);
        return r17;
    L28:
        r17 = yt0.f19341c;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        r15.unlock(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r10);
        r6.getClass();
        r13 = a(r8, r7);
        if (r13 == null) goto L17;
        r15 = r6.f3570b;
        r3.f18884a = r6;
        r3.f18885b = r13;
        r3.f18886c = r15;
        r3.f18889f = 1;
        if (r15.lock(null, r3) != r5) goto L33;
        return r5;
    L17:
        return yt0.f19341c;
    L7:
        r3 = new y93(r6, r9);
        goto L8
    }

    public static /* synthetic */ Object b(ea3 r6, String r7, ma3 r8, Continuation r9) {
        if ((r9 instanceof z93) == false) goto L7;
        z93 r3 = (z93) r9;
        int r4 = r3.f19767f;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f19767f = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f19765d;
        Object r5 = IntrinsicsKt.g();
        int r11 = r3.f19767f;
        if (r11 == 0) goto L14;
        if (r11 != 1) goto L13;
        Mutex r12 = r3.f19764c;
        String r13 = r3.f19763b;
        ea3 r14 = r3.f19762a;
        ResultKt.b(r10);
        Mutex r15 = r12;
        r6 = r14;
    L27:
        Boolean r16 = Boxing.a(r6.f3572d.containsKey(r13));     // Catch: Throwable -> L24
        r15.unlock(null);
        return r16;
    L24:
        th = move-exception;
        r15.unlock(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r10);
        r6.getClass();
        r13 = a(r8, r7);
        if (r13 == null) goto L17;
        r15 = r6.f3570b;
        r3.f19762a = r6;
        r3.f19763b = r13;
        r3.f19764c = r15;
        r3.f19767f = 1;
        if (r15.lock(null, r3) != r5) goto L27;
        return r5;
    L17:
        return Boxing.a(false);
    L7:
        r3 = new z93(r6, r9);
        goto L8
    }

    public static /* synthetic */ Object c(ea3 r6, String r7, ma3 r8, Continuation r9) {
        if ((r9 instanceof aa3) == false) goto L7;
        aa3 r3 = (aa3) r9;
        int r4 = r3.f256f;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f256f = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f254d;
        Object r5 = IntrinsicsKt.g();
        int r11 = r3.f256f;
        if (r11 == 0) goto L14;
        if (r11 != 1) goto L13;
        Mutex r12 = r3.f253c;
        String r13 = r3.f252b;
        ea3 r14 = r3.f251a;
        ResultKt.b(r10);
    L28:
        r14.f3571c.remove(r13);     // Catch: Throwable -> L25
        r14.f3573e.remove(r13);     // Catch: Throwable -> L25
        r12.unlock(null);
        return Unit.f86163a;
    L25:
        th = move-exception;
        r12.unlock(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r10);
        r6.getClass();
        r13 = a(r8, r7);
        if (r13 == null) goto L17;
        Mutex r15 = r6.f3570b;
        r3.f251a = r6;
        r3.f252b = r13;
        r3.f253c = r15;
        r3.f256f = 1;
        if (r15.lock(null, r3) != r5) goto L21;
        return r5;
    L21:
        r14 = r6;
        r12 = r15;
        goto L28
    L17:
        return Unit.f86163a;
    L7:
        r3 = new aa3(r6, r9);
        goto L8
    }

    public static Object d(ea3 r8, String r9, ma3 r10, Continuation r11) {
        if ((r11 instanceof ba3) == false) goto L7;
        ba3 r3 = (ba3) r11;
        int r4 = r3.f1043f;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f1043f = r4 - Integer.MIN_VALUE;
    L8:
        Object r12 = r3.f1041d;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f1043f;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        Mutex r13 = r3.f1040c;
        String r14 = r3.f1039b;
        ea3 r15 = r3.f1038a;
        ResultKt.b(r12);
        Mutex r16 = r13;
        r8 = r15;
    L57:
        p14 r17 = (p14) r8.f3572d.get(r14);     // Catch: Throwable -> L26
        if (r17 != null) goto L28;
        Unit r18 = Unit.f86163a;     // Catch: Throwable -> L26
        r16.unlock(null);
        return r18;
    L28:
        Intrinsics.e(r17);     // Catch: Throwable -> L26
        if (r8.f3573e.contains(r14) == false) goto L34;
        Integer r7 = r17.f12016b;     // Catch: Throwable -> L26
        if (r7 == null) goto L33;
        int r19 = r7.intValue();     // Catch: Throwable -> L26
    L35:
        if (r19 >= 0) goto L37;
        r19 = 0;
    L37:
        if (r19 > 0) goto L41;
        Unit r20 = Unit.f86163a;     // Catch: Throwable -> L26
        r16.unlock(null);
        return r20;
    L41:
        LinkedHashMap r21 = r8.f3571c;     // Catch: Throwable -> L26
        Object r22 = r21.get(r14);     // Catch: Throwable -> L26
        if (r22 != null) goto L44;
        r22 = new ArrayDeque();     // Catch: Throwable -> L26
        r21.put(r14, r22);     // Catch: Throwable -> L26
    L44:
        ArrayDeque r23 = (ArrayDeque) r22;     // Catch: Throwable -> L26
        r8.f3569a.getClass();     // Catch: Throwable -> L26
        long r24 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L26
        r23.add(Boxing.f(r24));     // Catch: Throwable -> L26
        long r25 = r24 - Duration.B(r17.f12017c);     // Catch: Throwable -> L26
    L46:
        if (r23.isEmpty() == true) goto L52;
        if (r23.size() > r19) goto L51;
        if (((Number) r23.first()).longValue() >= r25) goto L52;
    L51:
        CollectionsKt.K(r23);     // Catch: Throwable -> L26
    L52:
        Unit r26 = Unit.f86163a;     // Catch: Throwable -> L26
        r16.unlock(null);
        return r26;
    L33:
        r19 = r17.f12015a;     // Catch: Throwable -> L26
        goto L35
    L34:
        r19 = r17.f12015a;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        r16.unlock(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r12);
        r8.getClass();
        r14 = a(r10, r9);
        if (r14 == null) goto L17;
        r16 = r8.f3570b;
        r3.f1038a = r8;
        r3.f1039b = r14;
        r3.f1040c = r16;
        r3.f1043f = 1;
        if (r16.lock(null, r3) != r5) goto L57;
        return r5;
    L17:
        return Unit.f86163a;
    L7:
        r3 = new ba3(r8, r11);
        goto L8
    }

    public static Object e(ea3 r8, String r9, ma3 r10, Continuation r11) {
        if ((r11 instanceof ca3) == false) goto L7;
        ca3 r3 = (ca3) r11;
        int r4 = r3.f1870f;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f1870f = r4 - Integer.MIN_VALUE;
    L8:
        Object r12 = r3.f1868d;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f1870f;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        Mutex r13 = r3.f1867c;
        String r14 = r3.f1866b;
        ea3 r15 = r3.f1865a;
        ResultKt.b(r12);
        Mutex r16 = r13;
        r8 = r15;
    L64:
        ArrayDeque r17 = (ArrayDeque) r8.f3571c.get(r14);     // Catch: Throwable -> L31
        if (r17 != null) goto L24;
    L59:
        Duration r18 = Duration.k(Duration.f90994b.c());     // Catch: Throwable -> L31
        r16.unlock(null);
        return r18;
    L24:
        if (r17.isEmpty() == true) goto L59;
        p14 r7 = (p14) r8.f3572d.get(r14);     // Catch: Throwable -> L31
        if (r7 != null) goto L33;
        Duration r19 = Duration.k(Duration.f90994b.c());     // Catch: Throwable -> L31
        r16.unlock(null);
        return r19;
    L33:
        Intrinsics.e(r7);     // Catch: Throwable -> L31
        if (r8.f3573e.contains(r14) == false) goto L39;
        Integer r20 = r7.f12016b;     // Catch: Throwable -> L31
        if (r20 == null) goto L38;
        int r21 = r20.intValue();     // Catch: Throwable -> L31
    L40:
        if (r21 >= 0) goto L42;
        r21 = 0;
    L42:
        r8.f3569a.getClass();     // Catch: Throwable -> L31
        long r22 = SystemClock.elapsedRealtime() - Duration.B(r7.f12017c);     // Catch: Throwable -> L31
    L44:
        if (r17.isEmpty() == true) goto L50;
        if (r17.size() > r21) goto L49;
        if (((Number) r17.first()).longValue() >= r22) goto L50;
    L49:
        CollectionsKt.K(r17);     // Catch: Throwable -> L31
    L50:
        if (r21 > 0) goto L52;
    L56:
        Duration r23 = Duration.k(Duration.f90994b.c());     // Catch: Throwable -> L31
        r16.unlock(null);
        return r23;
    L52:
        if (r17.size() < r21) goto L56;
        r8.f3573e.add(r14);     // Catch: Throwable -> L31
        Duration r24 = Duration.k(r7.f12018d);     // Catch: Throwable -> L31
        r16.unlock(null);
        return r24;
    L38:
        r21 = r7.f12015a;     // Catch: Throwable -> L31
        goto L40
    L39:
        r21 = r7.f12015a;     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        r16.unlock(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r12);
        r8.getClass();
        r14 = a(r10, r9);
        if (r14 == null) goto L17;
        r16 = r8.f3570b;
        r3.f1865a = r8;
        r3.f1866b = r14;
        r3.f1867c = r16;
        r3.f1870f = 1;
        if (r16.lock(null, r3) != r5) goto L64;
        return r5;
    L17:
        return Duration.k(Duration.f90994b.c());
    L7:
        r3 = new ca3(r8, r11);
        goto L8
    }

    public final Object b(ma3 r3, String r4, ge2 r5) {
        return e(this, r4, r3, r5);
    }

    public static String a(ma3 r3, String r4) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.length() == 0) goto L12;
        if (r3 != null) goto L9;
        return null;
    L9:
        return r3 + "#" + r4;
    L12:
        return null;
    }

    public final Object a(ma3 r3, String r4, ge2 r5) {
        return b(this, r4, r3, r5);
    }

    public static /* synthetic */ Object a(ea3 r6, JsonObject r7, String r8, ma3 r9, Continuation r10) {
        if ((r10 instanceof da3) == false) goto L7;
        da3 r3 = (da3) r10;
        int r4 = r3.f2671g;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f2671g = r4 - Integer.MIN_VALUE;
    L8:
        Object r11 = r3.f2669e;
        Object r5 = IntrinsicsKt.g();
        int r12 = r3.f2671g;
        if (r12 == 0) goto L14;
        if (r12 != 1) goto L13;
        Mutex r13 = r3.f2668d;
        String r14 = r3.f2667c;
        JsonObject r15 = r3.f2666b;
        ea3 r16 = r3.f2665a;
        ResultKt.b(r11);
        Mutex r17 = r13;
        r6 = r16;
        String r18 = r14;
        r7 = r15;
    L31:
        p14 r19 = o14.a(r7);     // Catch: Throwable -> L24
        if (r19 != null) goto L26;
        r6.f3572d.remove(r18);     // Catch: Throwable -> L24
    L27:
        r17.unlock(null);
        return Unit.f86163a;
    L26:
        r6.f3572d.put(r18, r19);     // Catch: Throwable -> L24
        Unit r20 = Unit.f86163a;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        r17.unlock(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r11);
        r6.getClass();
        r18 = a(r9, r8);
        if (r18 == null) goto L17;
        r17 = r6.f3570b;
        r3.f2665a = r6;
        r3.f2666b = r7;
        r3.f2667c = r18;
        r3.f2668d = r17;
        r3.f2671g = 1;
        if (r17.lock(null, r3) != r5) goto L31;
        return r5;
    L17:
        return Unit.f86163a;
    L7:
        r3 = new da3(r6, r10);
        goto L8
    }
}
