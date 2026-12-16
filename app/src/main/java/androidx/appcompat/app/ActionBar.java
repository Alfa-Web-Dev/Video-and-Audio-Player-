package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionMode;
import androidx.fragment.app.FragmentTransaction;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActionBar {
    public static final int DISPLAY_HOME_AS_UP = 4;
    public static final int DISPLAY_SHOW_CUSTOM = 16;
    public static final int DISPLAY_SHOW_HOME = 2;
    public static final int DISPLAY_SHOW_TITLE = 8;
    public static final int DISPLAY_USE_LOGO = 1;

    @Deprecated
    public static final int NAVIGATION_MODE_LIST = 1;

    @Deprecated
    public static final int NAVIGATION_MODE_STANDARD = 0;

    @Deprecated
    public static final int NAVIGATION_MODE_TABS = 2;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface DisplayOptions {
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int gravity;

        public LayoutParams(@NonNull Context r3, AttributeSet r4) {
            super(r3, r4);
            this.gravity = 0;
            TypedArray r5 = r3.obtainStyledAttributes(r4, R.styleable.ActionBarLayout);
            this.gravity = r5.getInt(R.styleable.ActionBarLayout_android_layout_gravity, 0);
            r5.recycle();
        }

        public LayoutParams(int r3, int r4) {
            super(r3, r4);
            this.gravity = 8388627;
        }

        public LayoutParams(int r3, int r4, int r5) {
            super(r3, r4);
            this.gravity = r5;
        }

        public LayoutParams(int r3) {
            this(-2, -1, r3);
        }

        public LayoutParams(LayoutParams r3) {
            super(r3);
            this.gravity = 0;
            this.gravity = r3.gravity;
        }

        public LayoutParams(ViewGroup.LayoutParams r3) {
            super(r3);
            this.gravity = 0;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface NavigationMode {
    }

    public interface OnMenuVisibilityListener {
        void onMenuVisibilityChanged(boolean r3);
    }

    @Deprecated
    public interface OnNavigationListener {
        boolean onNavigationItemSelected(int r3, long r4);
    }

    @Deprecated
    public static abstract class Tab {
        public static final int INVALID_POSITION = -1;

        public Tab() {
        }

        public abstract CharSequence getContentDescription();

        public abstract View getCustomView();

        public abstract Drawable getIcon();

        public abstract int getPosition();

        public abstract Object getTag();

        public abstract CharSequence getText();

        public abstract void select();

        public abstract Tab setContentDescription(@StringRes int r3);

        public abstract Tab setContentDescription(CharSequence r3);

        public abstract Tab setCustomView(int r3);

        public abstract Tab setCustomView(View r3);

        public abstract Tab setIcon(@DrawableRes int r3);

        public abstract Tab setIcon(Drawable r3);

        public abstract Tab setTabListener(TabListener r3);

        public abstract Tab setTag(Object r3);

        public abstract Tab setText(int r3);

        public abstract Tab setText(CharSequence r3);
    }

    @Deprecated
    public interface TabListener {
        void onTabReselected(Tab r3, FragmentTransaction r4);

        void onTabSelected(Tab r3, FragmentTransaction r4);

        void onTabUnselected(Tab r3, FragmentTransaction r4);
    }

    public ActionBar() {
    }

    public abstract void addOnMenuVisibilityListener(OnMenuVisibilityListener r3);

    @Deprecated
    public abstract void addTab(Tab r3);

    @Deprecated
    public abstract void addTab(Tab r3, int r4);

    @Deprecated
    public abstract void addTab(Tab r3, int r4, boolean r5);

    @Deprecated
    public abstract void addTab(Tab r3, boolean r4);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean closeOptionsMenu() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean collapseActionView() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void dispatchMenuVisibilityChanged(boolean r3) {
    }

    public abstract View getCustomView();

    public abstract int getDisplayOptions();

    public float getElevation() {
        return 0.0f;
    }

    public abstract int getHeight();

    public int getHideOffset() {
        return 0;
    }

    @Deprecated
    public abstract int getNavigationItemCount();

    @Deprecated
    public abstract int getNavigationMode();

    @Deprecated
    public abstract int getSelectedNavigationIndex();

    @Nullable
    @Deprecated
    public abstract Tab getSelectedTab();

    @Nullable
    public abstract CharSequence getSubtitle();

    @Deprecated
    public abstract Tab getTabAt(int r3);

    @Deprecated
    public abstract int getTabCount();

    public Context getThemedContext() {
        return null;
    }

    @Nullable
    public abstract CharSequence getTitle();

    public abstract void hide();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean invalidateOptionsMenu() {
        return false;
    }

    public boolean isHideOnContentScrollEnabled() {
        return false;
    }

    public abstract boolean isShowing();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean isTitleTruncated() {
        return false;
    }

    @Deprecated
    public abstract Tab newTab();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void onConfigurationChanged(Configuration r3) {
    }

    void onDestroy() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean onKeyShortcut(int r3, KeyEvent r4) {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean onMenuKeyEvent(KeyEvent r3) {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean openOptionsMenu() {
        return false;
    }

    @Deprecated
    public abstract void removeAllTabs();

    public abstract void removeOnMenuVisibilityListener(OnMenuVisibilityListener r3);

    @Deprecated
    public abstract void removeTab(Tab r3);

    @Deprecated
    public abstract void removeTabAt(int r3);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    boolean requestFocus() {
        return false;
    }

    @Deprecated
    public abstract void selectTab(Tab r3);

    public abstract void setBackgroundDrawable(@Nullable Drawable r3);

    public abstract void setCustomView(int r3);

    public abstract void setCustomView(View r3);

    public abstract void setCustomView(View r3, LayoutParams r4);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setDefaultDisplayHomeAsUpEnabled(boolean r3) {
    }

    public abstract void setDisplayHomeAsUpEnabled(boolean r3);

    public abstract void setDisplayOptions(int r3);

    public abstract void setDisplayOptions(int r3, int r4);

    public abstract void setDisplayShowCustomEnabled(boolean r3);

    public abstract void setDisplayShowHomeEnabled(boolean r3);

    public abstract void setDisplayShowTitleEnabled(boolean r3);

    public abstract void setDisplayUseLogoEnabled(boolean r3);

    public void setElevation(float r3) {
        if (r3 != 0.0f) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
    }

    public void setHideOffset(int r3) {
        if (r3 != 0) goto L5;
        return;
    L5:
        throw new UnsupportedOperationException("Setting an explicit action bar hide offset is not supported in this action bar configuration.");
    }

    public void setHideOnContentScrollEnabled(boolean r3) {
        if (r3 == true) goto L5;
        return;
    L5:
        throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
    }

    public void setHomeActionContentDescription(@StringRes int r3) {
    }

    public void setHomeAsUpIndicator(@DrawableRes int r3) {
    }

    public void setHomeButtonEnabled(boolean r3) {
    }

    public abstract void setIcon(@DrawableRes int r3);

    public abstract void setIcon(Drawable r3);

    @Deprecated
    public abstract void setListNavigationCallbacks(SpinnerAdapter r3, OnNavigationListener r4);

    public abstract void setLogo(@DrawableRes int r3);

    public abstract void setLogo(Drawable r3);

    @Deprecated
    public abstract void setNavigationMode(int r3);

    @Deprecated
    public abstract void setSelectedNavigationItem(int r3);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setShowHideAnimationEnabled(boolean r3) {
    }

    public void setSplitBackgroundDrawable(Drawable r3) {
    }

    public void setStackedBackgroundDrawable(Drawable r3) {
    }

    public abstract void setSubtitle(int r3);

    public abstract void setSubtitle(CharSequence r3);

    public abstract void setTitle(@StringRes int r3);

    public abstract void setTitle(CharSequence r3);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setWindowTitle(CharSequence r3) {
    }

    public abstract void show();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ActionMode startActionMode(ActionMode.Callback r3) {
        return null;
    }

    public void setHomeActionContentDescription(@Nullable CharSequence r3) {
    }

    public void setHomeAsUpIndicator(@Nullable Drawable r3) {
    }
}
