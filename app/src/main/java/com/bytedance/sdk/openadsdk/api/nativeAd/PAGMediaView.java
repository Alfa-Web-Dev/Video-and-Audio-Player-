package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
public class PAGMediaView extends FrameLayout {
    protected Integer qam;

    public PAGMediaView(@NonNull Context r3) {
        super(r3);
    }

    public void close() {
    }

    public void setMrcTrackerKey(Integer r3) {
        this.qam = r3;
    }

    public void setVideoAdListener(PAGVideoAdListener r3) {
    }

    public PAGMediaView(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
    }

    public PAGMediaView(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }

    @RequiresApi(api = 21)
    public PAGMediaView(@NonNull Context r3, @Nullable AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
    }
}
