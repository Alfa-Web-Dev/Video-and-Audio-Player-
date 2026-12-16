package com.google.android.libraries.ads.mobile.sdk.internal.common;

import ads_mobile_sdk.bc;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/common/ParentCommonConfig;", "", "", "", "noFillUrls", "Ljava/util/List;", "", "refreshIntervalInSeconds", "J", "gwsQueryId", "Ljava/lang/String;", "Lcom/google/gson/JsonObject;", "responseInfoExtras", "Lcom/google/gson/JsonObject;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class ParentCommonConfig {

    @SerializedName("gws_query_id")
    @JvmField
    @NotNull
    public final String gwsQueryId;

    @SerializedName("nofill_urls")
    @JvmField
    @NotNull
    public final List<String> noFillUrls;

    @SerializedName("refresh_interval")
    @JvmField
    public final long refreshIntervalInSeconds;

    @SerializedName("response_info_extras")
    @JvmField
    @NotNull
    public final JsonObject responseInfoExtras;

    public ParentCommonConfig(ArrayList r3, long r4, String r5, JsonObject r6) {
        Intrinsics.h(r3, "noFillUrls");
        Intrinsics.h(r5, "gwsQueryId");
        Intrinsics.h(r6, "responseInfoExtras");
        this.noFillUrls = r3;
        this.refreshIntervalInSeconds = r4;
        this.gwsQueryId = r5;
        this.responseInfoExtras = r6;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ParentCommonConfig) == true) goto L8;
        return false;
    L8:
        ParentCommonConfig r9 = (ParentCommonConfig) r8;
        if (Intrinsics.c(this.noFillUrls, r9.noFillUrls) == true) goto L12;
        return false;
    L12:
        if (this.refreshIntervalInSeconds == r9.refreshIntervalInSeconds) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.gwsQueryId, r9.gwsQueryId) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.responseInfoExtras, r9.responseInfoExtras) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.noFillUrls.hashCode() * 31;
        int r4 = (Long.hashCode(this.refreshIntervalInSeconds) + r3) * 31;
        int r5 = bc.a(this.gwsQueryId, r4, 31);
        return this.responseInfoExtras.hashCode() + r5;
    }

    public final String toString() {
        return "ParentCommonConfig(noFillUrls=" + this.noFillUrls + ", refreshIntervalInSeconds=" + this.refreshIntervalInSeconds + ", gwsQueryId=" + this.gwsQueryId + ", responseInfoExtras=" + this.responseInfoExtras + ")";
    }
}
