package com.rareprob.core_pulgin.plugins.reward.domain.model;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.rareprob.core_pulgin.core.base.data.AppData;
import com.rareprob.core_pulgin.plugins.reward.data.local.entity.RewardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B±\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u00107\u001a\u000208J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u000eHÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0012HÆ\u0003J\t\u0010F\u001a\u00020\u0012HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0012HÆ\u0003J³\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0012HÆ\u0001J\u0013\u0010K\u001a\u00020\u00122\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0003J\t\u0010N\u001a\u00020\u000eHÖ\u0001J\t\u0010O\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010%R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\u0013\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010-\"\u0004\b0\u0010/R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u00103R\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001a\"\u0004\b5\u00103R\u001a\u0010\u0016\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010-\"\u0004\b6\u0010/¨\u0006P"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/domain/model/RewardItem;", "Lcom/rareprob/core_pulgin/core/base/data/AppData;", "taskId", "", "title", "", "actionButtonCaption", "ctaBgColor", "rewardCoins", "rewardIcon", "taskIcon", "taskIconBgColor", "launchTargetScreenAction", "sortSequence", "", "durationOrFileCount", "taskType", "taskCompletionStatus", "", "isRewardClaimed", "taskAssignedDate", "taskCompletionTime", "isCoinAnimComplete", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZZJJZ)V", "getTaskId", "()J", "getTitle", "()Ljava/lang/String;", "getActionButtonCaption", "getCtaBgColor", "getRewardCoins", "getRewardIcon", "getTaskIcon", "getTaskIconBgColor", "getLaunchTargetScreenAction", "setLaunchTargetScreenAction", "(Ljava/lang/String;)V", "getSortSequence", "()I", "setSortSequence", "(I)V", "getDurationOrFileCount", "getTaskType", "getTaskCompletionStatus", "()Z", "setTaskCompletionStatus", "(Z)V", "setRewardClaimed", "getTaskAssignedDate", "setTaskAssignedDate", "(J)V", "getTaskCompletionTime", "setTaskCompletionTime", "setCoinAnimComplete", "toEntity", "Lcom/rareprob/core_pulgin/plugins/reward/data/local/entity/RewardEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RewardItem extends AppData {

    @NotNull
    private final String actionButtonCaption;

    @NotNull
    private final String ctaBgColor;
    private final long durationOrFileCount;
    private boolean isCoinAnimComplete;
    private boolean isRewardClaimed;

    @NotNull
    private String launchTargetScreenAction;
    private final long rewardCoins;

    @NotNull
    private final String rewardIcon;
    private int sortSequence;
    private long taskAssignedDate;
    private boolean taskCompletionStatus;
    private long taskCompletionTime;

    @NotNull
    private final String taskIcon;

    @NotNull
    private final String taskIconBgColor;
    private final long taskId;

    @NotNull
    private final String taskType;

    @NotNull
    private final String title;

    public RewardItem() {
        long r3 = 0;
        String r4 = null;
        String r5 = null;
        String r6 = null;
        long r7 = 0;
        String r8 = null;
        String r9 = null;
        String r10 = null;
        String r11 = null;
        int r12 = 0;
        long r13 = 0;
        String r15 = null;
        boolean r16 = false;
        boolean r17 = false;
        long r18 = 0;
        long r20 = 0;
        boolean r22 = false;
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r20, r22, 131071, null);
    }

    public static /* synthetic */ RewardItem copy$default(RewardItem r19, long r20, String r22, String r23, String r24, long r25, String r27, String r28, String r29, String r30, int r31, long r32, String r34, boolean r35, boolean r36, long r37, long r39, boolean r41, int r42, Object r43) {
        if ((r42 & 1) == 0) goto L5;
        long r3 = r19.taskId;
    L7:
        if ((r42 & 2) == 0) goto L9;
        String r4 = r19.title;
    L11:
        if ((r42 & 4) == 0) goto L13;
        String r5 = r19.actionButtonCaption;
    L15:
        if ((r42 & 8) == 0) goto L17;
        String r6 = r19.ctaBgColor;
    L19:
        if ((r42 & 16) == 0) goto L21;
        long r7 = r19.rewardCoins;
    L23:
        if ((r42 & 32) == 0) goto L25;
        String r9 = r19.rewardIcon;
    L27:
        if ((r42 & 64) == 0) goto L29;
        String r10 = r19.taskIcon;
    L31:
        if ((r42 & 128) == 0) goto L33;
        String r11 = r19.taskIconBgColor;
    L35:
        if ((r42 & 256) == 0) goto L37;
        String r12 = r19.launchTargetScreenAction;
    L39:
        if ((r42 & 512) == 0) goto L41;
        int r13 = r19.sortSequence;
    L43:
        if ((r42 & 1024) == 0) goto L45;
        long r14 = r19.durationOrFileCount;
    L46:
        long r16 = r3;
        if ((r42 & 2048) == 0) goto L49;
        String r8 = r19.taskType;
    L51:
        if ((r42 & 4096) == 0) goto L53;
        boolean r15 = r19.taskCompletionStatus;
    L54:
        String r21 = r8;
        if ((r42 & 8192) == 0) goto L57;
        boolean r17 = r19.isRewardClaimed;
    L58:
        boolean r26 = r17;
        if ((r42 & 16384) == 0) goto L61;
        long r18 = r19.taskAssignedDate;
    L62:
        long r210 = r18;
        if ((r42 & 32768) == 0) goto L65;
        long r33 = r19.taskCompletionTime;
    L67:
        if ((r42 & 65536) == 0) goto L70;
        long r211 = r33;
        long r40 = r211;
        boolean r44 = r19.isCoinAnimComplete;
    L72:
        return r19.copy(r16, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r21, r15, r26, r210, r40, r44);
    L70:
        r44 = r41;
        r40 = r33;
        goto L72
    L65:
        r33 = r39;
        goto L67
    L61:
        r18 = r37;
        goto L62
    L57:
        r17 = r36;
        goto L58
    L53:
        r15 = r35;
        goto L54
    L49:
        r8 = r34;
        goto L51
    L45:
        r14 = r32;
        goto L46
    L41:
        r13 = r31;
        goto L43
    L37:
        r12 = r30;
        goto L39
    L33:
        r11 = r29;
        goto L35
    L29:
        r10 = r28;
        goto L31
    L25:
        r9 = r27;
        goto L27
    L21:
        r7 = r25;
        goto L23
    L17:
        r6 = r24;
        goto L19
    L13:
        r5 = r23;
        goto L15
    L9:
        r4 = r22;
        goto L11
    L5:
        r3 = r20;
        goto L7
    }

    public final long component1() {
        return this.taskId;
    }

    public final int component10() {
        return this.sortSequence;
    }

    public final long component11() {
        return this.durationOrFileCount;
    }

    @NotNull
    public final String component12() {
        return this.taskType;
    }

    public final boolean component13() {
        return this.taskCompletionStatus;
    }

    public final boolean component14() {
        return this.isRewardClaimed;
    }

    public final long component15() {
        return this.taskAssignedDate;
    }

    public final long component16() {
        return this.taskCompletionTime;
    }

    public final boolean component17() {
        return this.isCoinAnimComplete;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.actionButtonCaption;
    }

    @NotNull
    public final String component4() {
        return this.ctaBgColor;
    }

    public final long component5() {
        return this.rewardCoins;
    }

    @NotNull
    public final String component6() {
        return this.rewardIcon;
    }

    @NotNull
    public final String component7() {
        return this.taskIcon;
    }

    @NotNull
    public final String component8() {
        return this.taskIconBgColor;
    }

    @NotNull
    public final String component9() {
        return this.launchTargetScreenAction;
    }

    @NotNull
    public final RewardItem copy(long r25, @NotNull String r27, @NotNull String r28, @NotNull String r29, long r30, @NotNull String r32, @NotNull String r33, @NotNull String r34, @NotNull String r35, int r36, long r37, @NotNull String r39, boolean r40, boolean r41, long r42, long r44, boolean r46) {
        Intrinsics.h(r27, "title");
        Intrinsics.h(r28, "actionButtonCaption");
        Intrinsics.h(r29, "ctaBgColor");
        Intrinsics.h(r32, "rewardIcon");
        Intrinsics.h(r33, "taskIcon");
        Intrinsics.h(r34, "taskIconBgColor");
        Intrinsics.h(r35, "launchTargetScreenAction");
        Intrinsics.h(r39, "taskType");
        return new RewardItem(r25, r27, r28, r29, r30, r32, r33, r34, r35, r36, r37, r39, r40, r41, r42, r44, r46);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof RewardItem) == true) goto L8;
        return false;
    L8:
        RewardItem r9 = (RewardItem) r8;
        if (this.taskId == r9.taskId) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.title, r9.title) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.actionButtonCaption, r9.actionButtonCaption) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.ctaBgColor, r9.ctaBgColor) == true) goto L21;
        return false;
    L21:
        if (this.rewardCoins == r9.rewardCoins) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.rewardIcon, r9.rewardIcon) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.taskIcon, r9.taskIcon) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.taskIconBgColor, r9.taskIconBgColor) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.launchTargetScreenAction, r9.launchTargetScreenAction) == true) goto L36;
        return false;
    L36:
        if (this.sortSequence == r9.sortSequence) goto L39;
        return false;
    L39:
        if (this.durationOrFileCount == r9.durationOrFileCount) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.taskType, r9.taskType) == true) goto L45;
        return false;
    L45:
        if (this.taskCompletionStatus == r9.taskCompletionStatus) goto L48;
        return false;
    L48:
        if (this.isRewardClaimed == r9.isRewardClaimed) goto L51;
        return false;
    L51:
        if (this.taskAssignedDate == r9.taskAssignedDate) goto L54;
        return false;
    L54:
        if (this.taskCompletionTime == r9.taskCompletionTime) goto L57;
        return false;
    L57:
        if (this.isCoinAnimComplete == r9.isCoinAnimComplete) goto L59;
        return false;
    L59:
        return true;
    }

    @NotNull
    public final String getActionButtonCaption() {
        return this.actionButtonCaption;
    }

    @NotNull
    public final String getCtaBgColor() {
        return this.ctaBgColor;
    }

    public final long getDurationOrFileCount() {
        return this.durationOrFileCount;
    }

    @NotNull
    public final String getLaunchTargetScreenAction() {
        return this.launchTargetScreenAction;
    }

    public final long getRewardCoins() {
        return this.rewardCoins;
    }

    @NotNull
    public final String getRewardIcon() {
        return this.rewardIcon;
    }

    public final int getSortSequence() {
        return this.sortSequence;
    }

    public final long getTaskAssignedDate() {
        return this.taskAssignedDate;
    }

    public final boolean getTaskCompletionStatus() {
        return this.taskCompletionStatus;
    }

    public final long getTaskCompletionTime() {
        return this.taskCompletionTime;
    }

    @NotNull
    public final String getTaskIcon() {
        return this.taskIcon;
    }

    @NotNull
    public final String getTaskIconBgColor() {
        return this.taskIconBgColor;
    }

    public final long getTaskId() {
        return this.taskId;
    }

    @NotNull
    public final String getTaskType() {
        return this.taskType;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((Long.hashCode(this.taskId) * 31) + this.title.hashCode()) * 31) + this.actionButtonCaption.hashCode()) * 31) + this.ctaBgColor.hashCode()) * 31) + Long.hashCode(this.rewardCoins)) * 31) + this.rewardIcon.hashCode()) * 31) + this.taskIcon.hashCode()) * 31) + this.taskIconBgColor.hashCode()) * 31) + this.launchTargetScreenAction.hashCode()) * 31) + Integer.hashCode(this.sortSequence)) * 31) + Long.hashCode(this.durationOrFileCount)) * 31) + this.taskType.hashCode()) * 31) + Boolean.hashCode(this.taskCompletionStatus)) * 31) + Boolean.hashCode(this.isRewardClaimed)) * 31) + Long.hashCode(this.taskAssignedDate)) * 31) + Long.hashCode(this.taskCompletionTime)) * 31) + Boolean.hashCode(this.isCoinAnimComplete);
    }

    public final boolean isCoinAnimComplete() {
        return this.isCoinAnimComplete;
    }

    public final boolean isRewardClaimed() {
        return this.isRewardClaimed;
    }

    public final void setCoinAnimComplete(boolean r3) {
        this.isCoinAnimComplete = r3;
    }

    public final void setLaunchTargetScreenAction(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.launchTargetScreenAction = r3;
    }

    public final void setRewardClaimed(boolean r3) {
        this.isRewardClaimed = r3;
    }

    public final void setSortSequence(int r3) {
        this.sortSequence = r3;
    }

    public final void setTaskAssignedDate(long r3) {
        this.taskAssignedDate = r3;
    }

    public final void setTaskCompletionStatus(boolean r3) {
        this.taskCompletionStatus = r3;
    }

    public final void setTaskCompletionTime(long r3) {
        this.taskCompletionTime = r3;
    }

    @NotNull
    public final RewardEntity toEntity() {
        long r3 = this.taskId;
        String r4 = this.title;
        String r5 = this.actionButtonCaption;
        String r6 = this.ctaBgColor;
        long r7 = this.rewardCoins;
        String r9 = this.rewardIcon;
        String r10 = this.taskIcon;
        String r11 = this.taskIconBgColor;
        String r12 = this.launchTargetScreenAction;
        int r13 = this.sortSequence;
        long r14 = this.durationOrFileCount;
        String r8 = this.taskType;
        boolean r15 = this.taskCompletionStatus;
        return new RewardEntity(r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, this.isRewardClaimed, r8, 0, r15, r14, this.taskAssignedDate, 0, this.taskCompletionTime, this.isCoinAnimComplete, 139264, null);
    }

    @NotNull
    public String toString() {
        return "RewardItem(taskId=" + this.taskId + ", title=" + this.title + ", actionButtonCaption=" + this.actionButtonCaption + ", ctaBgColor=" + this.ctaBgColor + ", rewardCoins=" + this.rewardCoins + ", rewardIcon=" + this.rewardIcon + ", taskIcon=" + this.taskIcon + ", taskIconBgColor=" + this.taskIconBgColor + ", launchTargetScreenAction=" + this.launchTargetScreenAction + ", sortSequence=" + this.sortSequence + ", durationOrFileCount=" + this.durationOrFileCount + ", taskType=" + this.taskType + ", taskCompletionStatus=" + this.taskCompletionStatus + ", isRewardClaimed=" + this.isRewardClaimed + ", taskAssignedDate=" + this.taskAssignedDate + ", taskCompletionTime=" + this.taskCompletionTime + ", isCoinAnimComplete=" + this.isCoinAnimComplete + ")";
    }

    public /* synthetic */ RewardItem(long r22, String r24, String r25, String r26, long r27, String r29, String r30, String r31, String r32, int r33, long r34, String r36, boolean r37, boolean r38, long r39, long r41, boolean r43, int r44, DefaultConstructorMarker r45) {
        if ((r44 & 1) == 0) goto L5;
        long r4 = 0;
    L6:
        String r6 = "";
        if ((r44 & 2) == 0) goto L9;
        String r3 = "";
    L11:
        if ((r44 & 4) == 0) goto L13;
        String r7 = "";
    L15:
        if ((r44 & 8) == 0) goto L17;
        String r8 = "";
    L19:
        if ((r44 & 16) == 0) goto L21;
        long r9 = 0;
    L23:
        if ((r44 & 32) == 0) goto L25;
        String r11 = "";
    L27:
        if ((r44 & 64) == 0) goto L29;
        String r12 = "";
    L31:
        if ((r44 & 128) == 0) goto L33;
        String r13 = "";
    L35:
        if ((r44 & 256) == 0) goto L37;
        String r14 = "";
    L39:
        if ((r44 & 512) == 0) goto L41;
        int r15 = 0;
    L43:
        if ((r44 & 1024) == 0) goto L45;
        long r5 = 0;
    L46:
        String r23 = r3;
        if ((r44 & 2048) != 0) goto L51;
        r6 = r36;
    L51:
        if ((r44 & 4096) == 0) goto L53;
        boolean r10 = false;
    L54:
        boolean r28 = r10;
        if ((r44 & 8192) == 0) goto L57;
        boolean r16 = false;
    L58:
        boolean r210 = r16;
        if ((r44 & 16384) == 0) goto L61;
        long r19 = 0;
    L63:
        if ((32768 & r44) == 0) goto L65;
        long r17 = 0;
    L67:
        if ((r44 & 65536) == 0) goto L70;
        boolean r46 = false;
    L71:
        this(r4, r23, r7, r8, r9, r11, r12, r13, r14, r15, r5, r6, r28, r210, r19, r17, r46);
        return;
    L70:
        r46 = r43;
        goto L71
    L65:
        r17 = r41;
        goto L67
    L61:
        r19 = r39;
        goto L63
    L57:
        r16 = r38;
        goto L58
    L53:
        r10 = r37;
        goto L54
    L45:
        r5 = r34;
        goto L46
    L41:
        r15 = r33;
        goto L43
    L37:
        r14 = r32;
        goto L39
    L33:
        r13 = r31;
        goto L35
    L29:
        r12 = r30;
        goto L31
    L25:
        r11 = r29;
        goto L27
    L21:
        r9 = r27;
        goto L23
    L17:
        r8 = r26;
        goto L19
    L13:
        r7 = r25;
        goto L15
    L9:
        r3 = r24;
        goto L11
    L5:
        r4 = r22;
        goto L6
    }

    public RewardItem(long r9, @NotNull String r11, @NotNull String r12, @NotNull String r13, long r14, @NotNull String r16, @NotNull String r17, @NotNull String r18, @NotNull String r19, int r20, long r21, @NotNull String r23, boolean r24, boolean r25, long r26, long r28, boolean r30) {
        Intrinsics.h(r11, "title");
        Intrinsics.h(r12, "actionButtonCaption");
        Intrinsics.h(r13, "ctaBgColor");
        Intrinsics.h(r16, "rewardIcon");
        Intrinsics.h(r17, "taskIcon");
        Intrinsics.h(r18, "taskIconBgColor");
        Intrinsics.h(r19, "launchTargetScreenAction");
        Intrinsics.h(r23, "taskType");
        super(0, 1, null);
        this.taskId = r9;
        this.title = r11;
        this.actionButtonCaption = r12;
        this.ctaBgColor = r13;
        this.rewardCoins = r14;
        this.rewardIcon = r16;
        this.taskIcon = r17;
        this.taskIconBgColor = r18;
        this.launchTargetScreenAction = r19;
        this.sortSequence = r20;
        this.durationOrFileCount = r21;
        this.taskType = r23;
        this.taskCompletionStatus = r24;
        this.isRewardClaimed = r25;
        this.taskAssignedDate = r26;
        this.taskCompletionTime = r28;
        this.isCoinAnimComplete = r30;
    }
}
