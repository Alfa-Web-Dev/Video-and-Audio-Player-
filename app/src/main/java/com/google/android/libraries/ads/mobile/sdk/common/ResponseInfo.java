package com.google.android.libraries.ads.mobile.sdk.common;

import android.os.Bundle;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.libraries.ads.mobile.sdk.internal.util.AndroidBundleTypeAdapterFactory;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\"¨\u0006#"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/ResponseInfo;", "", "", "adapterClassName", "responseId", "Landroid/os/Bundle;", "responseExtras", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdSourceResponseInfo;", "loadedAdSourceResponseInfo", "", "adSourceResponses", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Lcom/google/android/libraries/ads/mobile/sdk/common/AdSourceResponseInfo;Ljava/util/List;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "d", "c", "Landroid/os/Bundle;", "getResponseExtras", "()Landroid/os/Bundle;", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdSourceResponseInfo;", "()Lcom/google/android/libraries/ads/mobile/sdk/common/AdSourceResponseInfo;", "e", "Ljava/util/List;", "()Ljava/util/List;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class ResponseInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("Mediation Adapter Class Name")
    @Nullable
    private final String f33776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("Response ID")
    @Nullable
    private final String f33777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("Response Extras")
    @NotNull
    private final Bundle f33778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("Loaded Ad Source Response Info")
    @Nullable
    private final AdSourceResponseInfo f33779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("Ad Source Responses")
    @NotNull
    private final List<AdSourceResponseInfo> f33780e;

    public ResponseInfo(String r3, String r4, Bundle r5, AdSourceResponseInfo r6, List r7) {
        Intrinsics.h(r5, "responseExtras");
        Intrinsics.h(r7, "adSourceResponses");
        this.f33776a = r3;
        this.f33777b = r4;
        this.f33778c = r5;
        this.f33779d = r6;
        this.f33780e = r7;
    }

    public final List a() {
        return this.f33780e;
    }

    public final String b() {
        return this.f33776a;
    }

    public final AdSourceResponseInfo c() {
        return this.f33779d;
    }

    public final String d() {
        return this.f33777b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ResponseInfo) == true) goto L8;
        return false;
    L8:
        ResponseInfo r6 = (ResponseInfo) r5;
        if (Intrinsics.c(this.f33776a, r6.f33776a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f33777b, r6.f33777b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f33778c, r6.f33778c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f33779d, r6.f33779d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f33780e, r6.f33780e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        String r3 = this.f33776a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f33777b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (this.f33778c.hashCode() + ((r6 + r8) * 31)) * 31;
        AdSourceResponseInfo r10 = this.f33779d;
        if (r10 == null) goto L15;
        r4 = r10.hashCode();
    L15:
        return this.f33780e.hashCode() + ((r9 + r4) * 31);
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        String r3 = new GsonBuilder().registerTypeAdapterFactory(new AndroidBundleTypeAdapterFactory()).setPrettyPrinting().serializeNulls().create().toJson(this);
        Intrinsics.g(r3, "toJson(...)");
        return r3;
    }
}
