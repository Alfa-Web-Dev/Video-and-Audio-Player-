package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\b\u0010!\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010'\u001a\u00020\"\u0012\u0006\u0010*\u001a\u00020\"\u0012\b\u0010-\u001a\u0004\u0018\u00010\b\u0012\u0006\u00100\u001a\u00020\b\u0012\b\u00106\u001a\u0004\u0018\u000101¢\u0006\u0004\b7\u00108R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\u001a\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010!\u001a\u0004\u0018\u00010\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010*\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u001c\u0010-\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010\n\u001a\u0004\b,\u0010\fR\u001a\u00100\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010\n\u001a\u0004\b/\u0010\fR\u0019\u00106\u001a\u0004\u0018\u0001018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationNativeAdConfiguration;", "Lcom/google/android/gms/ads/mediation/MediationAdConfiguration;", "Landroid/content/Context;", CampaignEx.JSON_KEY_AD_K, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "getBidResponse", "()Ljava/lang/String;", "bidResponse", "Landroid/os/Bundle;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/os/Bundle;", "getServerParameters", "()Landroid/os/Bundle;", "serverParameters", "n", "getMediationExtras", "mediationExtras", "", "o", "Z", "isTesting", "()Z", "Landroid/location/Location;", "p", "Landroid/location/Location;", "getLocation", "()Landroid/location/Location;", "location", "", CampaignEx.JSON_KEY_AD_Q, "I", "getTaggedForChildDirectedTreatment", "()I", "taggedForChildDirectedTreatment", "r", "getTaggedForUnderAgeTreatment", "taggedForUnderAgeTreatment", CmcdData.STREAMING_FORMAT_SS, "getMaxAdContentRating", "maxAdContentRating", "t", "getWatermark", MBridgeConstans.EXTRA_KEY_WM, "Lcom/google/android/gms/ads/nativead/NativeAdOptions;", "u", "Lcom/google/android/gms/ads/nativead/NativeAdOptions;", "getNativeAdOptions", "()Lcom/google/android/gms/ads/nativead/NativeAdOptions;", "nativeAdOptions", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;ZLandroid/location/Location;IILjava/lang/String;Ljava/lang/String;Lcom/google/android/gms/ads/nativead/NativeAdOptions;)V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class MediationNativeAdConfiguration extends MediationAdConfiguration {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Context f33473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f33474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Bundle f33475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Bundle f33476n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f33477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Location f33478p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f33479q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f33480r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f33481s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f33482t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final NativeAdOptions f33483u;

    public MediationNativeAdConfiguration(@NotNull Context r3, @NotNull String r4, @NotNull Bundle r5, @NotNull Bundle r6, boolean r7, @Nullable Location r8, int r9, int r10, @Nullable String r11, @NotNull String r12, @Nullable NativeAdOptions r13) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "bidResponse");
        Intrinsics.h(r5, "serverParameters");
        Intrinsics.h(r6, "mediationExtras");
        Intrinsics.h(r12, MBridgeConstans.EXTRA_KEY_WM);
        super(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
        this.f33473k = r3;
        this.f33474l = r4;
        this.f33475m = r5;
        this.f33476n = r6;
        this.f33477o = r7;
        this.f33478p = r8;
        this.f33479q = r9;
        this.f33480r = r10;
        this.f33481s = r11;
        this.f33482t = r12;
        this.f33483u = r13;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @NotNull
    public String getBidResponse() {
        return this.f33474l;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @NotNull
    public Context getContext() {
        return this.f33473k;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @Nullable
    public Location getLocation() {
        return this.f33478p;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @Nullable
    public String getMaxAdContentRating() {
        return this.f33481s;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @NotNull
    public Bundle getMediationExtras() {
        return this.f33476n;
    }

    @Nullable
    public final NativeAdOptions getNativeAdOptions() {
        return this.f33483u;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @NotNull
    public Bundle getServerParameters() {
        return this.f33475m;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public int getTaggedForChildDirectedTreatment() {
        return this.f33479q;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public int getTaggedForUnderAgeTreatment() {
        return this.f33480r;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @NotNull
    public String getWatermark() {
        return this.f33482t;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public boolean isTesting() {
        return this.f33477o;
    }
}
