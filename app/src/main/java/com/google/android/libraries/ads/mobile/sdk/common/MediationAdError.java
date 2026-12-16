package com.google.android.libraries.ads.mobile.sdk.common;

import ads_mobile_sdk.bc;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/MediationAdError;", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseError;", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", PglCryptUtils.KEY_MESSAGE, "domain", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "()Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "d", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class MediationAdError extends BaseError<Integer> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f33726d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("Code")
    private final int f33727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("Message")
    @NotNull
    private final String f33728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("Domain")
    @NotNull
    private final String f33729c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/MediationAdError$Companion;", "", "()V", "GOOGLE_MOBILE_ADS_DOMAIN", "", "UNDEFINED_DOMAIN", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f33726d = new Companion(0);
    }

    public MediationAdError(int r3, String r4, String r5) {
        Intrinsics.h(r4, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r5, "domain");
        this.f33727a = r3;
        this.f33728b = r4;
        this.f33729c = r5;
    }

    public Integer a() {
        return Integer.valueOf(this.f33727a);
    }

    public final String b() {
        return this.f33729c;
    }

    public String c() {
        return this.f33728b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof MediationAdError) == true) goto L8;
        return false;
    L8:
        MediationAdError r6 = (MediationAdError) r5;
        if (this.f33727a == r6.f33727a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f33728b, r6.f33728b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f33729c, r6.f33729c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r3 = Integer.hashCode(this.f33727a) * 31;
        int r4 = bc.a(this.f33728b, r3, 31);
        return this.f33729c.hashCode() + r4;
    }

    public String toString() {
        String r3 = new GsonBuilder().setPrettyPrinting().serializeNulls().create().toJson(this);
        Intrinsics.g(r3, "toJson(...)");
        return r3;
    }
}
