package com.facebook.ads.internal.api;

import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@UiThread
public interface AdComponentViewParentApi extends AdComponentView {
    void bringChildToFront(View r3);

    void onAttachedToWindow();

    void onDetachedFromWindow();

    void onMeasure(int r3, int r4);

    void onVisibilityChanged(View r3, int r4);

    void setMeasuredDimension(int r3, int r4);
}
