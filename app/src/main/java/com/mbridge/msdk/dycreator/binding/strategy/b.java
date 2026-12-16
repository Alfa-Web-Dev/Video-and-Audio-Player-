package com.mbridge.msdk.dycreator.binding.strategy;

import android.view.View;
import com.mbridge.msdk.dycreator.binding.base.BaseStrategy;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.action.EAction;

/* JADX INFO: loaded from: classes5.dex */
public class b<T extends View, K> implements BaseStrategy {
    public b() {
    }

    @Override // com.mbridge.msdk.dycreator.binding.base.BaseStrategy
    public void bindClickData(View r3, com.mbridge.msdk.dycreator.viewdata.base.a r4) {
        SplashResData r5 = new SplashResData();
        r5.setBaseViewData(r4);
        r5.seteAction(EAction.DOWNLOAD);
        EventBus.getDefault().post(r5);
    }
}
