package com.google.android.play.core.hsdp.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public abstract class InlineInstallsDisplayConfig {

    @Keep
    public static abstract class Builder {
        Builder() {
        }

        abstract InlineInstallsDisplayConfig autoBuild();

        @NonNull
        public InlineInstallsDisplayConfig build() {
            InlineInstallsDisplayConfig r3 = autoBuild();
            if (r3.bottomSheet() != null) goto L5;
        L9:
            return r3;
        L5:
            if (r3.engagementPanel() == null) goto L9;
            throw new IllegalArgumentException("InlineInstallsDisplayConfig cannot configure both bottomSheet and engagementPanel.");
        }

        @NonNull
        public abstract Builder setBottomSheet(@Nullable BottomSheetDisplayConfig r3);

        @NonNull
        public abstract Builder setEngagementPanel(@Nullable EngagementPanelDisplayConfig r3);
    }

    InlineInstallsDisplayConfig() {
    }

    @NonNull
    public static Builder builder() {
        return new zzp();
    }

    @NonNull
    public static InlineInstallsDisplayConfig forBottomSheet(@NonNull BottomSheetDisplayConfig r3) {
        Builder r4 = builder();
        r4.setBottomSheet(r3);
        return r4.build();
    }

    @NonNull
    public static InlineInstallsDisplayConfig forEngagementPanel(@NonNull EngagementPanelDisplayConfig r3) {
        Builder r4 = builder();
        r4.setEngagementPanel(r3);
        return r4.build();
    }

    @Nullable
    public abstract BottomSheetDisplayConfig bottomSheet();

    @Nullable
    public abstract EngagementPanelDisplayConfig engagementPanel();
}
