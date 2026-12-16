package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import android.content.Context;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.setting.util.b;

/* JADX INFO: loaded from: classes5.dex */
public class WebEnvCheckEntry {
    public WebEnvCheckEntry() {
    }

    public void check(Context r7) {
        new WindVaneWebView(r7).loadDataWithBaseURL(null, "<html><script>" + b.c().d() + "</script></html>", "text/html", "utf-8", null);
    }
}
