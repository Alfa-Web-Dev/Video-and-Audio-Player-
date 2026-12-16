package androidx.browser.auth;

import android.os.Bundle;
import androidx.annotation.ColorInt;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public final class AuthTabColorSchemeParams {

    @ColorInt
    private final Integer mNavigationBarColor;

    @ColorInt
    private final Integer mNavigationBarDividerColor;

    @ColorInt
    private final Integer mToolbarColor;

    /* JADX INFO: renamed from: androidx.browser.auth.AuthTabColorSchemeParams$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {

        @ColorInt
        private Integer mNavigationBarColor;

        @ColorInt
        private Integer mNavigationBarDividerColor;

        @ColorInt
        private Integer mToolbarColor;

        public Builder() {
        }

        public AuthTabColorSchemeParams build() {
            return new AuthTabColorSchemeParams(this.mToolbarColor, this.mNavigationBarColor, this.mNavigationBarDividerColor, null);
        }

        public Builder setNavigationBarColor(@ColorInt int r3) {
            this.mNavigationBarColor = Integer.valueOf(r3 | ViewCompat.MEASURED_STATE_MASK);
            return this;
        }

        public Builder setNavigationBarDividerColor(@ColorInt int r3) {
            this.mNavigationBarDividerColor = Integer.valueOf(r3);
            return this;
        }

        public Builder setToolbarColor(@ColorInt int r3) {
            this.mToolbarColor = Integer.valueOf(r3 | ViewCompat.MEASURED_STATE_MASK);
            return this;
        }
    }

    /* synthetic */ AuthTabColorSchemeParams(Integer r3, Integer r4, Integer r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    static AuthTabColorSchemeParams fromBundle(Bundle r4) {
        if (r4 != null) goto L5;
        r4 = new Bundle(0);
    L5:
        return new AuthTabColorSchemeParams((Integer) r4.get(CustomTabsIntent.EXTRA_TOOLBAR_COLOR), (Integer) r4.get(CustomTabsIntent.EXTRA_NAVIGATION_BAR_COLOR), (Integer) r4.get(CustomTabsIntent.EXTRA_NAVIGATION_BAR_DIVIDER_COLOR));
    }

    @ColorInt
    public Integer getNavigationBarColor() {
        return this.mNavigationBarColor;
    }

    @ColorInt
    public Integer getNavigationBarDividerColor() {
        return this.mNavigationBarDividerColor;
    }

    @ColorInt
    public Integer getToolbarColor() {
        return this.mToolbarColor;
    }

    Bundle toBundle() {
        Bundle r3 = new Bundle();
        Integer r4 = this.mToolbarColor;
        if (r4 == null) goto L5;
        r3.putInt(CustomTabsIntent.EXTRA_TOOLBAR_COLOR, r4.intValue());
    L5:
        Integer r5 = this.mNavigationBarColor;
        if (r5 == null) goto L8;
        r3.putInt(CustomTabsIntent.EXTRA_NAVIGATION_BAR_COLOR, r5.intValue());
    L8:
        Integer r6 = this.mNavigationBarDividerColor;
        if (r6 == null) goto L11;
        r3.putInt(CustomTabsIntent.EXTRA_NAVIGATION_BAR_DIVIDER_COLOR, r6.intValue());
    L11:
        return r3;
    }

    AuthTabColorSchemeParams withDefaults(AuthTabColorSchemeParams r5) {
        Integer r3 = this.mToolbarColor;
        if (r3 != null) goto L5;
        r3 = r5.mToolbarColor;
    L5:
        Integer r4 = this.mNavigationBarColor;
        if (r4 != null) goto L8;
        r4 = r5.mNavigationBarColor;
    L8:
        Integer r6 = this.mNavigationBarDividerColor;
        if (r6 != null) goto L12;
        r6 = r5.mNavigationBarDividerColor;
    L12:
        return new AuthTabColorSchemeParams(r3, r4, r6);
    }

    private AuthTabColorSchemeParams(@ColorInt Integer r3, @ColorInt Integer r4, @ColorInt Integer r5) {
        this.mToolbarColor = r3;
        this.mNavigationBarColor = r4;
        this.mNavigationBarDividerColor = r5;
    }
}
