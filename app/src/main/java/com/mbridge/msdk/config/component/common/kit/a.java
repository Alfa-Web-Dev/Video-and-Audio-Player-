package com.mbridge.msdk.config.component.common.kit;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.adsession.media.Position;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.omsdk.b;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AdSession f51923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AdEvents f51924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediaEvents f51925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.config.dynamic.binddata.wrapper.a f51926d;

    public a() {
    }

    private void b() {
        if (this.f51925c != null) goto L10;
        return;
    L10:
        q0.b("OMSDK_TAG", "onOMSDKResume");     // Catch: Exception -> L7
        this.f51925c.resume();     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        q0.b("OmSdkKit", e.getMessage(), e);
    }

    private void c() {
        if (this.f51925c != null) goto L10;
        return;
    L10:
        q0.b("OMSDK_TAG", "onOMSdkBuffEnd");     // Catch: Exception -> L7
        this.f51925c.bufferFinish();     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        q0.b("OmSdkKit", e.getMessage(), e);
    }

    private void d() {
        if (this.f51925c != null) goto L10;
        return;
    L10:
        q0.b("OMSDK_TAG", "onOMSdkBuffStart");     // Catch: Exception -> L7
        this.f51925c.bufferStart();     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        q0.b("OmSdkKit", e.getMessage(), e);
    }

    private void e() {
    }

    private void f() {
        if (this.f51925c != null) goto L10;
        return;
    L10:
        q0.b("OMSDK_TAG", "onOMSdkClick");     // Catch: Exception -> L7
        this.f51925c.adUserInteraction(InteractionType.CLICK);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        q0.b("OmSdkKit", e.getMessage(), e);
    }

    private void g() {
        if (this.f51923a == null) goto L11;
        q0.b("OMSDK_TAG", "onOMSdkDestory");     // Catch: Exception -> L6
        this.f51923a.removeAllFriendlyObstructions();     // Catch: Exception -> L6
        this.f51923a.finish();     // Catch: Exception -> L6
        this.f51923a = null;     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        q0.b("OmSdkKit", e.getMessage(), e);
        return;
    }

    private void h() {
        if (this.f51925c != null) goto L10;
        return;
    L10:
        q0.b("OMSDK_TAG", "onOMSdkPause");     // Catch: Exception -> L7
        this.f51925c.pause();     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        q0.b("OmSdkKit", e.getMessage(), e);
    }

    private void i() {
    }

    private void j() {
        if (this.f51925c != null) goto L10;
        return;
    L10:
        q0.b("OMSDK_TAG", "onOMSdkSkipped");     // Catch: Exception -> L7
        this.f51925c.skipped();     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        q0.b("OmSdkKit", e.getMessage(), e);
    }

    private void k() {
        if (this.f51923a == null) goto L28;
        q0.b("OMSDK_TAG", "onOMSdkStart");     // Catch: Exception -> L7
        this.f51923a.start();     // Catch: Exception -> L7
        if (this.f51924b == null) goto L9;
        VastProperties r3 = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);     // Catch: Exception -> L7
        this.f51924b.loaded(r3);     // Catch: Exception -> L7
        this.f51924b.impressionOccurred();     // Catch: Exception -> L7
    L9:
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r4 = this.f51926d;     // Catch: Exception -> L7
        if (r4 != null) goto L12;
        return;
    L12:
        if (r4.d() == true) goto L30;
        Object r5 = this.f51926d.b("viewTag");     // Catch: Exception -> L7
        Object r6 = this.f51926d.b("rootView");     // Catch: Exception -> L7
        if ((r5 instanceof String) == true) goto L17;
        return;
    L17:
        if ((r6 instanceof ViewGroup) == false) goto L32;
        String r7 = String.valueOf(r5);     // Catch: Exception -> L7
        ViewGroup r8 = (ViewGroup) r6;     // Catch: Exception -> L7
        View r9 = r8.findViewWithTag(r7);     // Catch: Exception -> L7
        this.f51923a.registerAdView(r9);     // Catch: Exception -> L7
        Iterator<View> r10 = c.a(r8, r7).iterator();     // Catch: Exception -> L7
    L19:
        if (r10.hasNext() == false) goto L33;
        View r11 = r10.next();     // Catch: Exception -> L7
        this.f51923a.addFriendlyObstruction(r11, FriendlyObstructionPurpose.OTHER, null);     // Catch: Exception -> L7
        goto L19
    L33:
        return;
    L32:
        return;
    L30:
        return;
    L7:
        e = move-exception;
        q0.b("OmSdkKit", e.getMessage(), e);
        return;
    }

    public void a(String r3, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r4) {
        this.f51926d = r4;
        a(r3);
    }

    private void a(String r3) {
        if (this.f51926d == null) goto L76;
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1401315045: goto L49;
            case -687800167: goto L45;
            case -295996127: goto L41;
            case -292678771: goto L37;
            case 157935686: goto L33;
            case 538494296: goto L29;
            case 1046116283: goto L25;
            case 1304808774: goto L21;
            case 1948781190: goto L17;
            case 2110051743: goto L13;
            case 2147444528: goto L9;
            default: goto L52;
        };
    L52:
        switch(r4) {
            case 0: goto L74;
            case 1: goto L72;
            case 2: goto L70;
            case 3: goto L68;
            case 4: goto L66;
            case 5: goto L64;
            case 6: goto L62;
            case 7: goto L60;
            case 8: goto L58;
            case 9: goto L56;
            case 10: goto L54;
            default: goto L53;
        };
    L53:
        return;
    L54:
        j();
        return;
    L56:
        d();
        return;
    L58:
        i();
        return;
    L60:
        e();
        return;
    L62:
        a();
        return;
    L64:
        c();
        return;
    L66:
        f();
        return;
    L68:
        k();
        return;
    L70:
        h();
        return;
    L72:
        b();
        return;
    L74:
        g();
        return;
    L9:
        if (r3.equals("skipped") == false) goto L52;
        r4 = 10;
        goto L52
    L13:
        if (r3.equals("onBufferingStart") == false) goto L52;
        r4 = 9;
        goto L52
    L17:
        if (r3.equals("PlayerProgressChanged") == false) goto L52;
        r4 = 8;
        goto L52
    L21:
        if (r3.equals("PlayerPlayMuteChanged") == false) goto L52;
        r4 = 7;
        goto L52
    L25:
        if (r3.equals("onCreate") == false) goto L52;
        r4 = 6;
        goto L52
    L29:
        if (r3.equals("onBufferingEnd") == false) goto L52;
        r4 = 5;
        goto L52
    L33:
        if (r3.equals("onAdClick") == false) goto L52;
        r4 = 4;
        goto L52
    L37:
        if (r3.equals("PlayerPlayStart") == false) goto L52;
        r4 = 3;
        goto L52
    L41:
        if (r3.equals("PlayerPlayPause") == false) goto L52;
        r4 = 2;
        goto L52
    L45:
        if (r3.equals("PlayerPlayPlaying") == false) goto L52;
        r4 = 1;
        goto L52
    L49:
        if (r3.equals("onDestroy") == false) goto L52;
        r4 = 0;
        goto L52
    }

    private void a() {
    L12:
        e = move-exception;
        q0.b("OmSdkKit", e.getMessage(), e);
        return;
    L4:
        if (this.f51926d.a("g0") == false) goto L14;
        Object r3 = this.f51926d.b("g0");     // Catch: Exception -> L12
        if ((r3 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L19;
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r4 = (com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r3;     // Catch: Exception -> L12
        AdSession r5 = b.a(com.mbridge.msdk.foundation.controller.c.n().d(), false, String.valueOf(r4.b(CampaignEx.KEY_OMID)), String.valueOf(r4.b("requestId")), String.valueOf(r4.b("id")), String.valueOf(r4.b("campaignUnitId")), String.valueOf(r4.b("videoURL")), String.valueOf(r4.b("requestNoticeId")));     // Catch: Exception -> L12
        this.f51923a = r5;     // Catch: Exception -> L12
        if (r5 == null) goto L20;
        this.f51924b = AdEvents.createAdEvents(r5);     // Catch: Exception -> L12
        this.f51925c = MediaEvents.createMediaEvents(this.f51923a);     // Catch: Exception -> L12
        return;
    L20:
        return;
    L19:
        return;
    }
}
