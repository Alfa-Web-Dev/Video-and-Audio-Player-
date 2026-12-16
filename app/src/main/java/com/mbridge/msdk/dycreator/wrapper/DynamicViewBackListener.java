package com.mbridge.msdk.dycreator.wrapper;

import android.view.View;
import com.mbridge.msdk.dycreator.binding.response.base.BaseRespData;
import com.mbridge.msdk.dycreator.error.a;

/* JADX INFO: loaded from: classes5.dex */
public interface DynamicViewBackListener {
    void viewClicked(BaseRespData r3);

    void viewCreateFail(a r3);

    void viewCreatedSuccess(View r3);
}
