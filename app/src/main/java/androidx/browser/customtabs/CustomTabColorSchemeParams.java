package androidx.browser.customtabs;

import android.os.Bundle;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public final class CustomTabColorSchemeParams {

    @ColorInt
    public final Integer navigationBarColor;

    @ColorInt
    public final Integer navigationBarDividerColor;

    @ColorInt
    public final Integer secondaryToolbarColor;

    @ColorInt
    public final Integer toolbarColor;

    public static final class Builder {

        @ColorInt
        private Integer mNavigationBarColor;

        @ColorInt
        private Integer mNavigationBarDividerColor;

        @ColorInt
        private Integer mSecondaryToolbarColor;

        @ColorInt
        private Integer mToolbarColor;

        public Builder() {
        }

        public CustomTabColorSchemeParams build() {
            return new CustomTabColorSchemeParams(this.mToolbarColor, this.mSecondaryToolbarColor, this.mNavigationBarColor, this.mNavigationBarDividerColor);
        }

        public Builder setNavigationBarColor(@ColorInt int r3) {
            this.mNavigationBarColor = Integer.valueOf(r3 | ViewCompat.MEASURED_STATE_MASK);
            return this;
        }

        public Builder setNavigationBarDividerColor(@ColorInt int r3) {
            this.mNavigationBarDividerColor = Integer.valueOf(r3);
            return this;
        }

        public Builder setSecondaryToolbarColor(@ColorInt int r3) {
            this.mSecondaryToolbarColor = Integer.valueOf(r3);
            return this;
        }

        public Builder setToolbarColor(@ColorInt int r3) {
            this.mToolbarColor = Integer.valueOf(r3 | ViewCompat.MEASURED_STATE_MASK);
            return this;
        }
    }

    CustomTabColorSchemeParams(@ColorInt Integer r3, @ColorInt Integer r4, @ColorInt Integer r5, @ColorInt Integer r6) {
        this.toolbarColor = r3;
        this.secondaryToolbarColor = r4;
        this.navigationBarColor = r5;
        this.navigationBarDividerColor = r6;
    }

    static CustomTabColorSchemeParams fromBundle(Bundle r5) {
        if (r5 != null) goto L5;
        r5 = new Bundle(0);
    L5:
        return new CustomTabColorSchemeParams((Integer) r5.get(CustomTabsIntent.EXTRA_TOOLBAR_COLOR), (Integer) r5.get(CustomTabsIntent.EXTRA_SECONDARY_TOOLBAR_COLOR), (Integer) r5.get(CustomTabsIntent.EXTRA_NAVIGATION_BAR_COLOR), (Integer) r5.get(CustomTabsIntent.EXTRA_NAVIGATION_BAR_DIVIDER_COLOR));
    }

    Bundle toBundle() {
        Bundle r3 = new Bundle();
        Integer r4 = this.toolbarColor;
        if (r4 == null) goto L5;
        r3.putInt(CustomTabsIntent.EXTRA_TOOLBAR_COLOR, r4.intValue());
    L5:
        Integer r5 = this.secondaryToolbarColor;
        if (r5 == null) goto L8;
        r3.putInt(CustomTabsIntent.EXTRA_SECONDARY_TOOLBAR_COLOR, r5.intValue());
    L8:
        Integer r6 = this.navigationBarColor;
        if (r6 == null) goto L11;
        r3.putInt(CustomTabsIntent.EXTRA_NAVIGATION_BAR_COLOR, r6.intValue());
    L11:
        Integer r7 = this.navigationBarDividerColor;
        if (r7 == null) goto L14;
        r3.putInt(CustomTabsIntent.EXTRA_NAVIGATION_BAR_DIVIDER_COLOR, r7.intValue());
    L14:
        return r3;
    }

    CustomTabColorSchemeParams withDefaults(CustomTabColorSchemeParams r6) {
        Integer r3 = this.toolbarColor;
        if (r3 != null) goto L5;
        r3 = r6.toolbarColor;
    L5:
        Integer r4 = this.secondaryToolbarColor;
        if (r4 != null) goto L8;
        r4 = r6.secondaryToolbarColor;
    L8:
        Integer r5 = this.navigationBarColor;
        if (r5 != null) goto L11;
        r5 = r6.navigationBarColor;
    L11:
        Integer r7 = this.navigationBarDividerColor;
        if (r7 != null) goto L15;
        r7 = r6.navigationBarDividerColor;
    L15:
        return new CustomTabColorSchemeParams(r3, r4, r5, r7);
    }
}
