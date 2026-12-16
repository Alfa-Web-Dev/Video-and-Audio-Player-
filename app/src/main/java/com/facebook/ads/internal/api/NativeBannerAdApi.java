package com.facebook.ads.internal.api;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAdOptionsViewPosition;
import com.facebook.infer.annotation.Nullsafe;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public interface NativeBannerAdApi {
    NativeAdOptionsViewPosition getPreferredAdOptionsViewPosition();

    void registerViewForInteraction(View r3, ImageView r4);

    void registerViewForInteraction(View r3, ImageView r4, @Nullable List<View> r5);

    void registerViewForInteraction(View r3, MediaView r4);

    void registerViewForInteraction(View r3, MediaView r4, @Nullable List<View> r5);

    void setPreferredAdOptionsViewPosition(NativeAdOptionsViewPosition r3);
}
