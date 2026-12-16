package com.mbridge.msdk.mbbanner.common.listener;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    void a(CampaignEx r3);

    void a(boolean r3);

    void a(boolean r3, String r4);

    void close();

    void readyStatus(int r3);

    void toggleCloseBtn(int r3);

    void triggerCloseBtn(String r3);
}
