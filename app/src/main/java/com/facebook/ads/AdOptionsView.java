package com.facebook.ads;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.AdComponentFrameLayout;
import com.facebook.ads.internal.api.AdOptionsViewApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
@Deprecated
public class AdOptionsView extends AdComponentFrameLayout {
    private final AdOptionsViewApi mAdOptionsViewApi;

    @Keep
    public static final enum Orientation extends Enum<Orientation> {
        private static final /* synthetic */ Orientation[] $VALUES = null;
        public static final Orientation HORIZONTAL = null;
        public static final Orientation VERTICAL = null;

        private static /* synthetic */ Orientation[] $values() {
            return new Orientation[]{HORIZONTAL, VERTICAL};
        }

        static {
            HORIZONTAL = new Orientation("HORIZONTAL", 0);
            VERTICAL = new Orientation("VERTICAL", 1);
            $VALUES = $values();
        }

        private Orientation(String r3, int r4) {
            super(r3, r4);
        }

        public static Orientation valueOf(String r3) {
            return (Orientation) Enum.valueOf(Orientation.class, r3);
        }

        public static Orientation[] values() {
            return (Orientation[]) $VALUES.clone();
        }
    }

    public AdOptionsView(Context r3, NativeAdBase r4, @Nullable NativeAdLayout r5) {
        super(r3);
        AdOptionsViewApi r6 = DynamicLoaderFactory.makeLoader(r3).createAdOptionsView(r3, r4, r5, this);
        this.mAdOptionsViewApi = r6;
        attachAdComponentViewApi(r6);
    }

    public void setIconColor(int r3) {
        this.mAdOptionsViewApi.setIconColor(r3);
    }

    public void setIconSizeDp(int r3) {
        this.mAdOptionsViewApi.setIconSizeDp(r3);
    }

    public void setOnAdClosedListener(AdClosedListener r3) {
        this.mAdOptionsViewApi.setOnAdClosedListener(r3);
    }

    public void setSingleIcon(boolean r3) {
        this.mAdOptionsViewApi.setSingleIcon(r3);
    }

    public AdOptionsView(Context r8, NativeAdBase r9, @Nullable NativeAdLayout r10, Orientation r11, int r12) {
        super(r8);
        AdOptionsViewApi r13 = DynamicLoaderFactory.makeLoader(r8).createAdOptionsView(r8, r9, r10, r11, r12, this);
        this.mAdOptionsViewApi = r13;
        attachAdComponentViewApi(r13);
    }
}
