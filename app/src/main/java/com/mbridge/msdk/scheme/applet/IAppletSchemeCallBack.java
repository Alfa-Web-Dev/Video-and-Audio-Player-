package com.mbridge.msdk.scheme.applet;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
interface IAppletSchemeCallBack extends Serializable {
    void onAppletSchemeRequestFailed(int r3, String r4, String r5);

    void onAppletSchemeRequestStart();

    void onAppletSchemeRequestSuccess(String r3);

    void onNetworkError(int r3, String r4, String r5);
}
