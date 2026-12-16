package ads_mobile_sdk;

import android.location.Location;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import java.util.Date;
import java.util.Set;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class la2 implements NativeMediationAdRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f9245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Location f9250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final NativeAdOptions f9251g;

    public la2(Set r3, boolean r4, int r5, int r6, String r7, Location r8, NativeAdOptions r9) {
        Intrinsics.h(r9, "nativeAdOptions");
        this.f9245a = r3;
        this.f9246b = r4;
        this.f9247c = r5;
        this.f9248d = r6;
        this.f9249e = r7;
        this.f9250f = r8;
        this.f9251g = r9;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final float getAdVolume() {
        throw new NotImplementedError("An operation is not implemented: b/304323160 Not yet implemented");
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Date getBirthday() {
        return null;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int getGender() {
        return 0;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Set getKeywords() {
        return this.f9245a;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final Location getLocation() {
        return this.f9250f;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final String getMaxAdContentRating() {
        return this.f9249e;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final com.google.android.gms.ads.formats.NativeAdOptions getNativeAdOptions() {
        com.google.android.gms.ads.formats.NativeAdOptions.Builder r3 = new com.google.android.gms.ads.formats.NativeAdOptions.Builder().setAdChoicesPlacement(this.f9251g.getAdChoicesPlacement()).setMediaAspectRatio(this.f9251g.getMediaAspectRatio());
        int r4 = this.f9251g.getMediaAspectRatio();
        int r5 = 2;
        if (r4 == 2) goto L9;
        if (r4 == 3) goto L7;
        r5 = 0;
        goto L9
    L7:
        r5 = 1;
    L9:
        return r3.setImageOrientation(r5).setVideoOptions(this.f9251g.getVideoOptions()).setReturnUrlsForImageAssets(this.f9251g.shouldReturnUrlsForImageAssets()).setRequestMultipleImages(this.f9251g.shouldRequestMultipleImages()).build();
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final NativeAdOptions getNativeAdRequestOptions() {
        return this.f9251g;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final boolean isAdMuted() {
        throw new NotImplementedError("An operation is not implemented: b/304323160 Not yet implemented");
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean isDesignedForFamilies() {
        return false;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final boolean isTesting() {
        return this.f9246b;
    }

    @Override // com.google.android.gms.ads.mediation.NativeMediationAdRequest
    public final boolean isUnifiedNativeAdRequested() {
        return true;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int taggedForChildDirectedTreatment() {
        return this.f9247c;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdRequest
    public final int taggedForUnderAgeTreatment() {
        return this.f9248d;
    }

    public /* synthetic */ la2(Set r9, boolean r10, int r11, int r12, String r13, NativeAdOptions r14) {
        this(r9, r10, r11, r12, r13, null, r14);
    }
}
