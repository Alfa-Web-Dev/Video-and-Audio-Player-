package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import ads_mobile_sdk.b2;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/AppStats;", "", "", "sequenceNumber", "Ljava/lang/String;", "", "priorRequestCount", "I", "priorRequestInSessionCount", "", "timeInSessionMilliseconds", "J", "", "priorRequestCountByFormat", "Ljava/util/Map;", "numberOfConsentFormsShown", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class AppStats {

    @SerializedName("consent_form_action_identifier")
    @JvmField
    public final int numberOfConsentFormsShown;

    @SerializedName("preqs")
    @JvmField
    public final int priorRequestCount;

    @SerializedName("preqs_by_format")
    @JvmField
    @NotNull
    public final Map<String, Integer> priorRequestCountByFormat;

    @SerializedName("preqs_in_session")
    @JvmField
    public final int priorRequestInSessionCount;

    @SerializedName("seq_num")
    @JvmField
    @NotNull
    public final String sequenceNumber;

    @SerializedName("time_in_session")
    @JvmField
    public final long timeInSessionMilliseconds;

    public AppStats(String r3, int r4, int r5, long r6, Map r7, int r8) {
        Intrinsics.h(r3, "sequenceNumber");
        Intrinsics.h(r7, "priorRequestCountByFormat");
        this.sequenceNumber = r3;
        this.priorRequestCount = r4;
        this.priorRequestInSessionCount = r5;
        this.timeInSessionMilliseconds = r6;
        this.priorRequestCountByFormat = r7;
        this.numberOfConsentFormsShown = r8;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof AppStats) == true) goto L8;
        return false;
    L8:
        AppStats r9 = (AppStats) r8;
        if (Intrinsics.c(this.sequenceNumber, r9.sequenceNumber) == true) goto L12;
        return false;
    L12:
        if (this.priorRequestCount == r9.priorRequestCount) goto L15;
        return false;
    L15:
        if (this.priorRequestInSessionCount == r9.priorRequestInSessionCount) goto L18;
        return false;
    L18:
        if (this.timeInSessionMilliseconds == r9.timeInSessionMilliseconds) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.priorRequestCountByFormat, r9.priorRequestCountByFormat) == true) goto L24;
        return false;
    L24:
        if (this.numberOfConsentFormsShown == r9.numberOfConsentFormsShown) goto L26;
        return false;
    L26:
        return true;
    }

    public final int hashCode() {
        int r3 = this.sequenceNumber.hashCode() * 31;
        int r4 = b2.a(this.priorRequestCount, r3, 31);
        int r5 = b2.a(this.priorRequestInSessionCount, r4, 31);
        int r6 = (Long.hashCode(this.timeInSessionMilliseconds) + r5) * 31;
        int r7 = (this.priorRequestCountByFormat.hashCode() + r6) * 31;
        return Integer.hashCode(this.numberOfConsentFormsShown) + r7;
    }

    public final String toString() {
        return "AppStats(sequenceNumber=" + this.sequenceNumber + ", priorRequestCount=" + this.priorRequestCount + ", priorRequestInSessionCount=" + this.priorRequestInSessionCount + ", timeInSessionMilliseconds=" + this.timeInSessionMilliseconds + ", priorRequestCountByFormat=" + this.priorRequestCountByFormat + ", numberOfConsentFormsShown=" + this.numberOfConsentFormsShown + ")";
    }
}
