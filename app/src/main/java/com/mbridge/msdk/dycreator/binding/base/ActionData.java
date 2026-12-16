package com.mbridge.msdk.dycreator.binding.base;

import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.viewdata.base.a;

/* JADX INFO: loaded from: classes5.dex */
public class ActionData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f53185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EAction f53186b;

    public ActionData() {
    }

    public a getBaseViewData() {
        return this.f53185a;
    }

    public EAction geteAction() {
        return this.f53186b;
    }

    public void setBaseViewData(a r3) {
        this.f53185a = r3;
    }

    public void seteAction(EAction r3) {
        this.f53186b = r3;
    }
}
