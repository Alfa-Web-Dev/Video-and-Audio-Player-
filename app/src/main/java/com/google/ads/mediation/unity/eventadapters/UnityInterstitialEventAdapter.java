package com.google.ads.mediation.unity.eventadapters;

import com.google.ads.mediation.unity.UnityAdsAdapterUtils;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* JADX INFO: loaded from: classes3.dex */
public class UnityInterstitialEventAdapter implements IUnityEventAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final MediationInterstitialListener f32734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final MediationInterstitialAdapter f32735b;

    /* JADX INFO: renamed from: com.google.ads.mediation.unity.eventadapters.UnityInterstitialEventAdapter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32736a = null;

        static {
            int[] r3 = new int[UnityAdsAdapterUtils.AdEvent.values().length];
            f32736a = r3;
            r3[UnityAdsAdapterUtils.AdEvent.LOADED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            f32736a[UnityAdsAdapterUtils.AdEvent.OPENED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            f32736a[UnityAdsAdapterUtils.AdEvent.CLICKED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            f32736a[UnityAdsAdapterUtils.AdEvent.CLOSED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            f32736a[UnityAdsAdapterUtils.AdEvent.LEFT_APPLICATION.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public UnityInterstitialEventAdapter(MediationInterstitialListener r3, MediationInterstitialAdapter r4) {
        this.f32734a = r3;
        this.f32735b = r4;
    }

    @Override // com.google.ads.mediation.unity.eventadapters.IUnityEventAdapter
    public void sendAdEvent(UnityAdsAdapterUtils.AdEvent r3) {
        if (this.f32734a == null) goto L26;
        int r4 = AnonymousClass1.f32736a[r3.ordinal()];
        if (r4 != 1) goto L8;
        this.f32734a.onAdLoaded(this.f32735b);
        return;
    L8:
        if (r4 != 2) goto L10;
        this.f32734a.onAdOpened(this.f32735b);
        return;
    L10:
        if (r4 != 3) goto L12;
        this.f32734a.onAdClicked(this.f32735b);
        return;
    L12:
        if (r4 != 4) goto L14;
        this.f32734a.onAdClosed(this.f32735b);
        return;
    L14:
        if (r4 == 5) goto L16;
        return;
    L16:
        this.f32734a.onAdLeftApplication(this.f32735b);
        return;
    }
}
