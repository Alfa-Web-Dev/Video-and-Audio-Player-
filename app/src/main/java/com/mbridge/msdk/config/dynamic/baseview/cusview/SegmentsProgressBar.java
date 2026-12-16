package com.mbridge.msdk.config.dynamic.baseview.cusview;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SegmentsProgressBar extends ComponentLinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f52593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f52595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f52596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f52597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f52599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f52600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<ProgressBar> f52601i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f52602j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f52603k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f52604l;

    class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SegmentsProgressBar f52605a;

        a(SegmentsProgressBar r3) {
            this.f52605a = r3;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r3) {
            this.f52605a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r3) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r3) {
        }
    }

    public SegmentsProgressBar(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f52593a = "MBridgeSegmentsProgressBar";
        this.f52595c = 1;
        this.f52596d = 20;
        this.f52597e = 10;
        this.f52598f = 1;
        this.f52599g = -1711276033;
        this.f52600h = -1;
        this.f52601i = new ArrayList();
        this.f52604l = false;
    }

    private void a() {
        this.f52604l = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");     // Catch: Throwable -> L5
    L7:
        int r3 = this.f52595c;
        if (r3 != 1) goto L16;
        setOrientation(1);
        if (TextUtils.isEmpty(this.f52603k) == true) goto L12;
    L24:
        this.f52601i.clear();
        removeAllViews();
        setBackground(getBackgroundDrawable());
        TextView r4 = new TextView(getContext());
        this.f52602j = r4;
        r4.setTextColor(-1);
        this.f52602j.setTextSize(12.0f);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        this.f52602j.setLayoutParams(r5);
        int r6 = this.f52595c;
        if (r6 != 1) goto L27;
        r5.gravity = 5;
        TextView r7 = this.f52602j;
        int r8 = this.f52596d / 2;
        r7.setPadding(r8, 15, r8, 5);
    L49:
        int r9 = i0.a(getContext(), "mbridge_reward_video_icon", "drawable");     // Catch: Throwable -> L36
        if (i0.a(r9) == false) goto L38;
        Drawable r10 = getContext().getResources().getDrawable(r9);     // Catch: Throwable -> L36
        if (r10 == null) goto L38;
        r10.setBounds(0, 0, r10.getMinimumWidth(), r10.getMinimumHeight());     // Catch: Throwable -> L36
        this.f52602j.setCompoundDrawables(r10, null, null, null);     // Catch: Throwable -> L36
        this.f52602j.setCompoundDrawablePadding(5);     // Catch: Throwable -> L36
    L38:
        LinearLayout r11 = new LinearLayout(getContext());
        r11.setOrientation(0);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-1, 25);
        r11.setLayoutParams(r12);
        int r13 = 0;
    L40:
        if (r13 >= this.f52594b) goto L42;
        ProgressBar r14 = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
        r14.setMax(100);
        r14.setProgress(0);
        r14.setProgressDrawable(getSegmentLayerDrawable());
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(0, 20, 1.0f);
        int r16 = this.f52596d / 2;
        r15.leftMargin = r16;
        r15.rightMargin = r16;
        r14.setLayoutParams(r15);
        r11.addView(r14);
        this.f52601i.add(r14);
        r13 = r13 + 1;
        goto L40
    L42:
        int r17 = this.f52595c;
        if (r17 != 1) goto L45;
        setPadding(15, 10, 15, 25);
        addView(this.f52602j);
        addView(r11);
        return;
    L45:
        if (r17 != 2) goto L47;
        setPadding(15, 0, 15, 25);
        r12.gravity = 16;
        r12.weight = 1.0f;
        addView(r11);
        addView(this.f52602j);
        return;
    L47:
        addView(r11);
        return;
    L36:
        th = move-exception;
        q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        goto L38
    L27:
        if (r6 != 2) goto L49;
        this.f52602j.setGravity(16);
        TextView r18 = this.f52602j;
        int r19 = this.f52596d / 2;
        r18.setPadding(r19, 0, r19, 0);
        goto L49
    L12:
        if (this.f52604l == false) goto L14;
        String r20 = "正在播放第%s个，共%s个视频";
    L15:
        this.f52603k = r20;
        goto L24
    L14:
        r20 = "The %s is playing, %s videos.";
        goto L15
    L16:
        if (r3 != 2) goto L24;
        setOrientation(0);
        if (TextUtils.isEmpty(this.f52603k) == false) goto L24;
        if (this.f52604l == false) goto L22;
        String r21 = "广告 %s/%s";
    L23:
        this.f52603k = r21;
        goto L24
    L22:
        r21 = "ADS %s/%s";
    L5:
        th = move-exception;
        q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        goto L7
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
        r3.setCornerRadius(this.f52597e);
        r3.setColor(this.f52599g);
        GradientDrawable r4 = new GradientDrawable();
        r4.setShape(0);
        r4.setCornerRadius(this.f52597e);
        r4.setColor(this.f52600h);
        LayerDrawable r5 = new LayerDrawable(new Drawable[]{r3, new ScaleDrawable(r4, 3, 1.0f, -1.0f)});
        r5.setId(0, R.id.background);
        r5.setId(1, R.id.progress);
        return r5;
    }

    public void dismiss() {
        AlphaAnimation r3 = new AlphaAnimation(1.0f, 0.0f);
        r3.setDuration(1000);
        r3.setAnimationListener(new a(this));
        startAnimation(r3);
    }

    public void init(int r3, int r4) {
        this.f52594b = r3;
        this.f52595c = r4;
        a();
    }

    public void setIndicatorText(String r3) {
        this.f52603k = r3;
    }

    public void setProgress(int r3, int r4) {
    L8:
        th = move-exception;
        q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        return;
    L3:
        if (this.f52601i.isEmpty() == false) goto L6;
        return;
    L6:
        if (r4 >= this.f52601i.size()) goto L10;
        this.f52601i.get(r4).setProgress(r3);     // Catch: Throwable -> L8
    L10:
        int r5 = r4 + 1;     // Catch: Throwable -> L8
        if (r5 <= this.f52598f) goto L21;
        this.f52598f = r5;     // Catch: Throwable -> L8
        TextView r6 = this.f52602j;     // Catch: Throwable -> L8
        if (r6 == null) goto L22;
        r6.setText(a(r5));     // Catch: Throwable -> L8
        return;
    L22:
        return;
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout, com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void setXmlData(Map<String, Object> r3) {
        if (r3 != null) goto L19;
        return;
    L19:
        this.f52594b = Integer.parseInt(String.valueOf(r3.get("count")));     // Catch: Throwable -> L8
    L17:
        this.f52595c = Integer.parseInt(String.valueOf(r3.get("style")));     // Catch: Throwable -> L13
    L15:
        init(this.f52594b, this.f52595c);
        return;
    L13:
        th = move-exception;
        q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        this.f52595c = 0;
    L8:
        th = move-exception;
        q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        this.f52594b = 1;
        goto L17
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout, com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void updateBindData(String r4, Object r5) {
        int r3 = 0;
        if (r4.contains("percent") == false) goto L5;
        int r6 = Integer.parseInt(r5.toString());
    L7:
        if (r4.contains("Index") == false) goto L9;
        r3 = Integer.parseInt(r5.toString());
    L9:
        setProgress(r6, r3);
        return;
    L5:
        r6 = 0;
        goto L7
    }

    public void init(int r3, int r4, int r5, int r6) {
        this.f52594b = r3;
        this.f52595c = r4;
        this.f52600h = r5;
        this.f52599g = r6;
        a();
    }

    public void init(int r3, int r4, int r5, int r6, int r7, int r8) {
        this.f52594b = r3;
        this.f52595c = r4;
        this.f52600h = r5;
        this.f52599g = r6;
        this.f52596d = r7;
        this.f52597e = r8;
        a();
    }

    private StringBuilder a(int r5) {
        StringBuilder r3 = new StringBuilder();
        r3.append(String.format(this.f52603k, new Object[]{Integer.valueOf(r5), Integer.valueOf(this.f52594b)}));     // Catch: Throwable -> L5
        return r3;
    L5:
        th = move-exception;
        r3.append(this.f52594b);
        r3.append("videos, the");
        r3.append(r5);
        r3.append(" is playing.");
        q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        return r3;
    }
}
