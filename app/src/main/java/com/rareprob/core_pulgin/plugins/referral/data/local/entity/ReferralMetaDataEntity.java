package com.rareprob.core_pulgin.plugins.referral.data.local.entity;

import androidx.annotation.Keep;
import androidx.room.Entity;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.rareprob.core_pulgin.plugins.referral.domain.model.ReferralMetaData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Entity(primaryKeys = {"id", "friendDisplayCount", "daysValidity"})
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010 \u001a\u00020!J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003JO\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010*\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0018\"\u0004\b\u001b\u0010\u001aR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/data/local/entity/ReferralMetaDataEntity;", "", "id", "", "friendDisplayCount", "giftUnlockCount", "daysValidity", "isLocked", "", "isClaimed", "unlockStartTime", "", "<init>", "(IIIIZZJ)V", "getId", "()I", "setId", "(I)V", "getFriendDisplayCount", "setFriendDisplayCount", "getGiftUnlockCount", "setGiftUnlockCount", "getDaysValidity", "setDaysValidity", "()Z", "setLocked", "(Z)V", "setClaimed", "getUnlockStartTime", "()J", "setUnlockStartTime", "(J)V", "toReferralMetaData", "Lcom/rareprob/core_pulgin/plugins/referral/domain/model/ReferralMetaData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReferralMetaDataEntity {
    private int daysValidity;
    private int friendDisplayCount;
    private int giftUnlockCount;
    private int id;
    private boolean isClaimed;
    private boolean isLocked;
    private long unlockStartTime;

    public ReferralMetaDataEntity() {
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        boolean r7 = false;
        boolean r8 = false;
        long r9 = 0;
        this(r3, r4, r5, r6, r7, r8, r9, 127, null);
    }

    public static /* synthetic */ ReferralMetaDataEntity copy$default(ReferralMetaDataEntity r3, int r4, int r5, int r6, int r7, boolean r8, boolean r9, long r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r4 = r3.id;
    L6:
        if ((r11 & 2) == 0) goto L9;
        r5 = r3.friendDisplayCount;
    L9:
        if ((r11 & 4) == 0) goto L12;
        r6 = r3.giftUnlockCount;
    L12:
        if ((r11 & 8) == 0) goto L15;
        r7 = r3.daysValidity;
    L15:
        if ((r11 & 16) == 0) goto L18;
        r8 = r3.isLocked;
    L18:
        if ((r11 & 32) == 0) goto L21;
        r9 = r3.isClaimed;
    L21:
        if ((r11 & 64) == 0) goto L23;
        r10 = r3.unlockStartTime;
    L23:
        long r13 = r10;
        boolean r14 = r8;
        boolean r15 = r9;
        int r16 = r6;
        int r17 = r7;
        return r3.copy(r4, r5, r16, r17, r14, r15, r13);
    }

    public final int component1() {
        return this.id;
    }

    public final int component2() {
        return this.friendDisplayCount;
    }

    public final int component3() {
        return this.giftUnlockCount;
    }

    public final int component4() {
        return this.daysValidity;
    }

    public final boolean component5() {
        return this.isLocked;
    }

    public final boolean component6() {
        return this.isClaimed;
    }

    public final long component7() {
        return this.unlockStartTime;
    }

    @NotNull
    public final ReferralMetaDataEntity copy(int r10, int r11, int r12, int r13, boolean r14, boolean r15, long r16) {
        return new ReferralMetaDataEntity(r10, r11, r12, r13, r14, r15, r16);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ReferralMetaDataEntity) == true) goto L8;
        return false;
    L8:
        ReferralMetaDataEntity r9 = (ReferralMetaDataEntity) r8;
        if (this.id == r9.id) goto L12;
        return false;
    L12:
        if (this.friendDisplayCount == r9.friendDisplayCount) goto L15;
        return false;
    L15:
        if (this.giftUnlockCount == r9.giftUnlockCount) goto L18;
        return false;
    L18:
        if (this.daysValidity == r9.daysValidity) goto L21;
        return false;
    L21:
        if (this.isLocked == r9.isLocked) goto L24;
        return false;
    L24:
        if (this.isClaimed == r9.isClaimed) goto L27;
        return false;
    L27:
        if (this.unlockStartTime == r9.unlockStartTime) goto L29;
        return false;
    L29:
        return true;
    }

    public final int getDaysValidity() {
        return this.daysValidity;
    }

    public final int getFriendDisplayCount() {
        return this.friendDisplayCount;
    }

    public final int getGiftUnlockCount() {
        return this.giftUnlockCount;
    }

    public final int getId() {
        return this.id;
    }

    public final long getUnlockStartTime() {
        return this.unlockStartTime;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.friendDisplayCount)) * 31) + Integer.hashCode(this.giftUnlockCount)) * 31) + Integer.hashCode(this.daysValidity)) * 31) + Boolean.hashCode(this.isLocked)) * 31) + Boolean.hashCode(this.isClaimed)) * 31) + Long.hashCode(this.unlockStartTime);
    }

    public final boolean isClaimed() {
        return this.isClaimed;
    }

    public final boolean isLocked() {
        return this.isLocked;
    }

    public final void setClaimed(boolean r3) {
        this.isClaimed = r3;
    }

    public final void setDaysValidity(int r3) {
        this.daysValidity = r3;
    }

    public final void setFriendDisplayCount(int r3) {
        this.friendDisplayCount = r3;
    }

    public final void setGiftUnlockCount(int r3) {
        this.giftUnlockCount = r3;
    }

    public final void setId(int r3) {
        this.id = r3;
    }

    public final void setLocked(boolean r3) {
        this.isLocked = r3;
    }

    public final void setUnlockStartTime(long r3) {
        this.unlockStartTime = r3;
    }

    @NotNull
    public final ReferralMetaData toReferralMetaData() {
        return new ReferralMetaData(this.id, this.friendDisplayCount, this.giftUnlockCount, this.daysValidity, this.isLocked, this.isClaimed, this.unlockStartTime, 0, 128, null);
    }

    @NotNull
    public String toString() {
        return "ReferralMetaDataEntity(id=" + this.id + ", friendDisplayCount=" + this.friendDisplayCount + ", giftUnlockCount=" + this.giftUnlockCount + ", daysValidity=" + this.daysValidity + ", isLocked=" + this.isLocked + ", isClaimed=" + this.isClaimed + ", unlockStartTime=" + this.unlockStartTime + ")";
    }

    public ReferralMetaDataEntity(int r3, int r4, int r5, int r6, boolean r7, boolean r8, long r9) {
        this.id = r3;
        this.friendDisplayCount = r4;
        this.giftUnlockCount = r5;
        this.daysValidity = r6;
        this.isLocked = r7;
        this.isClaimed = r8;
        this.unlockStartTime = r9;
    }

    public /* synthetic */ ReferralMetaDataEntity(int r3, int r4, int r5, int r6, boolean r7, boolean r8, long r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r4 = 0;
    L9:
        if ((r10 & 4) == 0) goto L12;
        r5 = 0;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r6 = 0;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r7 = false;
    L18:
        if ((r10 & 32) == 0) goto L21;
        r8 = false;
    L21:
        if ((r10 & 64) == 0) goto L23;
        r9 = 0;
    L23:
        long r12 = r9;
        boolean r13 = r8;
        boolean r14 = r7;
        int r15 = r6;
        int r16 = r5;
        this(r3, r4, r16, r15, r14, r13, r12);
    }
}
