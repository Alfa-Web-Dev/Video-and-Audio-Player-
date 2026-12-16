package com.rareprob.core_pulgin.plugins.referral.presentation;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/presentation/ReferralState;", "", "", "Lcom/rareprob/core_pulgin/plugins/referral/domain/model/ReferralMetaData;", "referralItems", "", "isLoading", "<init>", "(Ljava/util/List;Z)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReferralState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f59229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f59230b;

    public ReferralState(List r3, boolean r4) {
        Intrinsics.h(r3, "referralItems");
        this.f59229a = r3;
        this.f59230b = r4;
    }

    public final List a() {
        return this.f59229a;
    }

    public final boolean b() {
        return this.f59230b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReferralState) == true) goto L8;
        return false;
    L8:
        ReferralState r6 = (ReferralState) r5;
        if (Intrinsics.c(this.f59229a, r6.f59229a) == true) goto L12;
        return false;
    L12:
        if (this.f59230b == r6.f59230b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.f59229a.hashCode() * 31) + Boolean.hashCode(this.f59230b);
    }

    public String toString() {
        return "ReferralState(referralItems=" + this.f59229a + ", isLoading=" + this.f59230b + ")";
    }

    public /* synthetic */ ReferralState(List r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = CollectionsKt.n();
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = false;
    L8:
        this(r3, r4);
    }
}
