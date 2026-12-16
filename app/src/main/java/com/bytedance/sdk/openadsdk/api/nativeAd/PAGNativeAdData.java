package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface PAGNativeAdData {

    public static final enum PAGNativeMediaType extends Enum<PAGNativeMediaType> {
        public static final PAGNativeMediaType PAGNativeMediaTypeImage = null;
        public static final PAGNativeMediaType PAGNativeMediaTypeVideo = null;
        private static final /* synthetic */ PAGNativeMediaType[] qam = null;

        static {
            PAGNativeMediaType r3 = new PAGNativeMediaType("PAGNativeMediaTypeImage", 0);
            PAGNativeMediaTypeImage = r3;
            PAGNativeMediaType r4 = new PAGNativeMediaType("PAGNativeMediaTypeVideo", 1);
            PAGNativeMediaTypeVideo = r4;
            qam = new PAGNativeMediaType[]{r3, r4};
        }

        private PAGNativeMediaType(String r3, int r4) {
            super(r3, r4);
        }

        public static PAGNativeMediaType valueOf(String r3) {
            return (PAGNativeMediaType) Enum.valueOf(PAGNativeMediaType.class, r3);
        }

        public static PAGNativeMediaType[] values() {
            return (PAGNativeMediaType[]) qam.clone();
        }
    }

    @Nullable
    View getAdChoicesView();

    View getAdLogoView();

    String getButtonText();

    String getDescription();

    PAGImageItem getIcon();

    PAGNativeMediaType getMediaType();

    PAGMediaView getMediaView();

    String getTitle();
}
