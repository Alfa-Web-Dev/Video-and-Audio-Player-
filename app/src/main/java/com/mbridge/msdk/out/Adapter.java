package com.mbridge.msdk.out;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface Adapter {
    boolean init(Object... r3);

    boolean loadAd(AdapterListener r3);

    void registerView(Campaign r3, View r4);

    void registerView(Campaign r3, View r4, List<View> r5);

    void unregisterView(Campaign r3, View r4);

    void unregisterView(Campaign r3, View r4, List<View> r5);
}
