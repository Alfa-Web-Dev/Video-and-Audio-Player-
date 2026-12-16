package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.ContextData;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3150p1 f46601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f46602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MetaInfo f46604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f46606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f46607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ContextData f46608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f46609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f46610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f46611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final JSONObject f46612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final F f46613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final E f46614n;

    public G(D r6, String r7, MetaInfo r8, String r9, String r10, List r11, List r12, ContextData r13, String r14, long r15, long r17, JSONObject r19, F r20, E r21, C3150p1 r22) {
        Intrinsics.h(r6, "adSetContext");
        Intrinsics.h(r7, "markupType");
        Intrinsics.h(r9, "creativeId");
        Intrinsics.h(r10, "tracking");
        Intrinsics.h(r11, "trackers");
        Intrinsics.h(r12, "trackingInfo");
        Intrinsics.h(r19, "transactionInfo");
        Intrinsics.h(r20, "viewability");
        Intrinsics.h(r21, "mrc50");
        Intrinsics.h(r22, "adManagerContext");
        this.f46601a = r22;
        this.f46602b = r6;
        this.f46603c = r7;
        this.f46604d = r8;
        this.f46605e = r9;
        this.f46606f = r11;
        this.f46607g = r12;
        this.f46608h = r13;
        this.f46609i = r14;
        this.f46610j = r15;
        this.f46611k = r17;
        this.f46612l = r19;
        this.f46613m = r20;
        this.f46614n = r21;
    }
}
