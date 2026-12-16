package com.mbridge.msdk.nativex.view.mbfullview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.v0;

/* JADX INFO: loaded from: classes5.dex */
public class StarLevelLayoutView extends LinearLayout {
    public StarLevelLayoutView(Context r3, AttributeSet r4) {
        super(r3, r4);
    }

    public void setRating(int r8) {
        removeAllViews();
        if (r8 != 0) goto L5;
        r8 = 5;
    L5:
        int r3 = 0;
    L6:
        if (r3 >= 5) goto L12;
        View r4 = new ImageView(getContext());
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        if (r3 >= r8) goto L10;
        r4.setBackgroundResource(i0.a(getContext(), "mbridge_demo_star_sel", "drawable"));
    L11:
        r5.leftMargin = v0.a(getContext(), 7.0f);
        addView(r4, r5);
        r3 = r3 + 1;
        goto L6
    L10:
        r4.setBackgroundResource(i0.a(getContext(), "mbridge_demo_star_nor", "drawable"));
        goto L11
    }

    public StarLevelLayoutView(Context r3) {
        super(r3);
    }

    @SuppressLint({"NewApi"})
    public StarLevelLayoutView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }
}
