package com.mbridge.msdk.out.strategy;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public interface IBaseVideoAdStrategy {
    void clearVideoCache();

    String getCreativeIdWithUnitId();

    String getRequestId();

    void loadFormSelfFilling();

    void playVideoMute(int r3);

    void setAlertDialogText(String r3, String r4, String r5, String r6);

    void setExtraInfo(JSONObject r3);

    void setRewardPlus(boolean r3);
}
