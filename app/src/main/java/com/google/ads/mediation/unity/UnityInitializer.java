package com.google.ads.mediation.unity;

import android.content.Context;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.ads.metadata.MetaData;

/* JADX INFO: loaded from: classes3.dex */
public class UnityInitializer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static UnityInitializer f32694b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UnityAdsWrapper f32695a;

    private UnityInitializer() {
        this.f32695a = new UnityAdsWrapper();
    }

    static synchronized UnityInitializer a() {
        monitor-enter(UnityInitializer.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f32694b != null) goto L9;
        f32694b = new UnityInitializer();     // Catch: Throwable -> L7
    L9:
        UnityInitializer r3 = f32694b;     // Catch: Throwable -> L7
        monitor-exit(UnityInitializer.class);
        return r3;
    }

    public void initializeUnityAds(Context r4, String r5, IUnityAdsInitializationListener r6) {
        if (this.f32695a.g() == false) goto L6;
        r6.onInitializationComplete();
        return;
    L6:
        UnityAdsAdapterUtils.ConsentResult r3 = UnityAdsAdapterUtils.j(r4, UnityMediationAdapter.AD_TECHNOLOGY_PROVIDER_ID);
        if (r3 != UnityAdsAdapterUtils.ConsentResult.TRUE) goto L10;
        MetaData r7 = this.f32695a.b(r4);
        r7.set("gdpr.consent", Boolean.TRUE);
        r7.commit();
    L12:
        MediationMetaData r8 = this.f32695a.a(r4);
        r8.setName("AdMob");
        r8.setVersion(this.f32695a.e());
        r8.set("adapter_version", BuildConfig.ADAPTER_VERSION);
        r8.commit();
        this.f32695a.f(r4, r5, r6);
        return;
    L10:
        if (r3 != UnityAdsAdapterUtils.ConsentResult.FALSE) goto L12;
        MetaData r9 = this.f32695a.b(r4);
        r9.set("gdpr.consent", Boolean.FALSE);
        r9.commit();
        goto L12
    }
}
