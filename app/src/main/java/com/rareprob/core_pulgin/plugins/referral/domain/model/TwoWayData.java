package com.rareprob.core_pulgin.plugins.referral.domain.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/domain/model/TwoWayData;", "", "", "premiumValidity", "", "twoWayRewardStatus", "referralDefaultPremiumValidity", "<init>", "(JZJ)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "()Z", "setReferralDefaultPremiumValidity", "(J)V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TwoWayData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f59082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f59083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f59084c;

    public TwoWayData(long r3, boolean r4, long r5) {
        this.f59082a = r3;
        this.f59083b = r4;
        this.f59084c = r5;
    }

    public final long a() {
        return this.f59082a;
    }

    public final long b() {
        return this.f59084c;
    }

    public final boolean c() {
        return this.f59083b;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof TwoWayData) == true) goto L8;
        return false;
    L8:
        TwoWayData r9 = (TwoWayData) r8;
        if (this.f59082a == r9.f59082a) goto L12;
        return false;
    L12:
        if (this.f59083b == r9.f59083b) goto L15;
        return false;
    L15:
        if (this.f59084c == r9.f59084c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f59082a) * 31) + Boolean.hashCode(this.f59083b)) * 31) + Long.hashCode(this.f59084c);
    }

    public String toString() {
        return "TwoWayData(premiumValidity=" + this.f59082a + ", twoWayRewardStatus=" + this.f59083b + ", referralDefaultPremiumValidity=" + this.f59084c + ")";
    }

    public /* synthetic */ TwoWayData(long r3, boolean r5, long r6, int r8, DefaultConstructorMarker r9) {
        if ((r8 & 1) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = false;
    L9:
        if ((r8 & 4) == 0) goto L12;
        long r7 = 0;
    L13:
        this(r3, r5, r7);
        return;
    L12:
        r7 = r6;
        goto L13
    }
}
