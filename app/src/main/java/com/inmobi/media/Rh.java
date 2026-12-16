package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class Rh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GestureDetectorOnGestureListenerC2840ci f47375a;

    public Rh(GestureDetectorOnGestureListenerC2840ci r3) {
        this.f47375a = r3;
    }

    public final void a(JSONObject r4) {
        Intrinsics.h(r4, "jsonObject");
        InterfaceC3083m9 r3 = this.f47375a.f48070i;
        if (r3 == null) goto L5;
        String r5 = GestureDetectorOnGestureListenerC2840ci.f48049g1;
        Intrinsics.g(r5, "access$getTAG$cp(...)");
        ((C3108n9) r3).a(r5, "onCCTLifeCycleEvent");
    L5:
        this.f47375a.c(r4);
    }
}
