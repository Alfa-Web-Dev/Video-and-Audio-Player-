package com.google.android.gms.ads.mediation;

import ads_mobile_sdk.b94;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\b&\u0018\u00002\u00020\u0001:\u00017B[\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0017\u001a\u00020\u0012\u0012\u0006\u0010\u001d\u001a\u00020\u0018\u0012\u0006\u0010 \u001a\u00020\u0018\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\b\u0010)\u001a\u0004\u0018\u00010$\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u00101\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u00104\u001a\u00020\u0012¢\u0006\u0004\b5\u00106J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u001a\u0010#\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0004R\u001c\u0010)\u001a\u0004\u0018\u00010$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b.\u0010\u0007R\u001c\u00101\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010\u0014\u001a\u0004\b0\u0010\u0016R\u001a\u00104\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010\u0014\u001a\u0004\b3\u0010\u0016¨\u00068"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationAdConfiguration;", "", "", "isTestRequest", "()Z", "", "taggedForChildDirectedTreatment", "()I", "taggedForUnderAgeTreatment", "Landroid/content/Context;", "context", "Landroid/view/View;", "getWatermarkView", "(Landroid/content/Context;)Landroid/view/View;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getBidResponse", "()Ljava/lang/String;", "bidResponse", "Landroid/os/Bundle;", "c", "Landroid/os/Bundle;", "getServerParameters", "()Landroid/os/Bundle;", "serverParameters", "d", "getMediationExtras", "mediationExtras", "e", "Z", "isTesting", "Landroid/location/Location;", "f", "Landroid/location/Location;", "getLocation", "()Landroid/location/Location;", "location", "g", "I", "getTaggedForChildDirectedTreatment", CmcdData.STREAMING_FORMAT_HLS, "getTaggedForUnderAgeTreatment", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getMaxAdContentRating", "maxAdContentRating", "j", "getWatermark", MBridgeConstans.EXTRA_KEY_WM, "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;ZLandroid/location/Location;IILjava/lang/String;Ljava/lang/String;)V", "TagForChildDirectedTreatment", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public abstract class MediationAdConfiguration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f33423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bundle f33425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Bundle f33426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f33427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Location f33428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f33429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f33430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f33431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f33432j;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationAdConfiguration$TagForChildDirectedTreatment;", "", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface TagForChildDirectedTreatment {

        @NotNull
        public static final Companion Companion = null;
        public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE = 0;
        public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE = 1;
        public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED = -1;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationAdConfiguration$TagForChildDirectedTreatment$Companion;", "", "", "TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE", "I", "TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE", "TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
        public static final class Companion {
            public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE = 0;
            public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE = 1;
            public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED = -1;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f33433a = null;

            static {
                f33433a = new Companion();
            }

            private Companion() {
            }
        }

        static {
            Companion = Companion.f33433a;
        }
    }

    public MediationAdConfiguration(@NotNull Context r3, @NotNull String r4, @NotNull Bundle r5, @NotNull Bundle r6, boolean r7, @Nullable Location r8, int r9, int r10, @Nullable String r11, @NotNull String r12) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "bidResponse");
        Intrinsics.h(r5, "serverParameters");
        Intrinsics.h(r6, "mediationExtras");
        Intrinsics.h(r12, MBridgeConstans.EXTRA_KEY_WM);
        this.f33423a = r3;
        this.f33424b = r4;
        this.f33425c = r5;
        this.f33426d = r6;
        this.f33427e = r7;
        this.f33428f = r8;
        this.f33429g = r9;
        this.f33430h = r10;
        this.f33431i = r11;
        this.f33432j = r12;
    }

    @NotNull
    public String getBidResponse() {
        return this.f33424b;
    }

    @NotNull
    public Context getContext() {
        return this.f33423a;
    }

    @Nullable
    public Location getLocation() {
        return this.f33428f;
    }

    @Nullable
    public String getMaxAdContentRating() {
        return this.f33431i;
    }

    @NotNull
    public Bundle getMediationExtras() {
        return this.f33426d;
    }

    @NotNull
    public Bundle getServerParameters() {
        return this.f33425c;
    }

    public int getTaggedForChildDirectedTreatment() {
        return this.f33429g;
    }

    public int getTaggedForUnderAgeTreatment() {
        return this.f33430h;
    }

    @NotNull
    public String getWatermark() {
        return this.f33432j;
    }

    @NotNull
    public final View getWatermarkView(@NotNull Context r3) {
        Intrinsics.h(r3, "context");
        ImageView r4 = new ImageView(r3);
        b94.a(r3, r4, getWatermark());
        return r4;
    }

    public final boolean isTestRequest() {
        return isTesting();
    }

    public boolean isTesting() {
        return this.f33427e;
    }

    public final int taggedForChildDirectedTreatment() {
        return getTaggedForChildDirectedTreatment();
    }

    public final int taggedForUnderAgeTreatment() {
        return getTaggedForUnderAgeTreatment();
    }
}
