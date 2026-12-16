package com.bytedance.sdk.component.adexpress.wc;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.bytedance.sdk.component.utils.xb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends TextSwitcher implements ViewSwitcher.ViewFactory, xb.qam {
    private Handler cd;
    private int dvi;
    private Context jdl;
    private int lej;
    private int mug;
    private List<String> nf;
    private int nih;
    private int no;
    private int oe;
    Animation.AnimationListener qam;
    private int qgq;
    private final int sh;
    private TextView wc;
    private float xi;

    public qam(Context r3, int r4, float r5, int r6, int r7) {
        super(r3);
        this.nf = new ArrayList();
        this.lej = 0;
        this.sh = 1;
        this.cd = new xb(Looper.getMainLooper(), this);
        this.qam = new AnonymousClass1(this);
        this.jdl = r3;
        this.qgq = r4;
        this.xi = r5;
        this.nih = r6;
        this.mug = r7;
        lej();
    }

    private void lej() {
        setFactory(this);
    }

    static /* synthetic */ TextView qam(qam r3) {
        return r3.wc;
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView r3 = new TextView(getContext());
        this.wc = r3;
        r3.setTextColor(this.qgq);
        this.wc.setTextSize(this.xi);
        this.wc.setMaxLines(this.nih);
        this.wc.setTextAlignment(this.mug);
        return this.wc;
    }

    public void nf() {
        List<String> r3 = this.nf;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.size() <= 0) goto L11;
        int r4 = this.lej;
        this.lej = r4 + 1;
        this.dvi = r4;
        setText(this.nf.get(r4));
        if (this.lej <= (this.nf.size() - 1)) goto L12;
        this.lej = 0;
        return;
    L12:
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.cd.sendEmptyMessageDelayed(1, this.no);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.cd.removeMessages(1);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r6, int r7) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(com.bytedance.sdk.component.adexpress.dynamic.jdl.dvi.nf(this.nf.get(this.dvi), this.xi, false)[0], 1073741824), r6);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+zoRN0kk=", "euAkmAKoYMiOftJFmA==", "VOAAkAKvfNWF", 182);
        super.onMeasure(r6, r7);
    }

    public void setAnimationDuration(int r3) {
        this.no = r3;
    }

    public void setAnimationText(List<String> r3) {
        this.nf = r3;
    }

    public void setAnimationType(int r3) {
        this.oe = r3;
    }

    public void setMaxLines(int r3) {
        this.nih = r3;
    }

    public void setTextColor(int r3) {
        this.qgq = r3;
    }

    public void setTextSize(float r3) {
        this.xi = r3;
    }

    public void qam() {
        int r3 = this.oe;
        if (r3 != 1) goto L5;
        setInAnimation(getContext(), com.bytedance.sdk.component.utils.ev.no(this.jdl, "tt_text_animation_y_in"));
        setOutAnimation(getContext(), com.bytedance.sdk.component.utils.ev.no(this.jdl, "tt_text_animation_y_out"));
    L7:
        this.cd.sendEmptyMessage(1);
        return;
    L5:
        if (r3 != 0) goto L7;
        setInAnimation(getContext(), com.bytedance.sdk.component.utils.ev.no(this.jdl, "tt_text_animation_x_in"));
        setOutAnimation(getContext(), com.bytedance.sdk.component.utils.ev.no(this.jdl, "tt_text_animation_x_in"));
        getInAnimation().setInterpolator(new LinearInterpolator());
        getOutAnimation().setInterpolator(new LinearInterpolator());
        getInAnimation().setAnimationListener(this.qam);
        getOutAnimation().setAnimationListener(this.qam);
        goto L7
    }

    @Override // com.bytedance.sdk.component.utils.xb.qam
    public void qam(Message r4) {
        if (r4.what == 1) goto L5;
        return;
    L5:
        nf();
        this.cd.sendEmptyMessageDelayed(1, this.no);
    }
}
