package com.rareprob.core_pulgin.plugins.referral.domain.model;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.rareprob.core_pulgin.core.base.data.AppData;
import com.rareprob.core_pulgin.plugins.referral.data.local.entity.ReferralMetaDataEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001d\u001a\u00020\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003JY\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0016R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\f\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0014¨\u0006."}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/domain/model/ReferralMetaData;", "Lcom/rareprob/core_pulgin/core/base/data/AppData;", "position", "", "friendDisplayCount", "giftUnlockCount", "daysValidity", "isLocked", "", "isClaimed", "unlockStartTime", "", "viewType", "<init>", "(IIIIZZJI)V", "getPosition", "()I", "getFriendDisplayCount", "getGiftUnlockCount", "setGiftUnlockCount", "(I)V", "getDaysValidity", "()Z", "setClaimed", "(Z)V", "getUnlockStartTime", "()J", "getViewType", "setViewType", "toReferralMetaDataEntity", "Lcom/rareprob/core_pulgin/plugins/referral/data/local/entity/ReferralMetaDataEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReferralMetaData extends AppData {
    private final int daysValidity;
    private final int friendDisplayCount;
    private int giftUnlockCount;
    private boolean isClaimed;
    private final boolean isLocked;
    private final int position;
    private final long unlockStartTime;
    private int viewType;

    public ReferralMetaData() {
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        boolean r7 = false;
        boolean r8 = false;
        long r9 = 0;
        int r10 = 0;
        this(r3, r4, r5, r6, r7, r8, r9, r10, 255, null);
    }

    public static /* synthetic */ ReferralMetaData copy$default(ReferralMetaData r3, int r4, int r5, int r6, int r7, boolean r8, boolean r9, long r10, int r11, int r12, Object r13) {
        if ((r12 & 1) == 0) goto L6;
        r4 = r3.position;
    L6:
        if ((r12 & 2) == 0) goto L9;
        r5 = r3.friendDisplayCount;
    L9:
        if ((r12 & 4) == 0) goto L12;
        r6 = r3.giftUnlockCount;
    L12:
        if ((r12 & 8) == 0) goto L15;
        r7 = r3.daysValidity;
    L15:
        if ((r12 & 16) == 0) goto L18;
        r8 = r3.isLocked;
    L18:
        if ((r12 & 32) == 0) goto L21;
        r9 = r3.isClaimed;
    L21:
        if ((r12 & 64) == 0) goto L24;
        r10 = r3.unlockStartTime;
    L24:
        if ((r12 & 128) == 0) goto L26;
        r11 = r3.viewType;
    L26:
        int r14 = r11;
        long r15 = r10;
        boolean r16 = r8;
        boolean r17 = r9;
        int r18 = r6;
        int r19 = r7;
        return r3.copy(r4, r5, r18, r19, r16, r17, r15, r14);
    }

    public final int component1() {
        return this.position;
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

    public final int component8() {
        return this.viewType;
    }

    @NotNull
    public final ReferralMetaData copy(int r11, int r12, int r13, int r14, boolean r15, boolean r16, long r17, int r19) {
        return new ReferralMetaData(r11, r12, r13, r14, r15, r16, r17, r19);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ReferralMetaData) == true) goto L8;
        return false;
    L8:
        ReferralMetaData r9 = (ReferralMetaData) r8;
        if (this.position == r9.position) goto L12;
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
        if (this.unlockStartTime == r9.unlockStartTime) goto L30;
        return false;
    L30:
        if (this.viewType == r9.viewType) goto L32;
        return false;
    L32:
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

    public final int getPosition() {
        return this.position;
    }

    public final long getUnlockStartTime() {
        return this.unlockStartTime;
    }

    @Override // com.rareprob.core_pulgin.core.base.data.AppData
    public int getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.position) * 31) + Integer.hashCode(this.friendDisplayCount)) * 31) + Integer.hashCode(this.giftUnlockCount)) * 31) + Integer.hashCode(this.daysValidity)) * 31) + Boolean.hashCode(this.isLocked)) * 31) + Boolean.hashCode(this.isClaimed)) * 31) + Long.hashCode(this.unlockStartTime)) * 31) + Integer.hashCode(this.viewType);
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

    public final void setGiftUnlockCount(int r3) {
        this.giftUnlockCount = r3;
    }

    @Override // com.rareprob.core_pulgin.core.base.data.AppData
    public void setViewType(int r3) {
        this.viewType = r3;
    }

    @NotNull
    public final ReferralMetaDataEntity toReferralMetaDataEntity() {
        return new ReferralMetaDataEntity(this.position, this.friendDisplayCount, this.giftUnlockCount, this.daysValidity, this.isLocked, this.isClaimed, this.unlockStartTime);
    }

    @NotNull
    public String toString() {
        return "ReferralMetaData(position=" + this.position + ", friendDisplayCount=" + this.friendDisplayCount + ", giftUnlockCount=" + this.giftUnlockCount + ", daysValidity=" + this.daysValidity + ", isLocked=" + this.isLocked + ", isClaimed=" + this.isClaimed + ", unlockStartTime=" + this.unlockStartTime + ", viewType=" + this.viewType + ")";
    }

    public /* synthetic */ ReferralMetaData(int r3, int r4, int r5, int r6, boolean r7, boolean r8, long r9, int r10, int r11, DefaultConstructorMarker r12) {
        if ((r11 & 1) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r11 & 2) == 0) goto L9;
        r4 = 0;
    L9:
        if ((r11 & 4) == 0) goto L12;
        r5 = 0;
    L12:
        if ((r11 & 8) == 0) goto L15;
        r6 = 0;
    L15:
        if ((r11 & 16) == 0) goto L18;
        r7 = false;
    L18:
        if ((r11 & 32) == 0) goto L21;
        r8 = false;
    L21:
        if ((r11 & 64) == 0) goto L24;
        r9 = 0;
    L24:
        if ((r11 & 128) == 0) goto L27;
        int r13 = 0;
    L26:
        long r14 = r9;
        boolean r15 = r8;
        boolean r16 = r7;
        int r17 = r6;
        int r18 = r5;
        this(r3, r4, r18, r17, r16, r15, r14, r13);
        return;
    L27:
        r13 = r10;
        goto L26
    }

    public ReferralMetaData(int r4, int r5, int r6, int r7, boolean r8, boolean r9, long r10, int r12) {
        super(0, 1, null);
        this.position = r4;
        this.friendDisplayCount = r5;
        this.giftUnlockCount = r6;
        this.daysValidity = r7;
        this.isLocked = r8;
        this.isClaimed = r9;
        this.unlockStartTime = r10;
        this.viewType = r12;
    }
}
