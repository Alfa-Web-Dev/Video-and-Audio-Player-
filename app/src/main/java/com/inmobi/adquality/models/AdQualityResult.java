package com.inmobi.adquality.models;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/inmobi/adquality/models/AdQualityResult;", "", "imageLocation", "", "sdkModelResult", "beaconUrl", "extras", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImageLocation", "()Ljava/lang/String;", "setImageLocation", "(Ljava/lang/String;)V", "getSdkModelResult", "setSdkModelResult", "getBeaconUrl", "getExtras", "setExtras", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdQualityResult {

    @NotNull
    private final String beaconUrl;

    @Nullable
    private String extras;

    @NotNull
    private String imageLocation;

    @Nullable
    private String sdkModelResult;

    public AdQualityResult(@NotNull String r3, @Nullable String r4, @NotNull String r5, @Nullable String r6) {
        Intrinsics.h(r3, "imageLocation");
        Intrinsics.h(r5, "beaconUrl");
        this.imageLocation = r3;
        this.sdkModelResult = r4;
        this.beaconUrl = r5;
        this.extras = r6;
    }

    public static /* synthetic */ AdQualityResult copy$default(AdQualityResult r3, String r4, String r5, String r6, String r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r4 = r3.imageLocation;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = r3.sdkModelResult;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r6 = r3.beaconUrl;
    L12:
        if ((r8 & 8) == 0) goto L15;
        r7 = r3.extras;
    L15:
        return r3.copy(r4, r5, r6, r7);
    }

    @NotNull
    public final String component1() {
        return this.imageLocation;
    }

    @Nullable
    public final String component2() {
        return this.sdkModelResult;
    }

    @NotNull
    public final String component3() {
        return this.beaconUrl;
    }

    @Nullable
    public final String component4() {
        return this.extras;
    }

    @NotNull
    public final AdQualityResult copy(@NotNull String r3, @Nullable String r4, @NotNull String r5, @Nullable String r6) {
        Intrinsics.h(r3, "imageLocation");
        Intrinsics.h(r5, "beaconUrl");
        return new AdQualityResult(r3, r4, r5, r6);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdQualityResult) == true) goto L8;
        return false;
    L8:
        AdQualityResult r6 = (AdQualityResult) r5;
        if (Intrinsics.c(this.imageLocation, r6.imageLocation) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.sdkModelResult, r6.sdkModelResult) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.beaconUrl, r6.beaconUrl) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.extras, r6.extras) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final String getBeaconUrl() {
        return this.beaconUrl;
    }

    @Nullable
    public final String getExtras() {
        return this.extras;
    }

    @NotNull
    public final String getImageLocation() {
        return this.imageLocation;
    }

    @Nullable
    public final String getSdkModelResult() {
        return this.sdkModelResult;
    }

    public int hashCode() {
        int r3 = this.imageLocation.hashCode() * 31;
        String r4 = this.sdkModelResult;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (this.beaconUrl.hashCode() + ((r3 + r6) * 31)) * 31;
        String r8 = this.extras;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final void setExtras(@Nullable String r3) {
        this.extras = r3;
    }

    public final void setImageLocation(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.imageLocation = r3;
    }

    public final void setSdkModelResult(@Nullable String r3) {
        this.sdkModelResult = r3;
    }

    @NotNull
    public String toString() {
        return "AdQualityResult(imageLocation=" + this.imageLocation + ", sdkModelResult=" + this.sdkModelResult + ", beaconUrl=" + this.beaconUrl + ", extras=" + this.extras + ")";
    }

    public /* synthetic */ AdQualityResult(String r3, String r4, String r5, String r6, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 8) == 0) goto L5;
        r6 = null;
    L5:
        this(r3, r4, r5, r6);
    }
}
