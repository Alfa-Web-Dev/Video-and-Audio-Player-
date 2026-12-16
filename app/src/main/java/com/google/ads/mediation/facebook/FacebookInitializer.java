package com.google.ads.mediation.facebook;

import android.content.Context;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
class FacebookInitializer implements AudienceNetworkAds.InitListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static FacebookInitializer f32489d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f32490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f32491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f32492c;

    interface Listener {
        void onInitializeError(AdError r3);

        void onInitializeSuccess();
    }

    private FacebookInitializer() {
        this.f32490a = false;
        this.f32491b = false;
        this.f32492c = new ArrayList();
    }

    static FacebookInitializer a() {
        if (f32489d != null) goto L6;
        f32489d = new FacebookInitializer();
    L6:
        return f32489d;
    }

    void b(Context r3, ArrayList r4, Listener r5) {
        if (this.f32490a == false) goto L7;
        this.f32492c.add(r5);
        return;
    L7:
        if (this.f32491b == false) goto L10;
        r5.onInitializeSuccess();
        return;
    L10:
        this.f32490a = true;
        a().f32492c.add(r5);
        AudienceNetworkAds.buildInitSettings(r3).withMediationService("GOOGLE:6.22.1.0").withPlacementIds(r4).withInitListener(this).initialize();
    }

    @Override // com.facebook.ads.AudienceNetworkAds.InitListener
    public void onInitialized(AudienceNetworkAds.InitResult r7) {
        this.f32490a = false;
        this.f32491b = r7.isSuccess();
        Iterator r3 = this.f32492c.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Listener r4 = (Listener) r3.next();
        if (r7.isSuccess() == true) goto L7;
        r4.onInitializeError(new AdError(104, r7.getMessage(), "com.google.ads.mediation.facebook"));
        goto L4
    L7:
        r4.onInitializeSuccess();
        goto L4
    L9:
        this.f32492c.clear();
    }
}
