package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.inmobi.media.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2978i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3052l3 f48439a;

    public C2978i3(InterfaceC3052l3 r3) {
        Intrinsics.h(r3, "mEventHandler");
        this.f48439a = r3;
    }

    public static final Unit b(S2 r3) {
        C3326w3 r4 = C3326w3.f49515a;
        Intrinsics.g("w3", "access$getTAG$p(...)");
        String r5 = r3.f47388b;
        return Unit.f86163a;
    }

    public final void a(final S2 r3) {
        Intrinsics.h(r3, "click");
        new Handler(Looper.getMainLooper()).post(new i0.f8(r3, this));
    }

    public static final void a(final S2 r8, C2978i3 r9) {
        Je r3 = new Je(r8.f47388b, C3326w3.a(r8), null, null, null, false, 60);
        int r4 = C3326w3.c().getPingTimeout();
        Ref.ObjectRef r6 = new Ref.ObjectRef();
        mo r5 = new mo(r3, new C2953h3(new AtomicBoolean(false), r6, r9, r8), r4 * 1000, new i0.g8(r8));
        r6.f86630a = r5;
        r5.b();
    }

    public static final void a(AtomicBoolean r3, Ref.ObjectRef r4, C2978i3 r5, S2 r6, boolean r7) {
        if (r3.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        mo r8 = (mo) r4.f86630a;
        if (r8 == null) goto L8;
        r8.a();
    L8:
        if (r7 == false) goto L11;
        r5.f48439a.a(r6);
        return;
    L11:
        r5.f48439a.a(r6, EnumC2776a6.f47857d);
    }
}
