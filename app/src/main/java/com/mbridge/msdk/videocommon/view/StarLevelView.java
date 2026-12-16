package com.mbridge.msdk.videocommon.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.tools.i0;

/* JADX INFO: loaded from: classes5.dex */
public class StarLevelView extends LinearLayout {
    public StarLevelView(Context r3, AttributeSet r4) {
        super(r3, r4);
        setOrientation(0);
    }

    public void initScore(double r9) {
        int r3 = 0;
    L4:
        if (r3 >= ((int) r9)) goto L10;
        ImageView r4 = new ImageView(getContext());
        r4.setImageResource(i0.a(getContext(), "mbridge_video_common_full_star", "drawable"));
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        if (r3 == 0) goto L9;
        r5.setMargins(5, 0, 5, 0);
    L9:
        addView(r4, r5);
        r3 = r3 + 1;
        goto L4
    L10:
        int r10 = (int) (50.0d - (r9 * 10.0d));
        if (r10 > 0) goto L14;
        return;
    L14:
        if (r10 > 1) goto L16;
    L21:
        int r6 = r10 / 10;
        if (r6 < 1) goto L34;
        int r11 = r10 % (r6 * 10);
        if (r11 <= 0) goto L27;
        if (r11 >= 5) goto L27;
        ImageView r12 = new ImageView(getContext());
        r12.setImageResource(i0.a(getContext(), "mbridge_video_common_full_while_star", "drawable"));
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, -2);
        r7.setMargins(5, 0, 5, 0);
        addView(r12, r7);
    L31:
        int r13 = 0;
    L32:
        if (r13 >= r6) goto L40;
        ImageView r8 = new ImageView(getContext());
        r8.setImageResource(i0.a(getContext(), "mbridge_video_common_full_while_star", "drawable"));
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-2, -2);
        r14.setMargins(5, 0, 5, 0);
        addView(r8, r14);
        r13 = r13 + 1;
        goto L32
    L40:
        return;
    L27:
        if (r11 < 5) goto L31;
        if (r11 > 9) goto L31;
        ImageView r15 = new ImageView(getContext());
        r15.setImageResource(i0.a(getContext(), "mbridge_video_common_half_star", "drawable"));
        LinearLayout.LayoutParams r16 = new LinearLayout.LayoutParams(-2, -2);
        r16.setMargins(5, 0, 5, 0);
        addView(r15, r16);
        goto L31
    L34:
        return;
    L16:
        if (r10 >= 10) goto L21;
        if (r10 <= 0) goto L20;
        if (r10 >= 5) goto L20;
        ImageView r17 = new ImageView(getContext());
        r17.setImageResource(i0.a(getContext(), "mbridge_video_common_full_star", "drawable"));
        LinearLayout.LayoutParams r18 = new LinearLayout.LayoutParams(-2, -2);
        r18.setMargins(5, 0, 5, 0);
        addView(r17, r18);
    L20:
        ImageView r19 = new ImageView(getContext());
        r19.setImageResource(i0.a(getContext(), "mbridge_video_common_full_star", "drawable"));
        LinearLayout.LayoutParams r20 = new LinearLayout.LayoutParams(-2, -2);
        r20.setMargins(5, 0, 5, 0);
        addView(r19, r20);
        goto L21
    }

    public StarLevelView(Context r3) {
        super(r3);
        setOrientation(0);
    }

    @SuppressLint({"NewApi"})
    public StarLevelView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        setOrientation(0);
    }
}
