package com.google.android.material.color;

import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes4.dex */
public class ColorContrastOptions {

    @StyleRes
    private final int highContrastThemeOverlayResourceId;

    @StyleRes
    private final int mediumContrastThemeOverlayResourceId;

    /* JADX INFO: renamed from: com.google.android.material.color.ColorContrastOptions$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {

        @StyleRes
        private int highContrastThemeOverlayResourceId;

        @StyleRes
        private int mediumContrastThemeOverlayResourceId;

        public Builder() {
        }

        static /* synthetic */ int access$000(Builder r3) {
            return r3.mediumContrastThemeOverlayResourceId;
        }

        static /* synthetic */ int access$100(Builder r3) {
            return r3.highContrastThemeOverlayResourceId;
        }

        @NonNull
        public ColorContrastOptions build() {
            return new ColorContrastOptions(this, null);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setHighContrastThemeOverlay(@StyleRes int r3) {
            this.highContrastThemeOverlayResourceId = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setMediumContrastThemeOverlay(@StyleRes int r3) {
            this.mediumContrastThemeOverlayResourceId = r3;
            return this;
        }
    }

    /* synthetic */ ColorContrastOptions(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    @StyleRes
    public int getHighContrastThemeOverlay() {
        return this.highContrastThemeOverlayResourceId;
    }

    @StyleRes
    public int getMediumContrastThemeOverlay() {
        return this.mediumContrastThemeOverlayResourceId;
    }

    private ColorContrastOptions(Builder r3) {
        this.mediumContrastThemeOverlayResourceId = Builder.access$000(r3);
        this.highContrastThemeOverlayResourceId = Builder.access$100(r3);
    }
}
