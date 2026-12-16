package ads_mobile_sdk;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g52 implements c52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeAdMapper f5347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f5349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e52 f5351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5356j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f5357k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f5358l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f5359m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Bundle f5360n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f5361o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f5362p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f5363q;

    public g52(NativeAdMapper r6) {
        Intrinsics.h(r6, "nativeAdMapper");
        this.f5347a = r6;
        this.f5348b = r6.getHeadline();
        List<NativeAd.Image> r7 = r6.getImages();
        e52 r3 = null;
        if (r7 == null) goto L8;
        ArrayList r4 = new ArrayList(CollectionsKt.y(r7, 10));
        Iterator<T> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L9;
        r4.add(new f52((NativeAd.Image) r8.next()));
    L9:
        this.f5349c = r4;
        this.f5350d = this.f5347a.getBody();
        NativeAd.Image r9 = this.f5347a.getIcon();
        if (r9 == null) goto L12;
        r3 = new e52(r9);
    L12:
        this.f5351e = r3;
        this.f5352f = this.f5347a.getCallToAction();
        this.f5353g = this.f5347a.getAdvertiser();
        this.f5347a.getStarRating();
        this.f5354h = this.f5347a.getStore();
        this.f5355i = this.f5347a.getPrice();
        this.f5347a.getVideoController();
        this.f5356j = this.f5347a.hasVideoContent();
        NativeAd.AdChoicesInfo r10 = this.f5347a.getAttributionInfo();
        if (r10 == null) goto L20;
        r10.getText();
        List<NativeAd.Image> r11 = r10.getImages();
        if (r11 == null) goto L20;
        ArrayList r5 = new ArrayList(CollectionsKt.y(r11, 10));
        Iterator<T> r12 = r11.iterator();
    L18:
        if (r12.hasNext() == false) goto L20;
        r5.add(new d52((NativeAd.Image) r12.next()));
    L20:
        this.f5357k = this.f5347a.getAdChoicesContent();
        this.f5358l = this.f5347a.getMediatedMediaView();
        this.f5359m = this.f5347a.getMediatedAd();
        this.f5360n = this.f5347a.getExtras();
        this.f5361o = this.f5347a.getOverrideImpressionRecording();
        this.f5362p = this.f5347a.getOverrideClickHandling();
        this.f5363q = this.f5347a.getMediaContentAspectRatio();
        return;
    L8:
        r4 = null;
        goto L9
    }

    @Override // ads_mobile_sdk.c52
    public final View a() {
        return this.f5358l;
    }

    @Override // ads_mobile_sdk.c52
    public final boolean b() {
        return this.f5361o;
    }

    @Override // ads_mobile_sdk.c52
    public final View c() {
        return this.f5357k;
    }

    @Override // ads_mobile_sdk.c52
    public final boolean d() {
        return this.f5362p;
    }

    @Override // ads_mobile_sdk.c52
    public final void destroy() {
        this.f5347a.destroy();
    }

    @Override // ads_mobile_sdk.c52
    public final float e() {
        return this.f5363q;
    }

    @Override // ads_mobile_sdk.c52
    public final ArrayList f() {
        return this.f5349c;
    }

    @Override // ads_mobile_sdk.c52
    public final String getAdvertiser() {
        return this.f5353g;
    }

    @Override // ads_mobile_sdk.c52
    public final String getBody() {
        return this.f5350d;
    }

    @Override // ads_mobile_sdk.c52
    public final String getCallToAction() {
        return this.f5352f;
    }

    @Override // ads_mobile_sdk.c52
    public final Bundle getExtras() {
        return this.f5360n;
    }

    @Override // ads_mobile_sdk.c52
    public final boolean getHasVideoContent() {
        return this.f5356j;
    }

    @Override // ads_mobile_sdk.c52
    public final String getHeadline() {
        return this.f5348b;
    }

    @Override // ads_mobile_sdk.c52
    public final hc1 getIcon() {
        return this.f5351e;
    }

    @Override // ads_mobile_sdk.c52
    public final String getPrice() {
        return this.f5355i;
    }

    @Override // ads_mobile_sdk.c52
    public final String getStore() {
        return this.f5354h;
    }

    @Override // ads_mobile_sdk.c52
    public final void recordImpression() {
        this.f5347a.recordImpression();
    }

    @Override // ads_mobile_sdk.c52
    public final void a(View r3) {
        Intrinsics.h(r3, "view");
        this.f5347a.handleClick(r3);
    }

    @Override // ads_mobile_sdk.c52
    public final void b(View r3) {
        Intrinsics.h(r3, "view");
        this.f5347a.untrackView(r3);
    }

    @Override // ads_mobile_sdk.c52
    public final void a(View r3, Map r4, Map r5) {
        Intrinsics.h(r3, "containerView");
        Intrinsics.h(r4, "clickableAssetViews");
        Intrinsics.h(r5, "nonclickableAssetViews");
        this.f5347a.trackViews(r3, r4, r5);
    }
}
