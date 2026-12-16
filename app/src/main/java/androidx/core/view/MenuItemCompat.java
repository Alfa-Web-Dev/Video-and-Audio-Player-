package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import androidx.core.internal.view.SupportMenuItem;

/* JADX INFO: loaded from: classes.dex */
public final class MenuItemCompat {

    @Deprecated
    public static final int SHOW_AS_ACTION_ALWAYS = 2;

    @Deprecated
    public static final int SHOW_AS_ACTION_COLLAPSE_ACTION_VIEW = 8;

    @Deprecated
    public static final int SHOW_AS_ACTION_IF_ROOM = 1;

    @Deprecated
    public static final int SHOW_AS_ACTION_NEVER = 0;

    @Deprecated
    public static final int SHOW_AS_ACTION_WITH_TEXT = 4;
    private static final String TAG = "MenuItemCompat";

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static int getAlphabeticModifiers(MenuItem r3) {
            return r3.getAlphabeticModifiers();
        }

        static CharSequence getContentDescription(MenuItem r3) {
            return r3.getContentDescription();
        }

        static ColorStateList getIconTintList(MenuItem r3) {
            return r3.getIconTintList();
        }

        static PorterDuff.Mode getIconTintMode(MenuItem r3) {
            return r3.getIconTintMode();
        }

        static int getNumericModifiers(MenuItem r3) {
            return r3.getNumericModifiers();
        }

        static CharSequence getTooltipText(MenuItem r3) {
            return r3.getTooltipText();
        }

        static MenuItem setAlphabeticShortcut(MenuItem r3, char r4, int r5) {
            return r3.setAlphabeticShortcut(r4, r5);
        }

        static MenuItem setContentDescription(MenuItem r3, CharSequence r4) {
            return r3.setContentDescription(r4);
        }

        static MenuItem setIconTintList(MenuItem r3, ColorStateList r4) {
            return r3.setIconTintList(r4);
        }

        static MenuItem setIconTintMode(MenuItem r3, PorterDuff.Mode r4) {
            return r3.setIconTintMode(r4);
        }

        static MenuItem setNumericShortcut(MenuItem r3, char r4, int r5) {
            return r3.setNumericShortcut(r4, r5);
        }

        static MenuItem setShortcut(MenuItem r3, char r4, char r5, int r6, int r7) {
            return r3.setShortcut(r4, r5, r6, r7);
        }

