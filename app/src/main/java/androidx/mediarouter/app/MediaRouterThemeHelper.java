package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.mediarouter.R;

/* JADX INFO: loaded from: classes2.dex */
final class MediaRouterThemeHelper {
    static final int COLOR_DARK_ON_LIGHT_BACKGROUND = -570425344;
    private static final int COLOR_DARK_ON_LIGHT_BACKGROUND_RES_ID = 0;
    static final int COLOR_WHITE_ON_DARK_BACKGROUND = -1;
    private static final float MIN_CONTRAST = 3.0f;

    static {
        COLOR_DARK_ON_LIGHT_BACKGROUND_RES_ID = R.color.mr_dynamic_dialog_icon_light;
    }

    private MediaRouterThemeHelper() {
    }

    static Context createThemedButtonContext(Context r3) {
        ContextThemeWrapper r4 = new ContextThemeWrapper(r3, getRouterThemeId(r3));
        int r5 = getThemeResource(r4, R.attr.mediaRouteTheme);
        if (r5 != 0) goto L5;
        return r4;
    L5:
        return new ContextThemeWrapper(r4, r5);
    }

    static Context createThemedDialogContext(Context r3, int r4, boolean r5) {
        if (r4 != 0) goto L7;
        if (r5 == true) goto L5;
        int r6 = androidx.appcompat.R.attr.dialogTheme;
    L6:
        r4 = getThemeResource(r3, r6);
        goto L7
    L5:
        r6 = androidx.appcompat.R.attr.alertDialogTheme;
    L7:
        ContextThemeWrapper r7 = new ContextThemeWrapper(r3, r4);
        if (getThemeResource(r7, R.attr.mediaRouteTheme) != 0) goto L10;
        return r7;
    L10:
        return new ContextThemeWrapper(r7, getRouterThemeId(r7));
    }

    static int createThemedDialogStyle(Context r3) {
        int r4 = getThemeResource(r3, R.attr.mediaRouteTheme);
        if (r4 == 0) goto L5;
        return r4;
    L5:
        return getRouterThemeId(r3);
    }

    static int getButtonTextColor(Context r6) {
        int r3 = getThemeColor(r6, 0, androidx.appcompat.R.attr.colorPrimary);
        if (ColorUtils.calculateContrast(r3, getThemeColor(r6, 0, android.R.attr.colorBackground)) < 3.0d) goto L5;
        return r3;
    L5:
        return getThemeColor(r6, 0, androidx.appcompat.R.attr.colorAccent);
    }

    static Drawable getCheckBoxDrawableIcon(Context r3) {
        return getIconByDrawableId(r3, R.drawable.mr_cast_checkbox);
    }

    static int getControllerColor(Context r4, int r5) {
        if (ColorUtils.calculateContrast(-1, getThemeColor(r4, r5, androidx.appcompat.R.attr.colorPrimary)) < 3.0d) goto L5;
        return -1;
    L5:
        return COLOR_DARK_ON_LIGHT_BACKGROUND;
    }

    static Drawable getDefaultDrawableIcon(Context r3) {
        return getIconByAttrId(r3, R.attr.mediaRouteDefaultIconDrawable);
    }

    static float getDisabledAlpha(Context r3) {
        TypedValue r4 = new TypedValue();
        if (r3.getTheme().resolveAttribute(android.R.attr.disabledAlpha, r4, true) == true) goto L5;
        return 0.5f;
    L5:
        return r4.getFloat();
    }

    private static Drawable getIconByAttrId(Context r3, int r4) {
        TypedArray r5 = r3.obtainStyledAttributes(new int[]{r4});
        Drawable r6 = DrawableCompat.wrap(AppCompatResources.getDrawable(r3, r5.getResourceId(0, 0)));
        if (isLightTheme(r3) == false) goto L5;
        DrawableCompat.setTint(r6, ContextCompat.getColor(r3, COLOR_DARK_ON_LIGHT_BACKGROUND_RES_ID));
    L5:
        r5.recycle();
        return r6;
    }

    private static Drawable getIconByDrawableId(Context r3, int r4) {
        Drawable r5 = DrawableCompat.wrap(AppCompatResources.getDrawable(r3, r4));
        if (isLightTheme(r3) == false) goto L5;
        DrawableCompat.setTint(r5, ContextCompat.getColor(r3, COLOR_DARK_ON_LIGHT_BACKGROUND_RES_ID));
    L5:
        return r5;
    }

    static Drawable getMuteButtonDrawableIcon(Context r3) {
        return getIconByDrawableId(r3, R.drawable.mr_cast_mute_button);
    }

    private static int getRouterThemeId(Context r3) {
        if (isLightTheme(r3) == false) goto L11;
        if (getControllerColor(r3, 0) != COLOR_DARK_ON_LIGHT_BACKGROUND) goto L9;
        return R.style.Theme_MediaRouter_Light;
    L9:
        return R.style.Theme_MediaRouter_Light_DarkControlPanel;
    L11:
        if (getControllerColor(r3, 0) != COLOR_DARK_ON_LIGHT_BACKGROUND) goto L15;
        return R.style.Theme_MediaRouter_LightControlPanel;
    L15:
        return R.style.Theme_MediaRouter;
    }

