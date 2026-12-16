package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdSet;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.gk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2945gk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3199r1 f48358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f48363f;

    public C2945gk(C3199r1 r3, String r4, String r5, String r6, String r7) {
        Intrinsics.h(r7, "markupType");
        this.f48358a = r3;
        this.f48359b = r4;
        this.f48360c = r5;
        this.f48361d = r6;
        this.f48362e = r7;
    }

    public final LinkedHashMap a() {
        LinkedHashMap r3 = new LinkedHashMap();
        C3199r1 r4 = this.f48358a;
        if (r4 == null) goto L5;
        r3.put("adType", r4.f49124a.l());
    L5:
        C3199r1 r5 = this.f48358a;
        if (r5 == null) goto L8;
        r3.put("plId", Long.valueOf(r5.f49124a.f48627l.f49412a));
    L8:
        C3199r1 r6 = this.f48358a;
        if (r6 == null) goto L13;
        String r7 = r6.f49124a.f48627l.f49417f;
        if (r7 == null) goto L13;
        r3.put("plType", r7);
    L13:
        C3199r1 r8 = this.f48358a;
        String r9 = null;
        if (r8 == null) goto L21;
        AdSet r10 = r8.f49124a.r();
        if (r10 == null) goto L18;
        Boolean r11 = Boolean.valueOf(r10.isRewarded());
    L19:
        if (r11 == null) goto L21;
        r3.put("isRewarded", r11);
        goto L21
    L18:
        r11 = null;
    L21:
        String r12 = this.f48360c;
        if (r12 == null) goto L24;
        r3.put("creativeId", r12);
    L24:
        String r13 = this.f48359b;
        if (r13 == null) goto L27;
        r3.put("creativeType", r13);
    L27:
        r3.put("markupType", this.f48362e);
        String r14 = this.f48363f;
        if (r14 == null) goto L30;
        r9 = r14;
    L31:
        r3.put("trigger", r9);
        C3199r1 r15 = this.f48358a;
        if (r15 != null) goto L34;
    L36:
        return r3;
    L34:
        if (r15.a().length() <= 0) goto L36;
        r3.put("metadataBlob", this.f48358a.a());
        goto L36
    L30:
        Intrinsics.y("triggerSource");
        goto L31
    }

    public final void b() {
        C3199r1 r3 = this.f48358a;
        if (r3 == null) goto L11;
        C2970hk r4 = r3.f49125b;
        if (r4 == null) goto L11;
        AtomicBoolean r5 = r4.f48422a;
        if (r5 == null) goto L11;
        if (r5.getAndSet(true) != true) goto L11;
        return;
    L11:
        LinkedHashMap r6 = a();
        r6.put("networkType", C3353x5.m());
        r6.put("errorCode", (short) 2177);
        String r7 = this.f48361d;
        if (r7 != null) goto L14;
        r7 = "";
    L14:
        r6.put("impressionId", r7);
        Wj r8 = Wj.f47662a;
        Wj.b("AdImpressionSuccessful", r6, EnumC2790ak.f47917a);
    }

    public final void c() {
        C3199r1 r3 = this.f48358a;
        if (r3 == null) goto L11;
        C2970hk r4 = r3.f49125b;
        if (r4 == null) goto L11;
        AtomicBoolean r5 = r4.f48422a;
        if (r5 == null) goto L11;
        if (r5.getAndSet(true) != true) goto L11;
        return;
    L11:
        LinkedHashMap r6 = a();
        r6.put("networkType", C3353x5.m());
        r6.put("errorCode", (short) 0);
        String r7 = this.f48361d;
        if (r7 != null) goto L14;
        r7 = "";
    L14:
        r6.put("impressionId", r7);
        Wj r8 = Wj.f47662a;
        Wj.b("AdImpressionSuccessful", r6, EnumC2790ak.f47917a);
    }
}
