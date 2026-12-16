package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes5.dex */
public final class Uf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uf f47555a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static F8 f47556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C3154p5 f47557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f47558d = null;

    static {
        f47555a = new Uf();
        f47558d = new AtomicBoolean(false);
    }

    public Uf() {
    }

    public final Object a(ContinuationImpl r7) {
        if ((r7 instanceof Sf) == false) goto L7;
        Sf r3 = (Sf) r7;
        int r4 = r3.f47431c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f47431c = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f47429a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f47431c;
        if (r6 == 0) goto L16;
        if (r6 == 1) goto L15;
        if (r6 != 2) goto L14;
        ResultKt.b(r8);
    L53:
        return Unit.f86163a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        ResultKt.b(r8);
    L37:
        C3154p5 r9 = f47557c;
        if (r9 == null) goto L55;
        r3.f47431c = 2;
        C2837cf r10 = r9.f48944d;
        r10.getClass();
        Wf r11 = Wf.f47655b;
        if (r10.f47826d != Wf.f47654a) goto L45;
        r10.f47826d = r11;
        Unit r12 = r10.b();
        if (r12 == IntrinsicsKt.g()) goto L47;
        r12 = Unit.f86163a;
    L47:
        if (r12 == IntrinsicsKt.g()) goto L50;
        r12 = Unit.f86163a;
    L50:
        if (r12 != r5) goto L53;
    L51:
        return r5;
    L45:
        r12 = Unit.f86163a;
    L55:
        return Unit.f86163a;
    L16:
        ResultKt.b(r8);
        C2979i4 r13 = Y3.f47724a;
        Intrinsics.h(AdConfig.class, "clazz");
        if (((AdConfig) Y3.f47724a.a(AdConfig.class)).getPingsV2Config().getEnabled() == true) goto L21;
        return Unit.f86163a;
    L21:
        if (f47558d.compareAndSet(false, true) == false) goto L55;
        C3140og r14 = new C3140og(AbstractC2959h9.b());
        f47556b = new F8(r14);
        f47557c = new C3154p5(r14);
        F8 r15 = f47556b;
        if (r15 == null) goto L37;
        r3.f47431c = 1;
        C3081m7 r16 = r15.f46533d;
        r16.getClass();
        Wf r17 = Wf.f47655b;
        if (r16.f47826d != Wf.f47654a) goto L30;
        r16.f47826d = r17;
        Unit r18 = r16.b();
        if (r18 == IntrinsicsKt.g()) goto L32;
        r18 = Unit.f86163a;
    L32:
        if (r18 == IntrinsicsKt.g()) goto L35;
        r18 = Unit.f86163a;
    L35:
        if (r18 != r5) goto L37;
    L30:
        r18 = Unit.f86163a;
    L7:
        r3 = new Sf(this, r7);
        goto L8
    }

    public final Object b(ContinuationImpl r7) {
        if ((r7 instanceof Tf) == false) goto L7;
        Tf r3 = (Tf) r7;
        int r4 = r3.f47472c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f47472c = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f47470a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f47472c;
        if (r6 == 0) goto L16;
        if (r6 == 1) goto L15;
        if (r6 != 2) goto L14;
        ResultKt.b(r8);
    L49:
        return Unit.f86163a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        ResultKt.b(r8);
    L33:
        C3154p5 r9 = f47557c;
        if (r9 == null) goto L51;
        r3.f47472c = 2;
        Intrinsics.g("p5", AbstractID3v1Tag.TAG);
        C2837cf r10 = r9.f48944d;
        r10.getClass();
        Wf r11 = Wf.f47654a;
        if (r10.f47826d != Wf.f47655b) goto L41;
        r10.f47826d = r11;
        Object r12 = r10.d(r3);
        if (r12 == IntrinsicsKt.g()) goto L43;
        r12 = Unit.f86163a;
    L43:
        if (r12 == IntrinsicsKt.g()) goto L46;
        r12 = Unit.f86163a;
    L46:
        if (r12 != r5) goto L49;
    L47:
        return r5;
    L41:
        r12 = Unit.f86163a;
    L51:
        return Unit.f86163a;
    L16:
        ResultKt.b(r8);
        if (f47558d.compareAndSet(true, false) == false) goto L51;
        F8 r13 = f47556b;
        if (r13 == null) goto L33;
        r3.f47472c = 1;
        C3081m7 r14 = r13.f46533d;
        r14.getClass();
        Wf r15 = Wf.f47654a;
        if (r14.f47826d != Wf.f47655b) goto L26;
        r14.f47826d = r15;
        Object r16 = r14.e(r3);
        if (r16 == IntrinsicsKt.g()) goto L28;
        r16 = Unit.f86163a;
    L28:
        if (r16 == IntrinsicsKt.g()) goto L31;
        r16 = Unit.f86163a;
    L31:
        if (r16 != r5) goto L33;
    L26:
        r16 = Unit.f86163a;
    L7:
        r3 = new Tf(this, r7);
        goto L8
    }
}
