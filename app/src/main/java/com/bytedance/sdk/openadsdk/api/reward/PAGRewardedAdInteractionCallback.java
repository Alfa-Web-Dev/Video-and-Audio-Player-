package com.bytedance.sdk.openadsdk.api.reward;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PAGRewardedAdInteractionCallback {
    public PAGRewardedAdInteractionCallback() {
    }

    public void onAdClicked() {
    }

    public void onAdDismissed() {
    }

    public void onAdShowFailed(@NonNull PAGErrorModel r3) {
    }

    public void onAdShowed() {
    }

    public void onUserEarnedReward(PAGRewardItem r3) {
    }

    public void onUserEarnedRewardFail(@NonNull PAGErrorModel r3) {
    }
}
