package com.google.android.libraries.ads.mobile.sdk.internal.initialization;

import ads_mobile_sdk.bc;
import com.google.ads.mediation.mintegral.MintegralConstants;
import com.google.gson.annotations.SerializedName;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/initialization/ConfigLoaderRequest;", "", "", "appId", "Ljava/lang/String;", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "isCalledFromInit", "Z", "packageName", "", "versionCode", "Ljava/lang/Integer;", "afmaVersion", "experimentIds", "inspectorEnabled", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class ConfigLoaderRequest {

    @SerializedName(MintegralConstants.AD_UNIT_ID)
    @JvmField
    @Nullable
    public final String adUnitId;

    @SerializedName("js")
    @JvmField
    @NotNull
    public final String afmaVersion;

    @SerializedName("app_id")
    @JvmField
    @NotNull
    public final String appId;

    @SerializedName("experiment_ids")
    @JvmField
    @NotNull
    public final String experimentIds;

    @SerializedName("inspector_enabled")
    @JvmField
    public final boolean inspectorEnabled;

    @SerializedName("is_init")
    @JvmField
    public final boolean isCalledFromInit;

    @SerializedName("pn")
    @JvmField
    @NotNull
    public final String packageName;

    @SerializedName("version")
    @JvmField
    @Nullable
    public final Integer versionCode;

    public ConfigLoaderRequest(String r3, String r4, boolean r5, String r6, Integer r7, String r8, String r9, boolean r10) {
        Intrinsics.h(r3, "appId");
        Intrinsics.h(r6, "packageName");
        Intrinsics.h(r8, "afmaVersion");
        Intrinsics.h(r9, "experimentIds");
        this.appId = r3;
        this.adUnitId = r4;
        this.isCalledFromInit = r5;
        this.packageName = r6;
        this.versionCode = r7;
        this.afmaVersion = r8;
        this.experimentIds = r9;
        this.inspectorEnabled = r10;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConfigLoaderRequest) == true) goto L8;
        return false;
    L8:
        ConfigLoaderRequest r6 = (ConfigLoaderRequest) r5;
        if (Intrinsics.c(this.appId, r6.appId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.adUnitId, r6.adUnitId) == true) goto L15;
        return false;
    L15:
        if (this.isCalledFromInit == r6.isCalledFromInit) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.packageName, r6.packageName) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.versionCode, r6.versionCode) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.afmaVersion, r6.afmaVersion) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.experimentIds, r6.experimentIds) == true) goto L30;
        return false;
    L30:
        if (this.inspectorEnabled == r6.inspectorEnabled) goto L32;
        return false;
    L32:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public final int hashCode() {
        int r3 = this.appId.hashCode() * 31;
        String r4 = this.adUnitId;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        boolean r8 = this.isCalledFromInit;
        ?? r9 = 1;
        ?? r10 = r8;
        if (r8 == false) goto L9;
        r10 = 1;
    L9:
        int r11 = bc.a(this.packageName, (r7 + r10) * 31, 31);
        Integer r12 = this.versionCode;
        if (r12 == null) goto L13;
        r5 = r12.hashCode();
    L13:
        int r13 = bc.a(this.experimentIds, bc.a(this.afmaVersion, (r11 + r5) * 31, 31), 31);
        boolean r14 = this.inspectorEnabled;
        if (r14 == true) goto L18;
        r9 = r14;
    L18:
        return r13 + r9;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "ConfigLoaderRequest(appId=" + this.appId + ", adUnitId=" + this.adUnitId + ", isCalledFromInit=" + this.isCalledFromInit + ", packageName=" + this.packageName + ", versionCode=" + this.versionCode + ", afmaVersion=" + this.afmaVersion + ", experimentIds=" + this.experimentIds + ", inspectorEnabled=" + this.inspectorEnabled + ")";
    }
}
