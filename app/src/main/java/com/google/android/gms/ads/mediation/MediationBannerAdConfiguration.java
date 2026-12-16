package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.AdSize;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\b\u0010!\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010'\u001a\u00020\"\u0012\u0006\u0010*\u001a\u00020\"\u0012\b\u0010-\u001a\u0004\u0018\u00010\b\u0012\u0006\u00103\u001a\u00020.\u0012\u0006\u00106\u001a\u00020\b¢\u0006\u0004\b7\u00108R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\u001a\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010!\u001a\u0004\u0018\u00010\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010*\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u001c\u0010-\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010\n\u001a\u0004\b,\u0010\fR\u0017\u00103\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00106\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u0010\n\u001a\u0004\b5\u0010\f¨\u00069"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationBannerAdConfiguration;", "Lcom/google/android/gms/ads/mediation/MediationAdConfiguration;", "Landroid/content/Context;", CampaignEx.JSON_KEY_AD_K, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "getBidResponse", "()Ljava/lang/String;", "bidResponse", "Landroid/os/Bundle;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/os/Bundle;", "getServerParameters", "()Landroid/os/Bundle;", "serverParameters", "n", "getMediationExtras", "mediationExtras", "", "o", "Z", "isTesting", "()Z", "Landroid/location/Location;", "p", "Landroid/location/Location;", "getLocation", "()Landroid/location/Location;", "location", "", CampaignEx.JSON_KEY_AD_Q, "I", "getTaggedForChildDirectedTreatment", "()I", "taggedForChildDirectedTreatment", "r", "getTaggedForUnderAgeTreatment", "taggedForUnderAgeTreatment", CmcdData.STREAMING_FORMAT_SS, "getMaxAdContentRating", "maxAdContentRating", "Lcom/google/android/gms/ads/AdSize;", "t", "Lcom/google/android/gms/ads/AdSize;", "getAdSize", "()Lcom/google/android/gms/ads/AdSize;", "adSize", "u", "getWatermark", MBridgeConstans.EXTRA_KEY_WM, "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;ZLandroid/location/Location;IILjava/lang/String;Lcom/google/android/gms/ads/AdSize;Ljava/lang/String;)V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class MediationBannerAdConfiguration extends MediationAdConfiguration {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Context f33450k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f33451l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Bundle f33452m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Bundle f33453n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f33454o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Location f33455p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f33456q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f33457r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f33458s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final AdSize f33459t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f33460u;

    public MediationBannerAdConfiguration(@NotNull Context r13, @NotNull String r14, @NotNull Bundle r15, @NotNull Bundle r16, boolean r17, @Nullable Location r18, int r19, int r20, @Nullable String r21, @NotNull AdSize r22, @NotNull String r23) {
        Intrinsics.h(r13, "context");
        Intrinsics.h(r14, "bidResponse");
        Intrinsics.h(r15, "serverParameters");
        Intrinsics.h(r16, "mediationExtras");
        Intrinsics.h(r22, "adSize");
        Intrinsics.h(r23, MBridgeConstans.EXTRA_KEY_WM);
        super(r13, r14, r15, r16, r17, r18, r19, r20, r21, r23);
        this.f33450k = r13;
        this.f33451l = r14;
        this.f33452m = r15;
        this.f33453n = r16;
        this.f33454o = r17;
        this.f33455p = r18;
        this.f33456q = r19;
        this.f33457r = r20;
        this.f33458s = r21;
        this.f33459t = r22;
        this.f33460u = r23;
    }

    @NotNull
    public final AdSize getAdSize() {
        return this.f33459t;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @NotNull
    public String getBidResponse() {
        return this.f33451l;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @NotNull
    public Context getContext() {
        return this.f33450k;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @Nullable
    public Location getLocation() {
        return this.f33455p;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @Nullable
    public String getMaxAdContentRating() {
        return this.f33458s;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @NotNull
    public Bundle getMediationExtras() {
        return this.f33453n;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @NotNull
    public Bundle getServerParameters() {
        return this.f33452m;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public int getTaggedForChildDirectedTreatment() {
        return this.f33456q;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public int getTaggedForUnderAgeTreatment() {
        return this.f33457r;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    @NotNull
    public String getWatermark() {
        return this.f33460u;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdConfiguration
    public boolean isTesting() {
        return this.f33454o;
    }
}
