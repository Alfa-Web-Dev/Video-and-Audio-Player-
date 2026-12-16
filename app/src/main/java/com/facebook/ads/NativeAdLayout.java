package com.facebook.ads;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.AdComponentFrameLayout;
import com.facebook.ads.internal.api.NativeAdLayoutApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class NativeAdLayout extends AdComponentFrameLayout {
    private NativeAdLayoutApi mNativeAdLayoutApi;

    public NativeAdLayout(Context r3) {
        super(r3);
        initializeSelf(r3);
    }

    private void initializeSelf(Context r3) {
        NativeAdLayoutApi r4 = DynamicLoaderFactory.makeLoader(r3).createNativeAdLayoutApi();
        this.mNativeAdLayoutApi = r4;
        attachAdComponentViewApi(r4);
        this.mNativeAdLayoutApi.initialize(this);
    }

    public NativeAdLayoutApi getNativeAdLayoutApi() {
        return this.mNativeAdLayoutApi;
    }

    public void setMaxWidth(int r3) {
        this.mNativeAdLayoutApi.setMaxWidth(r3);
    }

    public void setMinWidth(int r3) {
        this.mNativeAdLayoutApi.setMinWidth(r3);
    }

    public NativeAdLayout(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        initializeSelf(r3);
    }

    public NativeAdLayout(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        initializeSelf(r3);
    }

    public NativeAdLayout(Context r3, NativeAdLayoutApi r4) {
        super(r3);
        this.mNativeAdLayoutApi = r4;
        attachAdComponentViewApi(r4);
        this.mNativeAdLayoutApi.initialize(this);
    }
}
