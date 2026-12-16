package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.MainLink;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3366xi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f49638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MainLink f49639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f49640c;

    public C3366xi(LinkedHashMap r3, MainLink r4, List r5) {
        Intrinsics.h(r3, "assetIdToLinkMap");
        Intrinsics.h(r5, "responseClickTrackers");
        this.f49638a = r3;
        this.f49639b = r4;
        this.f49640c = r5;
    }
}
