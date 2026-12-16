package com.mbridge.msdk.video.bt.module.orglistener;

import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f57407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f57408b;

    public b() {
        this.f57407a = null;
        this.f57408b = null;
    }

    public void a() {
        this.f57408b = Boolean.TRUE;
    }

    public void b() {
        this.f57407a = Boolean.TRUE;
    }

    public Boolean c() {
        return this.f57408b;
    }

    public Boolean d() {
        return this.f57407a;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c r3) {
        q0.a("ShowRewardListener", "onAdShow");
        this.f57407a = Boolean.TRUE;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void b(String r3, String r4) {
        q0.a("ShowRewardListener", "onVideoComplete: " + r4);
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c r3, boolean r4, com.mbridge.msdk.videocommon.entity.c r5) {
        q0.a("ShowRewardListener", "onAdClose:isCompleteView:" + r4 + ",reward:" + r5);
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c r3, String r4) {
        q0.a("ShowRewardListener", "onShowFail:" + r4);
        this.f57408b = Boolean.TRUE;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(boolean r3, String r4, String r5) {
        q0.a("ShowRewardListener", "onVideoAdClicked:" + r5);
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(boolean r3, int r4) {
        q0.a("ShowRewardListener", "onAdCloseWithIVReward: " + r3 + "  " + r4);
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(String r3, String r4) {
        q0.a("ShowRewardListener", "onEndcardShow: " + r4);
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(int r3, String r4, String r5) {
        q0.a("ShowRewardListener", "onAutoLoad: " + r5);
    }
}
