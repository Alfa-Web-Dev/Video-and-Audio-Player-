package com.inmobi.media;

import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: renamed from: com.inmobi.media.p5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3154p5 extends AbstractC2990ig {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2837cf f48944d;

    public C3154p5(C3140og r4) {
        Intrinsics.h(r4, "dao");
        super(r4);
        this.f48944d = new C2837cf(r4, new C3104n5(this), this.f48467c);
    }

    public final Object a(Rf r13, ContinuationImpl r14) {
        if ((r14 instanceof C3129o5) == false) goto L7;
        C3129o5 r3 = (C3129o5) r14;
        int r4 = r3.f48862d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f48862d = r4 - Integer.MIN_VALUE;
    L8:
        Object r15 = r3.f48860b;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f48862d;
        if (r6 == 0) goto L19;
        if (r6 == 1) goto L17;
        if (r6 == 2) goto L16;
        if (r6 != 3) goto L15;
        ResultKt.b(r15);
    L39:
        return Unit.f86163a;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        ResultKt.b(r15);
    L35:
        C2837cf r16 = this.f48944d;
        r3.f48862d = 3;
        if (r16.a(r3) != r5) goto L39;
    L37:
        return r5;
    L17:
        r13 = r3.f48859a;
        ResultKt.b(r15);
    L18:
        Rf r8 = r13;
        boolean r17 = ((Boolean) r15).booleanValue();
        InterfaceC2915fg r18 = null;
        if (r17 == true) goto L29;
        WeakReference r19 = (WeakReference) this.f48466b.get(r8.f47368h);
        if (r19 == null) goto L27;
        r18 = (InterfaceC2915fg) r19.get();
    L27:
        long r9 = System.currentTimeMillis();
        AbstractC2990ig.a(0, "Database capacity exceeded for pings", 2248, r8, r9, r18);
        return Unit.f86163a;
    L29:
        C3140og r110 = this.f48465a;
        r3.f48859a = null;
        r3.f48862d = 2;
        Object r111 = r110.f48904a.a("pings", AbstractC3165pg.a(r8), 4, r3);
        if (r111 == IntrinsicsKt.g()) goto L33;
        r111 = Unit.f86163a;
    L33:
        if (r111 != r5) goto L35;
    L19:
        ResultKt.b(r15);
        Intrinsics.g("p5", AbstractID3v1Tag.TAG);
        String r112 = r13.f47362b;
        String r113 = r13.f47365e;
        r3.f48859a = r13;
        r3.f48862d = 1;
        r15 = a(r113, r3);
        if (r15 != r5) goto L18;
    L7:
        r3 = new C3129o5(this, r14);
        goto L8
    }
}
