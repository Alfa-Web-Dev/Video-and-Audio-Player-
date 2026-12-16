package com.rareprob.core_pulgin.plugins.referral.data.local.entity;

import androidx.annotation.Keep;
import androidx.room.Entity;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Entity(primaryKeys = {"referrerUid", "referredUid"})
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/data/local/entity/ReferralEntity;", "", "referrerUid", "", "referredUid", "referredUserName", "isUserReferred", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getReferrerUid", "()Ljava/lang/String;", "setReferrerUid", "(Ljava/lang/String;)V", "getReferredUid", "setReferredUid", "getReferredUserName", "setReferredUserName", "()Z", "setUserReferred", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReferralEntity {
    private boolean isUserReferred;

    @NotNull
    private String referredUid;

    @NotNull
    private String referredUserName;

    @NotNull
    private String referrerUid;

    public ReferralEntity() {
        String r3 = null;
        String r4 = null;
        String r5 = null;
        boolean r6 = false;
        this(r3, r4, r5, r6, 15, null);
    }

    public static /* synthetic */ ReferralEntity copy$default(ReferralEntity r3, String r4, String r5, String r6, boolean r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r4 = r3.referrerUid;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = r3.referredUid;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r6 = r3.referredUserName;
    L12:
        if ((r8 & 8) == 0) goto L15;
        r7 = r3.isUserReferred;
    L15:
        return r3.copy(r4, r5, r6, r7);
    }

    @NotNull
    public final String component1() {
        return this.referrerUid;
    }

    @NotNull
    public final String component2() {
        return this.referredUid;
    }

    @NotNull
    public final String component3() {
        return this.referredUserName;
    }

    public final boolean component4() {
        return this.isUserReferred;
    }

    @NotNull
    public final ReferralEntity copy(@NotNull String r3, @NotNull String r4, @NotNull String r5, boolean r6) {
        Intrinsics.h(r3, "referrerUid");
        Intrinsics.h(r4, "referredUid");
        Intrinsics.h(r5, "referredUserName");
        return new ReferralEntity(r3, r4, r5, r6);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReferralEntity) == true) goto L8;
        return false;
    L8:
        ReferralEntity r6 = (ReferralEntity) r5;
        if (Intrinsics.c(this.referrerUid, r6.referrerUid) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.referredUid, r6.referredUid) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.referredUserName, r6.referredUserName) == true) goto L18;
        return false;
    L18:
        if (this.isUserReferred == r6.isUserReferred) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final String getReferredUid() {
        return this.referredUid;
    }

    @NotNull
    public final String getReferredUserName() {
        return this.referredUserName;
    }

    @NotNull
    public final String getReferrerUid() {
        return this.referrerUid;
    }

    public int hashCode() {
        return (((((this.referrerUid.hashCode() * 31) + this.referredUid.hashCode()) * 31) + this.referredUserName.hashCode()) * 31) + Boolean.hashCode(this.isUserReferred);
    }

    public final boolean isUserReferred() {
        return this.isUserReferred;
    }

    public final void setReferredUid(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.referredUid = r3;
    }

    public final void setReferredUserName(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.referredUserName = r3;
    }

    public final void setReferrerUid(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.referrerUid = r3;
    }

    public final void setUserReferred(boolean r3) {
        this.isUserReferred = r3;
    }

    @NotNull
    public String toString() {
        return "ReferralEntity(referrerUid=" + this.referrerUid + ", referredUid=" + this.referredUid + ", referredUserName=" + this.referredUserName + ", isUserReferred=" + this.isUserReferred + ")";
    }

    public ReferralEntity(@NotNull String r3, @NotNull String r4, @NotNull String r5, boolean r6) {
        Intrinsics.h(r3, "referrerUid");
        Intrinsics.h(r4, "referredUid");
        Intrinsics.h(r5, "referredUserName");
        this.referrerUid = r3;
        this.referredUid = r4;
        this.referredUserName = r5;
        this.isUserReferred = r6;
    }

    public /* synthetic */ ReferralEntity(String r3, String r4, String r5, boolean r6, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 1) == 0) goto L6;
        r3 = "";
    L6:
        if ((r7 & 2) == 0) goto L9;
        r4 = "";
    L9:
        if ((r7 & 4) == 0) goto L12;
        r5 = "";
    L12:
        if ((r7 & 8) == 0) goto L14;
        r6 = false;
    L14:
        this(r3, r4, r5, r6);
    }
}
