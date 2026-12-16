package com.google.android.material.color;

import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.google.android.material.R;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes4.dex */
public class HarmonizedColorsOptions {

    @AttrRes
    private final int colorAttributeToHarmonizeWith;

    @Nullable
    private final HarmonizedColorAttributes colorAttributes;

    @NonNull
    @ColorRes
    private final int[] colorResourceIds;

    /* JADX INFO: renamed from: com.google.android.material.color.HarmonizedColorsOptions$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {

        @AttrRes
        private int colorAttributeToHarmonizeWith;

        @Nullable
        private HarmonizedColorAttributes colorAttributes;

        @NonNull
        @ColorRes
        private int[] colorResourceIds;

        public Builder() {
            this.colorResourceIds = new int[0];
            this.colorAttributeToHarmonizeWith = R.attr.colorPrimary;
        }

        static /* synthetic */ int[] access$000(Builder r3) {
            return r3.colorResourceIds;
        }

        static /* synthetic */ HarmonizedColorAttributes access$100(Builder r3) {
            return r3.colorAttributes;
        }

        static /* synthetic */ int access$200(Builder r3) {
            return r3.colorAttributeToHarmonizeWith;
        }

        @NonNull
        public HarmonizedColorsOptions build() {
            return new HarmonizedColorsOptions(this, null);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setColorAttributeToHarmonizeWith(@AttrRes int r3) {
            this.colorAttributeToHarmonizeWith = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setColorAttributes(@Nullable HarmonizedColorAttributes r3) {
            this.colorAttributes = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setColorResourceIds(@NonNull @ColorRes int[] r3) {
            this.colorResourceIds = r3;
            return this;
        }
    }

    /* synthetic */ HarmonizedColorsOptions(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    @NonNull
    public static HarmonizedColorsOptions createMaterialDefaults() {
        return new Builder().setColorAttributes(HarmonizedColorAttributes.createMaterialDefaults()).build();
    }

    @AttrRes
    public int getColorAttributeToHarmonizeWith() {
        return this.colorAttributeToHarmonizeWith;
    }

    @Nullable
    public HarmonizedColorAttributes getColorAttributes() {
        return this.colorAttributes;
    }

    @NonNull
    @ColorRes
    public int[] getColorResourceIds() {
        return this.colorResourceIds;
    }

    @StyleRes
    int getThemeOverlayResourceId(@StyleRes int r3) {
        HarmonizedColorAttributes r4 = this.colorAttributes;
        if (r4 != null) goto L5;
        return r3;
    L5:
        if (r4.getThemeOverlay() != 0) goto L7;
        return r3;
    L7:
        return this.colorAttributes.getThemeOverlay();
    }

    private HarmonizedColorsOptions(Builder r3) {
        this.colorResourceIds = Builder.access$000(r3);
        this.colorAttributes = Builder.access$100(r3);
        this.colorAttributeToHarmonizeWith = Builder.access$200(r3);
    }
}
