package com.mbridge.msdk.mbbanner.common.listener;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.setting.l;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f54488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f54489b;

    static {
    }

    public e(c r3, l r4) {
        this.f54489b = r4;
        this.f54488a = r3;
    }

    @Override // com.mbridge.msdk.mbbanner.common.listener.c
    public void a(List<CampaignEx> r3) {
        c r4 = this.f54488a;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    @Override // com.mbridge.msdk.mbbanner.common.listener.c
    public void b() {
        c r3 = this.f54488a;
        if (r3 == null) goto L6;
        r3.b();
        return;
    }

    @Override // com.mbridge.msdk.mbbanner.common.listener.c
    public void c() {
        c r3 = this.f54488a;
        if (r3 == null) goto L6;
        r3.c();
        return;
    }

    @Override // com.mbridge.msdk.mbbanner.common.listener.c
    public void d() {
        c r3 = this.f54488a;
        if (r3 == null) goto L6;
        r3.d();
        return;
    }

    @Override // com.mbridge.msdk.mbbanner.common.listener.c
    public void onLeaveApp() {
        c r3 = this.f54488a;
        if (r3 == null) goto L6;
        r3.onLeaveApp();
        return;
    }

    @Override // com.mbridge.msdk.mbbanner.common.listener.c
    public void a(com.mbridge.msdk.foundation.error.b r3) {
        c r4 = this.f54488a;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    @Override // com.mbridge.msdk.mbbanner.common.listener.c
    public void a() {
        c r3 = this.f54488a;
        if (r3 == null) goto L6;
        r3.a();
        return;
    }

    @Override // com.mbridge.msdk.mbbanner.common.listener.c
    public void a(CampaignEx r3) {
        c r4 = this.f54488a;
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }
}
