package com.mbridge.msdk.dycreator.baseview.cusview;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeSegmentsProgressBar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f53045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f53050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f53052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<ProgressBar> f53053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f53054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f53055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f53056l;

    public MBridgeSegmentsProgressBar(Context r3) {
        super(r3);
        this.f53045a = "MBridgeSegmentsProgressBar";
        this.f53047c = 1;
        this.f53048d = 20;
        this.f53049e = 10;
        this.f53050f = 1;
        this.f53051g = -1711276033;
        this.f53052h = -1;
        this.f53053i = new ArrayList();
        this.f53056l = false;
    }

    private void a() {
        this.f53056l = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");     // Catch: Throwable -> L5
    L55:
    L14:
        th = move-exception;
        q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        return;
    L8:
        if (this.f53047c != 1) goto L19;
        setOrientation(1);     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(this.f53055k) == false) goto L19;
        if (this.f53056l == false) goto L16;
        String r3 = "正在播放第%s个，共%s个视频";
    L17:
        this.f53055k = r3;     // Catch: Throwable -> L14
        goto L19
    L16:
        r3 = "The %s is playing, %s videos.";
    L19:
        if (this.f53047c != 2) goto L27;
        setOrientation(0);     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(this.f53055k) == false) goto L27;
        if (this.f53056l == false) goto L25;
        String r4 = "广告 %s/%s";
    L26:
        this.f53055k = r4;     // Catch: Throwable -> L14
        goto L27
    L25:
        r4 = "ADS %s/%s";
    L27:
        this.f53053i.clear();     // Catch: Throwable -> L14
        removeAllViews();     // Catch: Throwable -> L14
        setBackground(getBackgroundDrawable());     // Catch: Throwable -> L14
        TextView r5 = new TextView(getContext());     // Catch: Throwable -> L14
        this.f53054j = r5;     // Catch: Throwable -> L14
        r5.setTextColor(-1);     // Catch: Throwable -> L14
        this.f53054j.setTextSize(12.0f);     // Catch: Throwable -> L14
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-2, -2);     // Catch: Throwable -> L14
        this.f53054j.setLayoutParams(r6);     // Catch: Throwable -> L14
        if (this.f53047c != 1) goto L31;
        r6.gravity = 5;     // Catch: Throwable -> L14
        TextView r7 = this.f53054j;     // Catch: Throwable -> L14
        int r8 = this.f53048d;     // Catch: Throwable -> L14
        r7.setPadding(r8 / 2, 15, r8 / 2, 5);     // Catch: Throwable -> L14
    L31:
        if (this.f53047c != 2) goto L58;
        this.f53054j.setGravity(16);     // Catch: Throwable -> L14
        TextView r9 = this.f53054j;     // Catch: Throwable -> L14
        int r10 = this.f53048d;     // Catch: Throwable -> L14
        r9.setPadding(r10 / 2, 0, r10 / 2, 0);     // Catch: Throwable -> L14
    L58:
        int r11 = i0.a(getContext(), "mbridge_reward_video_icon", "drawable");     // Catch: Throwable -> L40
        if (i0.a(r11) == false) goto L42;
        Drawable r12 = getContext().getResources().getDrawable(r11);     // Catch: Throwable -> L40
        if (r12 == null) goto L42;
        r12.setBounds(0, 0, r12.getMinimumWidth(), r12.getMinimumHeight());     // Catch: Throwable -> L40
        this.f53054j.setCompoundDrawables(r12, null, null, null);     // Catch: Throwable -> L40
        this.f53054j.setCompoundDrawablePadding(5);     // Catch: Throwable -> L40
    L42:
        this.f53054j.setText(a(this.f53050f));     // Catch: Throwable -> L14
        LinearLayout r13 = new LinearLayout(getContext());     // Catch: Throwable -> L14
        r13.setOrientation(0);     // Catch: Throwable -> L14
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-1, 25);     // Catch: Throwable -> L14
        r13.setLayoutParams(r14);     // Catch: Throwable -> L14
        int r15 = 0;
    L44:
        if (r15 >= this.f53046b) goto L46;
        ProgressBar r16 = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);     // Catch: Throwable -> L14
        r16.setMax(100);     // Catch: Throwable -> L14
        r16.setProgress(0);     // Catch: Throwable -> L14
        r16.setProgressDrawable(getSegmentLayerDrawable());     // Catch: Throwable -> L14
        LinearLayout.LayoutParams r17 = new LinearLayout.LayoutParams(0, 20, 1.0f);     // Catch: Throwable -> L14
        int r18 = this.f53048d;     // Catch: Throwable -> L14
        r17.leftMargin = r18 / 2;     // Catch: Throwable -> L14
        r17.rightMargin = r18 / 2;     // Catch: Throwable -> L14
        r16.setLayoutParams(r17);     // Catch: Throwable -> L14
        r13.addView(r16);     // Catch: Throwable -> L14
        this.f53053i.add(r16);     // Catch: Throwable -> L14
        r15 = r15 + 1;     // Catch: Throwable -> L14
        goto L44
    L46:
        int r19 = this.f53047c;     // Catch: Throwable -> L14
        if (r19 != 1) goto L49;
        setPadding(15, 10, 15, 25);     // Catch: Throwable -> L14
        addView(this.f53054j);     // Catch: Throwable -> L14
        addView(r13);     // Catch: Throwable -> L14
        return;
    L49:
        if (r19 != 2) goto L51;
        setPadding(15, 0, 15, 25);     // Catch: Throwable -> L14
        r14.gravity = 16;     // Catch: Throwable -> L14
        r14.weight = 1.0f;     // Catch: Throwable -> L14
        addView(r13);     // Catch: Throwable -> L14
        addView(this.f53054j);     // Catch: Throwable -> L14
        return;
    L51:
        addView(r13);     // Catch: Throwable -> L14
        return;
    L40:
        th = move-exception;
        q0.b("MBridgeSegmentsProgressBar", th.getMessage());     // Catch: Throwable -> L14
    L5:
        th = move-exception;
        q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        goto L55
    }

    private GradientDrawable getBackgroundDrawable() {
        GradientDrawable r3 = new GradientDrawable();
        r3.setGradientType(0);
        r3.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        r3.setDither(true);
        r3.setColors(new int[]{0, 1291845632});
        return r3;
    }

    private LayerDrawable getSegmentLayerDrawable() {
        GradientDrawable r3 = new GradientDrawable();
        r3.setShape(0);
        r3.setCornerRadius(this.f53049e);
        r3.setColor(this.f53051g);
        GradientDrawable r4 = new GradientDrawable();
        r4.setShape(0);
        r4.setCornerRadius(this.f53049e);
        r4.setColor(this.f53052h);
        LayerDrawable r5 = new LayerDrawable(new Drawable[]{r3, new ScaleDrawable(r4, 3, 1.0f, -1.0f)});
        r5.setId(0, R.id.background);
        r5.setId(1, R.id.progress);
        return r5;
    }

    public void dismiss() {
        AlphaAnimation r3 = new AlphaAnimation(1.0f, 0.0f);
        r3.setDuration(1000);
        r3.setAnimationListener(new AnonymousClass1(this));
        startAnimation(r3);
    }

    public void init(int r3, int r4) {
        this.f53046b = r3;
        this.f53047c = r4;
        a();
    }

    public void setIndicatorText(String r3) {
        this.f53055k = r3;
    }

    public void setProgress(int r3, int r4) {
    L8:
        th = move-exception;
        q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        return;
    L3:
        if (this.f53053i.size() != 0) goto L6;
        return;
    L6:
        if (r4 >= this.f53053i.size()) goto L10;
        this.f53053i.get(r4).setProgress(r3);     // Catch: Throwable -> L8
    L10:
        int r5 = r4 + 1;     // Catch: Throwable -> L8
        if (r5 <= this.f53050f) goto L21;
        this.f53050f = r5;     // Catch: Throwable -> L8
        TextView r6 = this.f53054j;     // Catch: Throwable -> L8
        if (r6 == null) goto L22;
        r6.setText(a(r5));     // Catch: Throwable -> L8
        return;
    L22:
        return;
    }

    public void init(int r3, int r4, int r5, int r6) {
        this.f53046b = r3;
        this.f53047c = r4;
        this.f53052h = r5;
        this.f53051g = r6;
        a();
    }

    public void init(int r3, int r4, int r5, int r6, int r7, int r8) {
        this.f53046b = r3;
        this.f53047c = r4;
        this.f53052h = r5;
        this.f53051g = r6;
        this.f53048d = r7;
        this.f53049e = r8;
        a();
    }

    public MBridgeSegmentsProgressBar(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.f53045a = "MBridgeSegmentsProgressBar";
        this.f53047c = 1;
        this.f53048d = 20;
        this.f53049e = 10;
        this.f53050f = 1;
        this.f53051g = -1711276033;
        this.f53052h = -1;
        this.f53053i = new ArrayList();
        this.f53056l = false;
    }

    public MBridgeSegmentsProgressBar(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f53045a = "MBridgeSegmentsProgressBar";
        this.f53047c = 1;
        this.f53048d = 20;
        this.f53049e = 10;
        this.f53050f = 1;
        this.f53051g = -1711276033;
        this.f53052h = -1;
        this.f53053i = new ArrayList();
        this.f53056l = false;
    }

    @RequiresApi(api = 21)
    public MBridgeSegmentsProgressBar(Context r3, @Nullable AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.f53045a = "MBridgeSegmentsProgressBar";
        this.f53047c = 1;
        this.f53048d = 20;
        this.f53049e = 10;
        this.f53050f = 1;
        this.f53051g = -1711276033;
        this.f53052h = -1;
        this.f53053i = new ArrayList();
        this.f53056l = false;
    }

    private StringBuilder a(int r5) {
        StringBuilder r3 = new StringBuilder();
        r3.append(String.format(this.f53055k, new Object[]{Integer.valueOf(r5), Integer.valueOf(this.f53046b)}));     // Catch: Throwable -> L5
        return r3;
    L5:
        th = move-exception;
        r3.append(this.f53046b);
        r3.append("videos, the");
        r3.append(r5);
        r3.append(" is playing.");
        q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        return r3;
    }
}
