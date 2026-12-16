package com.mbridge.msdk.dycreator.viewmodel;

import com.mbridge.msdk.dycreator.viewobserver.c;
import com.mbridge.msdk.dycreator.viewobserver.d;
import com.mbridge.msdk.dycreator.viewobserver.f;
import com.mbridge.msdk.dycreator.viewobserver.h;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;

/* JADX INFO: loaded from: classes5.dex */
public interface BaseViewModel {
    void setClickSubject(c r3);

    void setConcreteSubject(d r3);

    void setDynamicViewBackListener(DynamicViewBackListener r3);

    void setEffectSubject(f r3);

    void setModelDataAndBind();

    void setReportSubject(h r3);
}
