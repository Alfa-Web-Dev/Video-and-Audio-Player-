package com.mbridge.msdk.video.signal.factory;

import android.app.Activity;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.c;
import com.mbridge.msdk.video.signal.d;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.g;
import com.mbridge.msdk.video.signal.impl.i;
import com.mbridge.msdk.video.signal.impl.j;
import com.mbridge.msdk.video.signal.impl.k;
import com.mbridge.msdk.video.signal.impl.m;
import com.mbridge.msdk.video.signal.impl.n;
import com.mbridge.msdk.video.signal.impl.o;
import com.mbridge.msdk.video.signal.impl.q;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Activity f58262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WebView f58263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MBridgeVideoView f58264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MBridgeContainerView f58265k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CampaignEx f58266l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MBridgeBTContainer f58267m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.mbridge.msdk.video.signal.a.InterfaceC0339a f58268n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f58269o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<CampaignEx> f58270p;

    public b(Activity r3) {
        this.f58262h = r3;
    }

    public void a(k r3) {
        this.f58256b = r3;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.b getActivityProxy() {
        WebView r3 = this.f58263i;
        if (r3 != null) goto L7;
        return super.getActivityProxy();
    L7:
        if (this.f58255a != null) goto L10;
        this.f58255a = new i(r3);
    L10:
        return this.f58255a;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.i getIJSRewardVideoV1() {
        MBridgeContainerView r3 = this.f58265k;
        if (r3 == null) goto L13;
        Activity r4 = this.f58262h;
        if (r4 == null) goto L13;
        if (this.f58260f != null) goto L11;
        this.f58260f = new o(r4, r3);
    L11:
        return this.f58260f;
    L13:
        return super.getIJSRewardVideoV1();
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public c getJSBTModule() {
        if (this.f58262h == null) goto L13;
        if (this.f58267m == null) goto L13;
        if (this.f58261g != null) goto L11;
        this.f58261g = new j(this.f58262h, this.f58267m);
    L11:
        return this.f58261g;
    L13:
        return super.getJSBTModule();
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public d getJSCommon() {
        Activity r3 = this.f58262h;
        if (r3 == null) goto L20;
        CampaignEx r4 = this.f58266l;
        if (r4 == null) goto L20;
        if (this.f58256b != null) goto L11;
        this.f58256b = new k(r3, r4);
    L11:
        if (this.f58266l.getDynamicTempCode() != 5) goto L17;
        List<CampaignEx> r5 = this.f58270p;
        if (r5 == null) goto L17;
        d r6 = this.f58256b;
        if ((r6 instanceof k) == false) goto L17;
        ((k) r6).a(r5);
    L17:
        this.f58256b.setActivity(this.f58262h);
        this.f58256b.setUnitId(this.f58269o);
        this.f58256b.a(this.f58268n);
        return this.f58256b;
    L20:
        return super.getJSCommon();
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public f getJSContainerModule() {
        MBridgeContainerView r3 = this.f58265k;
        if (r3 != null) goto L7;
        return super.getJSContainerModule();
    L7:
        if (this.f58259e != null) goto L10;
        this.f58259e = new m(r3);
    L10:
        return this.f58259e;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public g getJSNotifyProxy() {
        WebView r3 = this.f58263i;
        if (r3 != null) goto L7;
        return super.getJSNotifyProxy();
    L7:
        if (this.f58258d != null) goto L10;
        this.f58258d = new n(r3);
    L10:
        return this.f58258d;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.j getJSVideoModule() {
        MBridgeVideoView r3 = this.f58264j;
        if (r3 != null) goto L7;
        return super.getJSVideoModule();
    L7:
        if (this.f58257c != null) goto L10;
        this.f58257c = new q(r3);
    L10:
        return this.f58257c;
    }

    public void a(List<CampaignEx> r3) {
        this.f58270p = r3;
    }

    public b(Activity r3, MBridgeBTContainer r4, WebView r5) {
        this.f58262h = r3;
        this.f58267m = r4;
        this.f58263i = r5;
    }

    public b(Activity r3, WebView r4, MBridgeVideoView r5, MBridgeContainerView r6, CampaignEx r7, com.mbridge.msdk.video.signal.a.InterfaceC0339a r8) {
        this.f58262h = r3;
        this.f58263i = r4;
        this.f58264j = r5;
        this.f58265k = r6;
        this.f58266l = r7;
        this.f58268n = r8;
        this.f58269o = r5.getUnitId();
    }
}
