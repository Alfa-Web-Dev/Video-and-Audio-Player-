package com.mbridge.msdk.dycreator.binding.response;

import com.mbridge.msdk.dycreator.binding.response.base.BaseRespData;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.viewdata.base.a;

/* JADX INFO: loaded from: classes5.dex */
public class SplashResData extends BaseRespData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f53188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EAction f53189b;

    public SplashResData() {
    }

    public a getBaseViewData() {
        return this.f53188a;
    }

    public EAction geteAction() {
        return this.f53189b;
    }

    public void setBaseViewData(a r3) {
        this.f53188a = r3;
    }

    public void seteAction(EAction r3) {
        this.f53189b = r3;
    }
}
