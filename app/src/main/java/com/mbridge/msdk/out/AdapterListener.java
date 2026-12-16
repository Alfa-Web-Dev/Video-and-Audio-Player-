package com.mbridge.msdk.out;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface AdapterListener {
    void onAdClicked(Campaign r3);

    void onAdLoaded(List<Campaign> r3);

    void onError(String r3);

    void onFrameAdLoaded(List<Frame> r3);
}
