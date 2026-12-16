package com.mbridge.msdk.mbsignalcommon.mraid;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes5.dex */
public interface b {
    void close();

    void expand(String r3, boolean r4);

    CampaignEx getMraidCampaign();

    void open(String r3);

    void unload();

    void useCustomClose(boolean r3);
}
