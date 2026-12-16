package com.facebook.ads.internal.api;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@UiThread
public interface AdComponentView {
    void addView(View r3);

    void addView(View r3, int r4);

    void addView(View r3, int r4, int r5);

    void addView(View r3, int r4, ViewGroup.LayoutParams r5);

    void addView(View r3, ViewGroup.LayoutParams r4);

    void onWindowFocusChanged(boolean r3);

    void setLayoutParams(ViewGroup.LayoutParams r3);
}