        static MenuItem setTooltipText(MenuItem r3, CharSequence r4) {
            return r3.setTooltipText(r4);
        }
    }

    @Deprecated
    public interface OnActionExpandListener {
        boolean onMenuItemActionCollapse(MenuItem r3);

        boolean onMenuItemActionExpand(MenuItem r3);
    }

    private MenuItemCompat() {
    }

    @ReplaceWith(expression = "item.collapseActionView()")
    @Deprecated
    public static boolean collapseActionView(MenuItem r3) {
        return r3.collapseActionView();
    }

    @ReplaceWith(expression = "item.expandActionView()")
    @Deprecated
    public static boolean expandActionView(MenuItem r3) {
        return r3.expandActionView();
    }

    @Nullable
    public static ActionProvider getActionProvider(@NonNull MenuItem r3) {
        if ((r3 instanceof SupportMenuItem) == true) goto L5;
        Log.w(TAG, "getActionProvider: item does not implement SupportMenuItem; returning null");
        return null;
    L5:
        return ((SupportMenuItem) r3).getSupportActionProvider();
    }

    @ReplaceWith(expression = "item.getActionView()")
    @Deprecated
    public static View getActionView(MenuItem r3) {
        return r3.getActionView();
    }

    public static int getAlphabeticModifiers(@NonNull MenuItem r3) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        return ((SupportMenuItem) r3).getAlphabeticModifiers();
    L7:
        if (Build.VERSION.SDK_INT >= 26) goto L9;
        return 0;
    L9:
        return Api26Impl.getAlphabeticModifiers(r3);
    }

    @Nullable
    public static CharSequence getContentDescription(@NonNull MenuItem r3) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        return ((SupportMenuItem) r3).getContentDescription();
    L7:
        if (Build.VERSION.SDK_INT >= 26) goto L9;
        return null;
    L9:
        return Api26Impl.getContentDescription(r3);
    }

    @Nullable
    public static ColorStateList getIconTintList(@NonNull MenuItem r3) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        return ((SupportMenuItem) r3).getIconTintList();
    L7:
        if (Build.VERSION.SDK_INT >= 26) goto L9;
        return null;
    L9:
        return Api26Impl.getIconTintList(r3);
    }

    @Nullable
    public static PorterDuff.Mode getIconTintMode(@NonNull MenuItem r3) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        return ((SupportMenuItem) r3).getIconTintMode();
    L7:
        if (Build.VERSION.SDK_INT >= 26) goto L9;
        return null;
    L9:
        return Api26Impl.getIconTintMode(r3);
    }

    public static int getNumericModifiers(@NonNull MenuItem r3) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        return ((SupportMenuItem) r3).getNumericModifiers();
    L7:
        if (Build.VERSION.SDK_INT >= 26) goto L9;
        return 0;
    L9:
        return Api26Impl.getNumericModifiers(r3);
    }

    @Nullable
    public static CharSequence getTooltipText(@NonNull MenuItem r3) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        return ((SupportMenuItem) r3).getTooltipText();
    L7:
        if (Build.VERSION.SDK_INT >= 26) goto L9;
        return null;
    L9:
        return Api26Impl.getTooltipText(r3);
    }

    @ReplaceWith(expression = "item.isActionViewExpanded()")
    @Deprecated
    public static boolean isActionViewExpanded(MenuItem r3) {
        return r3.isActionViewExpanded();
    }

    @Nullable
    public static MenuItem setActionProvider(@NonNull MenuItem r3, @Nullable ActionProvider r4) {
        if ((r3 instanceof SupportMenuItem) == true) goto L5;
        Log.w(TAG, "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return r3;
    L5:
        return ((SupportMenuItem) r3).setSupportActionProvider(r4);
    }

    @ReplaceWith(expression = "item.setActionView(view)")
    @Deprecated
    public static MenuItem setActionView(MenuItem r3, View r4) {
        return r3.setActionView(r4);
    }

    public static void setAlphabeticShortcut(@NonNull MenuItem r3, char r4, int r5) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        ((SupportMenuItem) r3).setAlphabeticShortcut(r4, r5);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        Api26Impl.setAlphabeticShortcut(r3, r4, r5);
        return;
    }

    public static void setContentDescription(@NonNull MenuItem r3, @Nullable CharSequence r4) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        ((SupportMenuItem) r3).setContentDescription(r4);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        Api26Impl.setContentDescription(r3, r4);
        return;
    }

    public static void setIconTintList(@NonNull MenuItem r3, @Nullable ColorStateList r4) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        ((SupportMenuItem) r3).setIconTintList(r4);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        Api26Impl.setIconTintList(r3, r4);
        return;
    }

    public static void setIconTintMode(@NonNull MenuItem r3, @Nullable PorterDuff.Mode r4) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        ((SupportMenuItem) r3).setIconTintMode(r4);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        Api26Impl.setIconTintMode(r3, r4);
        return;
    }

    public static void setNumericShortcut(@NonNull MenuItem r3, char r4, int r5) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        ((SupportMenuItem) r3).setNumericShortcut(r4, r5);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        Api26Impl.setNumericShortcut(r3, r4, r5);
        return;
    }

    @Deprecated
    public static MenuItem setOnActionExpandListener(MenuItem r3, final OnActionExpandListener r4) {
        return r3.setOnActionExpandListener(new AnonymousClass1(r4));
    }

    public static void setShortcut(@NonNull MenuItem r3, char r4, char r5, int r6, int r7) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        ((SupportMenuItem) r3).setShortcut(r4, r5, r6, r7);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        Api26Impl.setShortcut(r3, r4, r5, r6, r7);
        return;
    }

    @ReplaceWith(expression = "item.setShowAsAction(actionEnum)")
    @Deprecated
    public static void setShowAsAction(MenuItem r3, int r4) {
        r3.setShowAsAction(r4);
    }

    public static void setTooltipText(@NonNull MenuItem r3, @Nullable CharSequence r4) {
        if ((r3 instanceof SupportMenuItem) == false) goto L7;
        ((SupportMenuItem) r3).setTooltipText(r4);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        Api26Impl.setTooltipText(r3, r4);
        return;
    }

    @ReplaceWith(expression = "item.setActionView(resId)")
    @Deprecated
    public static MenuItem setActionView(MenuItem r3, int r4) {
        return r3.setActionView(r4);
    }
}
