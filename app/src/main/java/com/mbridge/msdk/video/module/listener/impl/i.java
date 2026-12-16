package com.mbridge.msdk.video.module.listener.impl;

/* JADX INFO: loaded from: classes5.dex */
public class i extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.mbridge.msdk.video.module.listener.a f57917a;

    public i(com.mbridge.msdk.video.module.listener.a r3) {
        this.f57917a = r3;
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    public void a(int r3, Object r4) {
        super.a(r3, r4);
        com.mbridge.msdk.video.module.listener.a r5 = this.f57917a;
        if (r5 == null) goto L6;
        r5.a(r3, r4);
        return;
    }
}
