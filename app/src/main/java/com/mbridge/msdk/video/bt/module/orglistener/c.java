package com.mbridge.msdk.video.bt.module.orglistener;

import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class c extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.video.bt.module.listener.b f57409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f57410d;

    public c(com.mbridge.msdk.video.bt.module.listener.b r3, String r4) {
        this.f57409c = r3;
        this.f57410d = r4;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c r3) {
        if (this.f57409c == null) goto L6;
        q0.a("H5ShowRewardListener", "onAdShow");
        this.f57409c.a(this.f57410d);
        return;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void b(String r3, String r4) {
        if (this.f57409c == null) goto L6;
        q0.a("H5ShowRewardListener", "onVideoComplete");
        this.f57409c.a(this.f57410d, r3, r4);
        return;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c r3, boolean r4, com.mbridge.msdk.videocommon.entity.c r5) {
        if (this.f57409c == null) goto L6;
        q0.a("H5ShowRewardListener", "onAdClose");
        this.f57409c.a(this.f57410d, r4, r5);
        return;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c r3, String r4) {
        if (this.f57409c == null) goto L6;
        q0.a("H5ShowRewardListener", "onShowFail");
        this.f57409c.a(this.f57410d, r4);
        return;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(boolean r3, String r4, String r5) {
        if (this.f57409c == null) goto L6;
        q0.a("H5ShowRewardListener", "onVideoAdClicked");
        this.f57409c.b(this.f57410d, r4, r5);
        return;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(String r3, String r4) {
        if (this.f57409c == null) goto L6;
        q0.a("H5ShowRewardListener", "onEndcardShow");
        this.f57409c.c(this.f57410d, r3, r4);
        return;
    }

    @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
    public void a(int r3, String r4, String r5) {
        if (this.f57409c == null) goto L6;
        q0.a("H5ShowRewardListener", "onAutoLoad");
        this.f57409c.a(this.f57410d, r3, r4, r5);
        return;
    }
}
