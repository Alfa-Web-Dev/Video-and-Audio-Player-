package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdSet;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3199r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3050l1 f49124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2970hk f49125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f49126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f49127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f49128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f49129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f49130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f49131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f49132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3175q1 f49133j;

    public C3199r1(AbstractC3050l1 r3) {
        Intrinsics.h(r3, "adUnit");
        this.f49124a = r3;
        this.f49125b = new C2970hk();
        this.f49133j = new C3175q1(this);
    }

    public final String a() {
        AdSet r3 = this.f49124a.r();
        if (r3 == null) goto L12;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> r4 = r3.getAds();
        if (r4 == null) goto L14;
        com.inmobi.media.ads.network.common.model.Ad r5 = (com.inmobi.media.ads.network.common.model.Ad) CollectionsKt.t0(r4);
        if (r5 == null) goto L15;
        String r6 = r5.getTelemetryMetadataBlob();
        if (r6 == null) goto L16;
        return r6;
    L16:
        return "";
    L15:
        return "";
    L14:
        return "";
    L12:
        return "";
    }
}
