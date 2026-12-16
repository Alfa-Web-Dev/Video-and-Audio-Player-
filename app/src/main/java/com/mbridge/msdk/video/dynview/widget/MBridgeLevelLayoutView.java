package com.mbridge.msdk.video.dynview.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.i0;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeLevelLayoutView extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f57578d = 18;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f57579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f57580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f57581c;

    static {
    }

    public MBridgeLevelLayoutView(Context r3) {
        super(r3);
    }

    private void a() {
        if (this.f57581c == false) goto L5;
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, dip2px(getContext(), f57578d));
        LinearLayout r4 = new LinearLayout(getContext());
        r4.setOrientation(0);
        r4.setLayoutParams(r3);
        LinearLayout r5 = new LinearLayout(getContext());
        r5.setOrientation(0);
        r5.setLayoutParams(r3);
    L6:
        removeAllViews();
        if (r5 == null) goto L9;
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-2, dip2px(getContext(), f57578d));
        TextView r7 = new TextView(getContext());
        r7.setTypeface(Typeface.defaultFromStyle(1));
        r7.setText("(");
        r7.setTextColor(Color.parseColor("#5f5f5f"));
        TextView r9 = new TextView(getContext());
        r9.setTypeface(Typeface.defaultFromStyle(1));
        r9.setGravity(17);
        r9.setTextColor(Color.parseColor("#5f5f5f"));
        Drawable r8 = getResources().getDrawable(i0.a(getContext(), "mbridge_reward_user", "drawable"));
        r8.setBounds(0, 0, r8.getMinimumWidth(), r8.getMinimumHeight());
        r9.setCompoundDrawables(r8, null, null, null);
        r9.setText(this.f57580b + " )");
        r9.setEllipsize(TextUtils.TruncateAt.END);
        r9.setLines(1);
        r5.addView(r7, r6);
        r5.addView(r9, r6);
    L9:
        double r10 = this.f57579a;
        if (r10 != 0.0d) goto L12;
        r10 = 5.0d;
    L12:
        int r11 = 0;
    L14:
        if (r11 >= 5) goto L24;
        ImageView r12 = new ImageView(getContext());
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(dip2px(getContext(), 15.0f), dip2px(getContext(), f57578d));
        if (r11 >= r10) goto L18;
        r12.setImageResource(i0.a(getContext(), "mbridge_download_message_dialog_star_sel", "drawable"));
    L19:
        r13.weight = 1.0f;
        r13.setMargins(dip2px(getContext(), 2.0f), 0, 0, 0);
        if (r4 == null) goto L22;
        r4.addView(r12, r13);
    L23:
        r11 = r11 + 1;
        goto L14
    L22:
        addView(r12, r13);
        goto L23
    L18:
        r12.setImageResource(i0.a(getContext(), "mbridge_download_message_dilaog_star_nor", "drawable"));
        goto L19
    L24:
        if (r4 == null) goto L30;
        addView(r4);
        addView(r5);
        return;
    L30:
        return;
    L5:
        r4 = null;
        r5 = null;
        goto L6
    }

    public static int dip2px(Context r3, float r4) {
        if (r3 != null) goto L5;
        return 0;
    L5:
        Resources r5 = r3.getResources();
        if (r5 != null) goto L9;
        return 0;
    L9:
        return (int) ((r4 * r5.getDisplayMetrics().density) + 0.5f);
    }

    public void setRating(int r3) {
        this.f57579a = r3;
        a();
    }

    public void setRatingAndUser(double r3, int r5) {
        this.f57579a = r3;
        if (r5 != 0) goto L5;
        r5 = (int) (((Math.random() * 9.0d) + 1.0d) * 10000.0d);
    L5:
        this.f57580b = r5;
        this.f57581c = true;
        a();
    }

    public MBridgeLevelLayoutView(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
    }

    public MBridgeLevelLayoutView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }
}
