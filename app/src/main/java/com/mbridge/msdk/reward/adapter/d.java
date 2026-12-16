package com.mbridge.msdk.reward.adapter;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f55475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CampaignEx f55476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f55478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f55482h;

    public d() {
        this.f55477c = false;
        this.f55478d = 0;
        this.f55479e = 0;
        this.f55480f = 0;
        this.f55481g = 0;
        this.f55482h = 0;
    }

    public void a(CopyOnWriteArrayList<CampaignEx> r3) {
        this.f55475a = r3;
    }

    public CopyOnWriteArrayList<CampaignEx> b() {
        return this.f55475a;
    }

    public int c() {
        return this.f55481g;
    }

    public int d() {
        return this.f55480f;
    }

    public boolean e() {
        return this.f55477c;
    }

    public void a(boolean r3) {
        this.f55477c = r3;
    }

    public void a(CampaignEx r3) {
        if (r3 == null) goto L5;
        this.f55476b = r3;
        this.f55478d = r3.getSecondRequestIndex();
        this.f55479e = r3.getSecondShowIndex();
        this.f55480f = r3.getFilterCallBackState();
        this.f55482h = r3.getFilterAdsShowCallState();
        this.f55481g = r3.getFilterAdsVideoCallState();
        return;
    }

    public boolean a() {
        if (this.f55478d == 1) goto L5;
        return false;
    L5:
        if (this.f55477c == false) goto L9;
        return true;
    L9:
        return false;
    }
}
