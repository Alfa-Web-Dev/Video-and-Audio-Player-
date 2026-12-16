package com.rareprob.core_pulgin.plugins.reward.domain.model;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/domain/model/ThemeData;", "", ViewHierarchyConstants.TAG_KEY, "", "rewardCoins", "<init>", "(JJ)V", "getTag", "()J", "getRewardCoins", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThemeData {
    private final long rewardCoins;
    private final long tag;

    public ThemeData() {
        long r3 = 0;
        long r4 = 0;
        this(r3, r4, 3, null);
    }

    public static /* synthetic */ ThemeData copy$default(ThemeData r3, long r4, long r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = r3.tag;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.rewardCoins;
    L9:
        return r3.copy(r4, r5);
    }

    public final long component1() {
        return this.tag;
    }

    public final long component2() {
        return this.rewardCoins;
    }

    @NotNull
    public final ThemeData copy(long r3, long r4) {
        return new ThemeData(r3, r4);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ThemeData) == true) goto L8;
        return false;
    L8:
        ThemeData r9 = (ThemeData) r8;
        if (this.tag == r9.tag) goto L12;
        return false;
    L12:
        if (this.rewardCoins == r9.rewardCoins) goto L14;
        return false;
    L14:
        return true;
    }

    public final long getRewardCoins() {
        return this.rewardCoins;
    }

    public final long getTag() {
        return this.tag;
    }

    public int hashCode() {
        return (Long.hashCode(this.tag) * 31) + Long.hashCode(this.rewardCoins);
    }

    @NotNull
    public String toString() {
        return "ThemeData(tag=" + this.tag + ", rewardCoins=" + this.rewardCoins + ")";
    }

    public ThemeData(long r3, long r4) {
        this.tag = r3;
        this.rewardCoins = r4;
    }

    public /* synthetic */ ThemeData(long r3, long r5, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 1) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r7 & 2) == 0) goto L8;
        r5 = 0;
    L8:
        this(r3, r5);
    }
}
