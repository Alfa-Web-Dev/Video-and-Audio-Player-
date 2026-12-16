package com.facebook.ads.internal.api;

import android.content.Context;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public interface AdSettingsApi {
    boolean isTestMode(Context r3);

    void turnOnDebugger();
}
