package com.mbridge.msdk.video.dynview.wrapper;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.MBFrameLayout;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBTextView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeFramLayout;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.video.dynview.widget.MBridgeRelativeLayout;
import com.mbridge.msdk.video.module.MBridgeClickCTAView;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f57655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f57657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f57658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f57659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f57660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f57661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f57662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f57663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f57664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f57665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f57666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f57667m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f57668n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f57669o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f57670p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f57671q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f57672r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f57673s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f57674t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f57675u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f57676v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f57677w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f57678x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f57679y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f57680z;

    class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f57681a;

        a(b r3) {
            this.f57681a = r3;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r3) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r3) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r3) {
        }
    }

    public b() {
        this.f57655a = "mbridge_top_play_bg";
        this.f57656b = "mbridge_top_finger_bg";
        this.f57657c = "mbridge_bottom_play_bg";
        this.f57658d = "mbridge_bottom_finger_bg";
        this.f57659e = "mbridge_tv_count";
        this.f57660f = "mbridge_sound_switch";
        this.f57661g = "mbridge_top_control";
        this.f57662h = "mbridge_tv_title";
        this.f57663i = "mbridge_tv_desc";
        this.f57664j = "mbridge_tv_install";
        this.f57665k = "mbridge_sv_starlevel";
        this.f57666l = "mbridge_sv_heat_count_level";
        this.f57667m = "mbridge_tv_cta";
        this.f57668n = "mbridge_native_ec_controller";
        this.f57669o = "mbridge_reward_shape_choice_rl";
        this.f57670p = "#FFFFFF";
        this.f57671q = "#FF000000";
        this.f57672r = "#40000000";
        this.f57673s = "#CAEF79";
        this.f57674t = "#2196F3";
        this.f57675u = "#402196F3";
        this.f57676v = "#8FC31F";
        this.f57677w = "#03A9F4";
        this.f57678x = "#FF89C120";
        this.f57679y = "#FF2BAE5D";
        this.f57680z = false;
    }

    public void a(View r3, com.mbridge.msdk.video.dynview.c r4) {
    }

    public void b(View r11, com.mbridge.msdk.video.dynview.c r12) {
        if (r11 == null) goto L30;
        if (r12 == null) goto L31;
        Context r3 = r11.getContext();
        if (r3 != null) goto L7;
        return;
    L7:
        if (r12.h() != 1) goto L15;
        int r4 = i0.a(r3, this.f57669o, "drawable");
        r11.setBackground(r3.getResources().getDrawable(r4));
        TextView r5 = (TextView) r11.findViewById(b(this.f57662h));
        if (r5 == null) goto L11;
        r5.setTextColor(Color.parseColor(this.f57671q));
    L11:
        TextView r6 = (TextView) r11.findViewById(b(this.f57663i));
        if (r6 == null) goto L14;
        r6.setTextColor(Color.parseColor(this.f57671q));
    L14:
        int r7 = v0.a(r3, 2.0f);
    L16:
        int r8 = v0.a(r3, 8.0f);
        View r9 = r11.findViewById(b(this.f57664j));
        if (r9 == null) goto L27;
        if (r12.i() == null) goto L24;
        if ((r12.i() instanceof MBridgeClickCTAView) == false) goto L24;
        ObjectAnimator r10 = new com.mbridge.msdk.video.dynview.ui.b().a(r9);
        ((MBridgeClickCTAView) r12.i()).setObjectAnimator(r10);
    L24:
        if ((r9 instanceof TextView) == false) goto L27;
        TextView r13 = (TextView) r9;
        r13.setTextColor(Color.parseColor(this.f57670p));
        r13.setTextSize(15.0f);
        String r14 = this.f57676v;
        String r15 = this.f57673s;
        com.mbridge.msdk.video.dynview.util.drawable.a.a(r13, 1.0f, 5.0f, r15, new String[]{r14, r15}, GradientDrawable.Orientation.LEFT_RIGHT);
    L27:
        if (r11.getLayoutParams() != null) goto L33;
        RelativeLayout.LayoutParams r16 = new RelativeLayout.LayoutParams(-2, -2);
        r16.setMargins(r7, r7, r7, r8);
        r16.height = v0.a(r3, 60.0f);
        r11.setLayoutParams(r16);
        return;
    L33:
        return;
    L15:
        r7 = v0.a(r3, 10.0f);
        r11.getBackground().setAlpha(100);
        goto L16
    L31:
        return;
    }

    public void a(View r7, Map<String, Object> r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        if ((r7 instanceof MBridgeFramLayout) == false) goto L34;
        MBridgeFramLayout r3 = (MBridgeFramLayout) r7;
        AnimatorSet r4 = new AnimatorSet();
        if (r7.getContext() == null) goto L35;
        if (r8 == null) goto L12;
        if (r8.containsKey("is_dy_success") == false) goto L12;
        this.f57680z = ((Boolean) r8.get("is_dy_success")).booleanValue();
    L12:
        if (this.f57680z == false) goto L14;
        ImageView r9 = (ImageView) r7.findViewById(a(this.f57655a));
        ImageView r5 = (ImageView) r7.findViewById(a(this.f57656b));
        ImageView r6 = (ImageView) r7.findViewById(a(this.f57657c));
        ImageView r10 = (ImageView) r7.findViewById(a(this.f57658d));
    L15:
        ObjectAnimator r11 = null;
        if (r9 == null) goto L18;
        ObjectAnimator r12 = new com.mbridge.msdk.video.dynview.ui.b().b(r9);
    L19:
        if (r5 == null) goto L21;
        ObjectAnimator r13 = new com.mbridge.msdk.video.dynview.ui.b().c(r5);
    L22:
        if (r6 == null) goto L24;
        ObjectAnimator r14 = new com.mbridge.msdk.video.dynview.ui.b().b(r6);
    L25:
        if (r10 == null) goto L27;
        r11 = new com.mbridge.msdk.video.dynview.ui.b().c(r10);
    L27:
        if (r12 == null) goto L36;
        if (r14 == null) goto L37;
        if (r13 == null) goto L38;
        if (r11 == null) goto L39;
        r4.playTogether(new Animator[]{r12, r14, r13, r11});
        r3.setAnimatorSet(r4);
        return;
    L39:
        return;
    L38:
        return;
    L37:
        return;
    L36:
        return;
    L24:
        r14 = null;
        goto L25
    L21:
        r13 = null;
        goto L22
    L18:
        r12 = null;
        goto L19
    L14:
        r9 = (ImageView) r7.findViewById(b(this.f57655a));
        r5 = (ImageView) r7.findViewById(b(this.f57656b));
        r6 = (ImageView) r7.findViewById(b(this.f57657c));
        r10 = (ImageView) r7.findViewById(b(this.f57658d));
        goto L15
    L35:
        return;
    }

    public void a(View r9, com.mbridge.msdk.video.dynview.c r10, Map<String, Object> r11) {
        if (r9 == null) goto L4;
        Context r3 = r9.getContext();
    L5:
        if (r3 == null) goto L46;
        if (r10 != null) goto L9;
        return;
    L9:
        if (r11 != null) goto L11;
    L16:
        TextView r12 = (TextView) r9.findViewById(b(this.f57659e));
        TextView r4 = (TextView) r9.findViewById(b("mbridge_reward_click_tv"));
    L17:
        if (r12 == null) goto L19;
        r12.setBackgroundResource(i0.a(r3, "mbridge_reward_shape_progress", "drawable"));
        r12.setTextColor(Color.parseColor(this.f57670p));
        r12.setTextSize(11.0f);
    L19:
        if (r4 == null) goto L26;
        r4.setTextSize(20.0f);
        if ((r4 instanceof MBridgeTextView) == false) goto L24;
        ((MBridgeTextView) r4).setObjectAnimator(new com.mbridge.msdk.video.dynview.ui.b().a(r4));
    L24:
        if ((r4 instanceof MBTextView) == false) goto L26;
        ((MBTextView) r4).setAnimator(new com.mbridge.msdk.video.dynview.ui.b().a(r4));
    L26:
        String r13 = this.f57671q;
        String r5 = this.f57673s;
        int r6 = r10.l();
        float r7 = 10.0f;
        float r8 = 1.0f;
        if (r6 != 302) goto L29;
        String r14 = this.f57674t;
        String r15 = this.f57677w;
        r13 = this.f57670p;
        r5 = this.f57675u;
    L33:
        float r16 = r7;
        String r17 = r5;
        float r18 = r16;
    L37:
        if (r4 == null) goto L40;
        r4.setTextColor(Color.parseColor(r13));
        float r19 = r8;
        com.mbridge.msdk.video.dynview.util.drawable.a.a(r4, r19, r18, r17, new String[]{r14, r15}, GradientDrawable.Orientation.LEFT_RIGHT);
    L40:
        if (r10.i() == null) goto L44;
        RelativeLayout.LayoutParams r110 = (RelativeLayout.LayoutParams) r10.i().getLayoutParams();
        if (r110 == null) goto L44;
        r110.setMargins(0, 0, 0, 0);
        r10.i().setLayoutParams(r110);
    L44:
        a(r9);
        return;
    L29:
        if (r6 != 802) goto L31;
        r14 = this.f57670p;
        r13 = this.f57671q;
        r8 = 0.5f;
        r17 = this.f57672r;
        r18 = 25.0f;
        r15 = r14;
        goto L37
    L31:
        if (r6 == 5002010) goto L34;
        r14 = this.f57676v;
        r15 = this.f57673s;
        r7 = 5.0f;
        goto L33
    L34:
        String r20 = this.f57676v;
        r13 = this.f57670p;
        r14 = r20;
        r15 = r14;
        r18 = 10.0f;
        r17 = r15;
        goto L37
    L11:
        if (r11.containsKey("is_dy_success") == false) goto L16;
        boolean r111 = ((Boolean) r11.get("is_dy_success")).booleanValue();
        this.f57680z = r111;
        if (r111 == false) goto L15;
        r12 = (TextView) r9.findViewById(a(this.f57659e));
        r4 = (TextView) r9.findViewById(a("mbridge_reward_click_tv"));
        goto L17
    L15:
        r12 = (TextView) r9.findViewById(b(this.f57659e));
        r4 = (TextView) r9.findViewById(b("mbridge_reward_click_tv"));
        goto L17
    L46:
        return;
    L4:
        r3 = null;
        goto L5
    }

    public void b(View r10, com.mbridge.msdk.video.dynview.c r11, Map<String, Object> r12) {
        if (r10 == null) goto L54;
        if (r11 == null) goto L55;
        Context r3 = r10.getContext();
        if (r3 == null) goto L50;
        if (r12 == null) goto L11;
        if (r12.containsKey("is_dy_success") == false) goto L11;
        this.f57680z = ((Boolean) r12.get("is_dy_success")).booleanValue();
    L11:
        if (this.f57680z == false) goto L13;
        LinearLayout r13 = (LinearLayout) r10.findViewById(a(this.f57665k));
        View r4 = r10.findViewById(a(this.f57667m));
    L15:
        if (r13 != null) goto L17;
    L22:
        if (r13 != null) goto L24;
    L26:
        a(r3, r10, r11);
        if (r4 == null) goto L50;
        if ((r4 instanceof TextView) == false) goto L52;
        TextView r14 = (TextView) r4;
        r14.setTextColor(Color.parseColor(this.f57670p));
        r14.setTextSize(22.0f);
        String[] r5 = {this.f57678x, this.f57679y};
        if (r11.l() != 1302) goto L33;
        int r15 = 25;
    L34:
        com.mbridge.msdk.video.dynview.util.drawable.a.a(r4, 1.0f, r15, this.f57673s, r5, GradientDrawable.Orientation.LEFT_RIGHT);
        goto L52
    L33:
        r15 = 5;
    L52:
        AnimatorSet r16 = new AnimatorSet();     // Catch: Exception -> L38
        r16.playTogether(new Animator[]{new com.mbridge.msdk.video.dynview.ui.b().a(r4)});     // Catch: Exception -> L38
        r16.addListener(new a(this));     // Catch: Exception -> L38
        if ((r10 instanceof MBFrameLayout) == false) goto L41;
        ((MBFrameLayout) r10).setAnimator(r16);     // Catch: Exception -> L38
    L41:
        if ((r10 instanceof MBridgeFramLayout) == false) goto L44;
        ((MBridgeFramLayout) r10).setAnimatorSet(r16);     // Catch: Exception -> L38
    L44:
        if ((r10 instanceof MBridgeRelativeLayout) == false) goto L50;
        ((MBridgeRelativeLayout) r10).setAnimatorSet(r16);     // Catch: Exception -> L38
    L38:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L50;
        e.printStackTrace();
        goto L50
    L24:
        if ((r13 instanceof MBStarLevelLayoutView) == false) goto L26;
        r13.setOrientation(0);
        goto L26
    L17:
        if ((r13 instanceof MBridgeLevelLayoutView) == false) goto L22;
        if (r11.h() != 1) goto L21;
        r13.setOrientation(1);
        goto L22
    L21:
        r13.setOrientation(0);
        goto L22
    L13:
        r13 = (LinearLayout) r10.findViewById(b(this.f57665k));
        r4 = r10.findViewById(b(this.f57667m));
    L50:
        new com.mbridge.msdk.video.dynview.ui.b().a(r10, 500);
        return;
    L55:
        return;
    }

    public int b(String r3) {
        return i0.a(com.mbridge.msdk.foundation.controller.c.n().d(), r3, "id");
    }

    private void a(View r4) {
        if (this.f57680z == false) goto L5;
        RelativeLayout r5 = (RelativeLayout) r4.findViewById(a(this.f57661g));
    L6:
        if (r5 != null) goto L8;
        return;
    L8:
        if (com.mbridge.msdk.video.dynview.constant.a.f57462a == 0) goto L10;
    L16:
        r5.setVisibility(4);
        AlphaAnimation r3 = new AlphaAnimation(0.0f, 100.0f);
        r3.setDuration(200);
        r5.startAnimation(r3);
        r5.setVisibility(0);
        return;
    L10:
        if (com.mbridge.msdk.video.dynview.constant.a.f57463b != 0) goto L16;
        if (com.mbridge.msdk.video.dynview.constant.a.f57464c != 0) goto L16;
        if (com.mbridge.msdk.video.dynview.constant.a.f57465d != 0) goto L16;
        return;
    L5:
        r5 = (RelativeLayout) r4.findViewById(b(this.f57661g));
        goto L6
    }

    private void a(Context r5, View r6, com.mbridge.msdk.video.dynview.c r7) {
        RelativeLayout r8 = (RelativeLayout) r6.findViewById(b(this.f57668n));
        if (r8 != null) goto L5;
        return;
    L5:
        if ((r8.getLayoutParams() instanceof RelativeLayout.LayoutParams) == false) goto L8;
        RelativeLayout.LayoutParams r9 = (RelativeLayout.LayoutParams) r8.getLayoutParams();
        int r10 = r9.leftMargin + com.mbridge.msdk.video.dynview.constant.a.f57462a;
        int r3 = r9.rightMargin + com.mbridge.msdk.video.dynview.constant.a.f57463b;
        r9.setMargins(r10, r9.topMargin + com.mbridge.msdk.video.dynview.constant.a.f57464c, r3, r9.bottomMargin + com.mbridge.msdk.video.dynview.constant.a.f57465d);
        r8.setLayoutParams(r9);
    L8:
        if ((r8.getLayoutParams() instanceof FrameLayout.LayoutParams) == false) goto L12;
        FrameLayout.LayoutParams r11 = (FrameLayout.LayoutParams) r8.getLayoutParams();
        int r12 = r11.leftMargin + com.mbridge.msdk.video.dynview.constant.a.f57462a;
        int r4 = r11.rightMargin + com.mbridge.msdk.video.dynview.constant.a.f57463b;
        r11.setMargins(r12, r11.topMargin + com.mbridge.msdk.video.dynview.constant.a.f57464c, r4, r11.bottomMargin + com.mbridge.msdk.video.dynview.constant.a.f57465d);
        r8.setLayoutParams(r11);
        return;
    }

    public int a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return -1;
    L5:
        return r3.hashCode();
    }
}
