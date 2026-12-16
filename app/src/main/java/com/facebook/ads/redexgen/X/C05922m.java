package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C05922m<ModelType, StateType> {
    public C05902k<?, ?> A00;
    public List<InterfaceC05982s<ModelType, StateType>> A01;
    public boolean A02;
    public final ModelType A03;
    public final StateType A04;
    public final String A05;
    public final String A06;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2m != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    public C05922m(ModelType model, StateType state, String r4) {
        this.A01 = null;
        this.A00 = C05902k.A0C;
        this.A02 = false;
        this.A03 = model;
        this.A04 = state;
        this.A06 = r4;
        this.A05 = r4;
    }

    public static /* synthetic */ C05902k A00(C05922m r3) {
        return r3.A00;
    }

    public static /* synthetic */ Object A01(C05922m r3) {
        return r3.A03;
    }

    public static /* synthetic */ Object A02(C05922m r3) {
        return r3.A04;
    }

    public static /* synthetic */ String A03(C05922m r3) {
        return r3.A06;
    }

    public static /* synthetic */ List A04(C05922m r3) {
        return r3.A01;
    }

    public static /* synthetic */ boolean A05(C05922m r3) {
        return r3.A02;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2m != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.instagram.common.viewpoint.core.ViewpointAction<ModelType, StateType> */
    public final C05922m<ModelType, StateType> A06(InterfaceC05982s<ModelType, StateType> r3) {
        if (this.A01 != null) goto L5;
        this.A01 = new ArrayList();
    L5:
        this.A01.add(r3);
        return this;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2m != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    public final C05902k<ModelType, StateType> A07() {
        return new C05902k(this);
    }
}
