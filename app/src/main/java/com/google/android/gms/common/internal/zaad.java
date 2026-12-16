package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.gms.common.util.DeviceProperties;

/* JADX INFO: loaded from: classes3.dex */
public final class zaad extends Button {
    public zaad(Context r3, @Nullable AttributeSet r4) {
        super(r3, null, R.attr.buttonStyle);
    }

    private static final int zab(int r3, int r4, int r5, int r6) {
        if (r3 != 0) goto L4;
        return r4;
    L4:
        if (r3 != 1) goto L6;
        return r5;
    L6:
        if (r3 != 2) goto L8;
        return r6;
    L8:
        StringBuilder r7 = new StringBuilder(String.valueOf(r3).length() + 22);
        r7.append("Unknown color scheme: ");
        r7.append(r3);
        throw new IllegalStateException(r7.toString());
    }

    public final void zaa(Resources r6, int r7, int r8) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int r3 = (int) ((r6.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(r3);
        setMinWidth(r3);
        int r4 = com.google.android.gms.base.R.drawable.common_google_signin_btn_icon_dark;
        int r5 = com.google.android.gms.base.R.drawable.common_google_signin_btn_icon_light;
        int r9 = zab(r8, r4, r5, r5);
        int r10 = com.google.android.gms.base.R.drawable.common_google_signin_btn_text_dark;
        int r11 = com.google.android.gms.base.R.drawable.common_google_signin_btn_text_light;
        int r12 = zab(r8, r10, r11, r11);
        if (r7 == 0) goto L9;
        if (r7 == 1) goto L9;
        if (r7 == 2) goto L10;
        StringBuilder r13 = new StringBuilder(String.valueOf(r7).length() + 21);
        r13.append("Unknown button size: ");
        r13.append(r7);
        throw new IllegalStateException(r13.toString());
    L10:
        Drawable r14 = DrawableCompat.wrap(r6.getDrawable(r9));
        DrawableCompat.setTintList(r14, r6.getColorStateList(com.google.android.gms.base.R.color.common_google_signin_btn_tint));
        DrawableCompat.setTintMode(r14, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(r14);
        int r15 = com.google.android.gms.base.R.color.common_google_signin_btn_text_dark;
        int r16 = com.google.android.gms.base.R.color.common_google_signin_btn_text_light;
        setTextColor((ColorStateList) Preconditions.checkNotNull(r6.getColorStateList(zab(r8, r15, r16, r16))));
        if (r7 == 0) goto L18;
        if (r7 == 1) goto L17;
        if (r7 != 2) goto L15;
        setText(null);
    L19:
        setTransformationMethod(null);
        if (DeviceProperties.isWearable(getContext()) == false) goto L23;
        setGravity(19);
        return;
    L23:
        return;
    L15:
        StringBuilder r17 = new StringBuilder(String.valueOf(r7).length() + 21);
        r17.append("Unknown button size: ");
        r17.append(r7);
        throw new IllegalStateException(r17.toString());
    L17:
        setText(r6.getString(com.google.android.gms.base.R.string.common_signin_button_text_long));
        goto L19
    L18:
        setText(r6.getString(com.google.android.gms.base.R.string.common_signin_button_text));
    L9:
        r9 = r12;
        goto L10
    }
}
