package com.rareprob.core_pulgin.plugins.reward.domain.model;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.database.IgnoreExtraProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@IgnoreExtraProperties
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/domain/model/FirebaseRewardData;", "", "uid", "", "earnedCoins", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUid", "()Ljava/lang/String;", "setUid", "(Ljava/lang/String;)V", "getEarnedCoins", "setEarnedCoins", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FirebaseRewardData {

    @NotNull
    private String earnedCoins;

    @NotNull
    private String uid;

    /* JADX WARN: Multi-variable type inference failed */
    public FirebaseRewardData() {
        Object[] r3 = 0 == true ? 1 : 0;
        this(null, r3, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FirebaseRewardData copy$default(FirebaseRewardData r3, String r4, String r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = r3.uid;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.earnedCoins;
    L9:
        return r3.copy(r4, r5);
    }

    @NotNull
    public final String component1() {
        return this.uid;
    }

    @NotNull
    public final String component2() {
        return this.earnedCoins;
    }

    @NotNull
    public final FirebaseRewardData copy(@NotNull String r3, @NotNull String r4) {
        Intrinsics.h(r3, "uid");
        Intrinsics.h(r4, "earnedCoins");
        return new FirebaseRewardData(r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FirebaseRewardData) == true) goto L8;
        return false;
    L8:
        FirebaseRewardData r6 = (FirebaseRewardData) r5;
        if (Intrinsics.c(this.uid, r6.uid) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.earnedCoins, r6.earnedCoins) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final String getEarnedCoins() {
        return this.earnedCoins;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (this.uid.hashCode() * 31) + this.earnedCoins.hashCode();
    }

    public final void setEarnedCoins(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.earnedCoins = r3;
    }

    public final void setUid(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.uid = r3;
    }

    @NotNull
    public String toString() {
        return "FirebaseRewardData(uid=" + this.uid + ", earnedCoins=" + this.earnedCoins + ")";
    }

    public FirebaseRewardData(@NotNull String r3, @NotNull String r4) {
        Intrinsics.h(r3, "uid");
        Intrinsics.h(r4, "earnedCoins");
        this.uid = r3;
        this.earnedCoins = r4;
    }

    public /* synthetic */ FirebaseRewardData(String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = "";
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = "";
    L8:
        this(r3, r4);
    }
}
