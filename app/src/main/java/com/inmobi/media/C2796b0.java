package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.inmobi.media.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2796b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f47932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f47935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f47936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3108n9 f47937f;

    public C2796b0(WeakReference r3, String r4, boolean r5) {
        Intrinsics.h(r3, "adUnitEventListener");
        Intrinsics.h(r4, "adtype");
        this.f47932a = r3;
        this.f47933b = r4;
        this.f47934c = r5;
        this.f47935d = new AtomicBoolean(false);
        this.f47936e = String.valueOf(Reflection.b(C2796b0.class).r());
    }

    public final void a(C2945gk r5) {
        if (this.f47935d.getAndSet(true) == false) goto L22;
        C3108n9 r3 = this.f47937f;
        if (r3 == null) goto L7;
        r3.c(this.f47936e, "skipping as Impression is already Called");
    L7:
        if (r5 == null) goto L36;
        C3199r1 r4 = r5.f48358a;
        if (r4 == null) goto L17;
        C2970hk r6 = r4.f49125b;
        if (r6 == null) goto L17;
        AtomicBoolean r7 = r6.f48422a;
        if (r7 == null) goto L17;
        if (r7.getAndSet(true) != true) goto L17;
        return;
    L17:
        LinkedHashMap r8 = r5.a();
        r8.put("networkType", C3353x5.m());
        r8.put("errorCode", (short) 2179);
        String r9 = r5.f48361d;
        if (r9 != null) goto L20;
        r9 = "";
    L20:
        r8.put("impressionId", r9);
        Wj r10 = Wj.f47662a;
        Wj.b("AdImpressionSuccessful", r8, EnumC2790ak.f47917a);
        return;
    L36:
        return;
    L22:
        Qi r11 = Qi.f47301a;
        String r12 = this.f47933b;
        Boolean r13 = Boolean.valueOf(this.f47934c);
        r11.getClass();
        Qi.a(r12, r13);
        AbstractC2926g1 r14 = (AbstractC2926g1) this.f47932a.get();
        if (r14 != null) goto L26;
        if (r5 == null) goto L27;
        r5.b();
    L27:
        C3108n9 r15 = this.f47937f;
        if (r15 == null) goto L30;
        r15.a(this.f47936e, "==== CHECKPOINT REACHED - IMPRESSION FIRED ====");
    L30:
        C3108n9 r16 = this.f47937f;
        if (r16 == null) goto L37;
        Gh r17 = r16.f48786a;
        if (r17 == null) goto L38;
        r17.a();
        return;
    L38:
        return;
    L37:
        return;
    L26:
        r14.a(r5);
        goto L27
    }
}
