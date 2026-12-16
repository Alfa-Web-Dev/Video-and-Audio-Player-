package com.facebook.ads.internal.api;

import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import com.facebook.ads.AdClosedListener;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@UiThread
public interface AdOptionsViewApi extends AdComponentViewApiProvider {
    void setIconColor(int r3);

    void setIconSizeDp(int r3);

    void setOnAdClosedListener(AdClosedListener r3);

    void setSingleIcon(boolean r3);
}