    static Drawable getSpeakerDrawableIcon(Context r3) {
        return getIconByAttrId(r3, R.attr.mediaRouteSpeakerIconDrawable);
    }

    static Drawable getSpeakerGroupDrawableIcon(Context r3) {
        return getIconByAttrId(r3, R.attr.mediaRouteSpeakerGroupIconDrawable);
    }

    static TypedArray getStyledAttributes(Context r4) {
        return r4.obtainStyledAttributes(new int[]{R.attr.mediaRouteDefaultIconDrawable, R.attr.mediaRouteTvIconDrawable, R.attr.mediaRouteSpeakerIconDrawable, R.attr.mediaRouteSpeakerGroupIconDrawable});
    }

    private static int getThemeColor(Context r3, int r4, int r5) {
        if (r4 == 0) goto L6;
        TypedArray r6 = r3.obtainStyledAttributes(r4, new int[]{r5});
        int r7 = r6.getColor(0, 0);
        r6.recycle();
        if (r7 == 0) goto L6;
        return r7;
    L6:
        TypedValue r8 = new TypedValue();
        r3.getTheme().resolveAttribute(r5, r8, true);
        if (r8.resourceId == 0) goto L11;
        return r3.getResources().getColor(r8.resourceId);
    L11:
        return r8.data;
    }

    static int getThemeResource(Context r3, int r4) {
        TypedValue r5 = new TypedValue();
        if (r3.getTheme().resolveAttribute(r4, r5, true) == true) goto L5;
        return 0;
    L5:
        return r5.resourceId;
    }

    static Drawable getTvDrawableIcon(Context r3) {
        return getIconByAttrId(r3, R.attr.mediaRouteTvIconDrawable);
    }

    private static boolean isLightTheme(Context r3) {
        TypedValue r4 = new TypedValue();
        if (r3.getTheme().resolveAttribute(androidx.appcompat.R.attr.isLightTheme, r4, true) == true) goto L5;
        return false;
    L5:
        if (r4.data == 0) goto L9;
        return true;
    L9:
        return false;
    }

    static void setDialogBackgroundColor(Context r3, Dialog r4) {
        View r5 = r4.getWindow().getDecorView();
        if (isLightTheme(r3) == false) goto L5;
        int r6 = R.color.mr_dynamic_dialog_background_light;
    L6:
        r5.setBackgroundColor(ContextCompat.getColor(r3, r6));
        return;
    L5:
        r6 = R.color.mr_dynamic_dialog_background_dark;
        goto L6
    }

    static void setIndeterminateProgressBarColor(Context r3, ProgressBar r4) {
        if (r4.isIndeterminate() == true) goto L6;
        return;
    L6:
        if (isLightTheme(r3) == false) goto L8;
        int r5 = R.color.mr_cast_progressbar_progress_and_thumb_light;
    L9:
        int r6 = ContextCompat.getColor(r3, r5);
        r4.getIndeterminateDrawable().setColorFilter(r6, PorterDuff.Mode.SRC_IN);
        return;
    L8:
        r5 = R.color.mr_cast_progressbar_progress_and_thumb_dark;
        goto L9
    }

    static void setMediaControlsBackgroundColor(Context r3, View r4, View r5, boolean r6) {
        int r7 = getThemeColor(r3, 0, androidx.appcompat.R.attr.colorPrimary);
        int r8 = getThemeColor(r3, 0, androidx.appcompat.R.attr.colorPrimaryDark);
        if (r6 == true) goto L5;
    L7:
        r4.setBackgroundColor(r7);
        r5.setBackgroundColor(r8);
        r4.setTag(Integer.valueOf(r7));
        r5.setTag(Integer.valueOf(r8));
        return;
    L5:
        if (getControllerColor(r3, 0) != COLOR_DARK_ON_LIGHT_BACKGROUND) goto L7;
        r8 = r7;
        r7 = -1;
        goto L7
    }

    static void setVolumeSliderColor(Context r3, MediaRouteVolumeSlider r4, View r5) {
        int r6 = getControllerColor(r3, 0);
        if (Color.alpha(r6) == 255) goto L5;
        r6 = ColorUtils.compositeColors(r6, ((Integer) r5.getTag()).intValue());
    L5:
        r4.setColor(r6);
    }

    static void setVolumeSliderColor(Context r3, MediaRouteVolumeSlider r4) {
        if (isLightTheme(r3) == false) goto L5;
        int r5 = ContextCompat.getColor(r3, R.color.mr_cast_progressbar_progress_and_thumb_light);
        int r6 = ContextCompat.getColor(r3, R.color.mr_cast_progressbar_background_light);
    L6:
        r4.setColor(r5, r6);
        return;
    L5:
        r5 = ContextCompat.getColor(r3, R.color.mr_cast_progressbar_progress_and_thumb_dark);
        r6 = ContextCompat.getColor(r3, R.color.mr_cast_progressbar_background_dark);
        goto L6
    }
}
