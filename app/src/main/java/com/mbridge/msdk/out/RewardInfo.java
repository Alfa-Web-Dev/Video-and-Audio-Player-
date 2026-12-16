package com.mbridge.msdk.out;

import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class RewardInfo implements Serializable, NoProGuard {
    private boolean isCompleteView;
    private int rewardAlertStatus;
    private String rewardAmount;
    private String rewardName;

    public RewardInfo(boolean r3, int r4) {
        this.isCompleteView = r3;
        this.rewardAlertStatus = r4;
    }

    public int getRewardAlertStatus() {
        return this.rewardAlertStatus;
    }

    public String getRewardAmount() {
        return this.rewardAmount;
    }

    public String getRewardName() {
        return this.rewardName;
    }

    public boolean isCompleteView() {
        return this.isCompleteView;
    }

    public void setCompleteView(boolean r3) {
        this.isCompleteView = r3;
    }

    public void setRewardAlertStatus(int r3) {
        this.rewardAlertStatus = r3;
    }

    public void setRewardAmount(String r3) {
        this.rewardAmount = r3;
    }

    public void setRewardName(String r3) {
        this.rewardName = r3;
    }

    public String toString() {
        return "RewardInfo{isCompleteView=" + this.isCompleteView + ", rewardName='" + this.rewardName + "', rewardAmount='" + this.rewardAmount + "', rewardAlertStatus=" + this.rewardAlertStatus + '}';
    }

    public RewardInfo(boolean r3, String r4, String r5) {
        this.isCompleteView = r3;
        this.rewardName = r4;
        this.rewardAmount = r5;
    }

    public RewardInfo(boolean r3, String r4, String r5, int r6) {
        this.isCompleteView = r3;
        this.rewardName = r4;
        this.rewardAmount = r5;
        this.rewardAlertStatus = r6;
    }
}
