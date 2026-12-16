package ads_mobile_sdk;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e64 implements c52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UnifiedNativeAdMapper f3480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f3482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c64 f3484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3488i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f3489j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f3490k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f3491l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f3492m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Bundle f3493n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f3494o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f3495p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f3496q;

    public e64(UnifiedNativeAdMapper r6) {
        Intrinsics.h(r6, "unifiedNativeAdMapper");
        this.f3480a = r6;
        this.f3481b = r6.getHeadline();
        List<NativeAd.Image> r7 = r6.getImages();
        c64 r3 = null;
        if (r7 == null) goto L8;
        ArrayList r4 = new ArrayList(CollectionsKt.y(r7, 10));
        Iterator<T> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L9;
        r4.add(new d64((NativeAd.Image) r8.next()));
    L9:
        this.f3482c = r4;
        this.f3483d = this.f3480a.getBody();
        NativeAd.Image r9 = this.f3480a.getIcon();
        if (r9 == null) goto L12;
        r3 = new c64(r9);
    L12:
        this.f3484e = r3;
        this.f3485f = this.f3480a.getCallToAction();
        this.f3486g = this.f3480a.getAdvertiser();
        this.f3480a.getStarRating();
        this.f3487h = this.f3480a.getStore();
        this.f3488i = this.f3480a.getPrice();
        this.f3480a.getVideoController();
        this.f3489j = this.f3480a.getHasVideoContent();
        NativeAd.AdChoicesInfo r10 = this.f3480a.getAttributionInfo();
        if (r10 == null) goto L20;
        r10.getText();
        List<NativeAd.Image> r11 = r10.getImages();
        if (r11 == null) goto L20;
        ArrayList r5 = new ArrayList(CollectionsKt.y(r11, 10));
        Iterator<T> r12 = r11.iterator();
    L18:
        if (r12.hasNext() == false) goto L20;
        r5.add(new b64((NativeAd.Image) r12.next()));
    L20:
        this.f3490k = this.f3480a.getAdChoicesContent();
        this.f3491l = this.f3480a.getMediaView();
        this.f3492m = this.f3480a.getMediatedAd();
        this.f3493n = this.f3480a.getExtras();
        this.f3494o = this.f3480a.getOverrideImpressionRecording();
        this.f3495p = this.f3480a.getOverrideClickHandling();
        this.f3496q = this.f3480a.getMediaContentAspectRatio();
        return;
    L8:
        r4 = null;
        goto L9
    }

    @Override // ads_mobile_sdk.c52
    public final View a() {
        return this.f3491l;
    }

    @Override // ads_mobile_sdk.c52
    public final boolean b() {
        return this.f3494o;
    }

    @Override // ads_mobile_sdk.c52
    public final View c() {
        return this.f3490k;
    }

    @Override // ads_mobile_sdk.c52
    public final boolean d() {
        return this.f3495p;
    }

    @Override // ads_mobile_sdk.c52
    public final void destroy() {
        this.f3480a.destroy();
    }

    @Override // ads_mobile_sdk.c52
    public final float e() {
        return this.f3496q;
    }

    @Override // ads_mobile_sdk.c52
    public final ArrayList f() {
        return this.f3482c;
    }

    @Override // ads_mobile_sdk.c52
    public final String getAdvertiser() {
        return this.f3486g;
    }

    @Override // ads_mobile_sdk.c52
    public final String getBody() {
        return this.f3483d;
    }

    @Override // ads_mobile_sdk.c52
    public final String getCallToAction() {
        return this.f3485f;
    }

    @Override // ads_mobile_sdk.c52
    public final Bundle getExtras() {
        return this.f3493n;
    }

    @Override // ads_mobile_sdk.c52
    public final boolean getHasVideoContent() {
        return this.f3489j;
    }

    @Override // ads_mobile_sdk.c52
    public final String getHeadline() {
        return this.f3481b;
    }

    @Override // ads_mobile_sdk.c52
    public final hc1 getIcon() {
        return this.f3484e;
    }

    @Override // ads_mobile_sdk.c52
    public final String getPrice() {
        return this.f3488i;
    }

    @Override // ads_mobile_sdk.c52
    public final String getStore() {
        return this.f3487h;
    }

    @Override // ads_mobile_sdk.c52
    public final void recordImpression() {
        this.f3480a.recordImpression();
    }

    @Override // ads_mobile_sdk.c52
    public final void a(View r3) {
        Intrinsics.h(r3, "view");
        this.f3480a.handleClick(r3);
    }

    @Override // ads_mobile_sdk.c52
    public final void b(View r3) {
        Intrinsics.h(r3, "view");
        this.f3480a.untrackView(r3);
    }

    @Override // ads_mobile_sdk.c52
    public final void a(View r3, Map r4, Map r5) {
        Intrinsics.h(r3, "containerView");
        Intrinsics.h(r4, "clickableAssetViews");
        Intrinsics.h(r5, "nonclickableAssetViews");
        this.f3480a.trackViews(r3, r4, r5);
    }
}
