package com.google.android.material.appbar;

import android.R;
import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.android.material.internal.ThemeEnforcement;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(21)
class ViewUtilsLollipop {
    private static final int[] STATE_LIST_ANIM_ATTRS = null;

    static {
        STATE_LIST_ANIM_ATTRS = new int[]{R.attr.stateListAnimator};
    }

    ViewUtilsLollipop() {
    }

    static void setBoundsViewOutlineProvider(@NonNull View r3) {
        r3.setOutlineProvider(ViewOutlineProvider.BOUNDS);
    }

    static void setDefaultAppBarLayoutStateListAnimator(@NonNull View r11, float r12) {
        int r3 = r11.getResources().getInteger(com.google.android.material.R.integer.app_bar_elevation_anim_duration);
        StateListAnimator r4 = new StateListAnimator();
        long r9 = r3;
        r4.addState(new int[]{R.attr.state_enabled, com.google.android.material.R.attr.state_liftable, -com.google.android.material.R.attr.state_lifted}, ObjectAnimator.ofFloat(r11, "elevation", new float[]{0.0f}).setDuration(r9));
        r4.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(r11, "elevation", new float[]{r12}).setDuration(r9));
        r4.addState(new int[0], ObjectAnimator.ofFloat(r11, "elevation", new float[]{0.0f}).setDuration(0));
        r11.setStateListAnimator(r4);
    }

    static void setStateListAnimatorFromAttrs(@NonNull View r7, AttributeSet r8, int r9, int r10) {
        Context r3 = r7.getContext();
        TypedArray r11 = ThemeEnforcement.obtainStyledAttributes(r3, r8, STATE_LIST_ANIM_ATTRS, r9, r10, new int[0]);
    L7:
        th = move-exception;
        r11.recycle();
        throw th;
    L4:
        if (r11.hasValue(0) == false) goto L9;
        r7.setStateListAnimator(AnimatorInflater.loadStateListAnimator(r3, r11.getResourceId(0, 0)));     // Catch: Throwable -> L7
    L9:
        r11.recycle();
    }
}
