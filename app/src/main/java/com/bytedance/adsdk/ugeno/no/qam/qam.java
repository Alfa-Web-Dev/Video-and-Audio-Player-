package com.bytedance.adsdk.ugeno.no.qam;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.internal.view.SupportMenu;
import com.bytedance.adsdk.ugeno.no.sh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qam extends LinearLayout {
    private float dvi;
    private int jdl;
    protected int lej;
    protected int nf;
    private float nih;
    private int no;
    private String oe;
    protected Context qam;
    private boolean qgq;
    private List<View> sh;
    private int wc;
    private int xi;

    public qam(Context r3) {
        super(r3);
        this.jdl = SupportMenu.CATEGORY_MASK;
        this.wc = -16776961;
        this.no = 5;
        this.nf = 40;
        this.lej = 20;
        this.oe = "row";
        this.qam = r3;
        this.sh = new ArrayList();
        setOrientation(0);
    }

    static /* synthetic */ void qam(qam r3) {
        r3.sh();
    }

    private void sh() {
        FrameLayout r3 = (FrameLayout) getParent();
        if (r3 != null) goto L5;
        return;
    L5:
        float r4 = r3.getWidth();
        float r5 = r3.getHeight();
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) getLayoutParams();
        float r7 = getWidth();
        float r8 = getHeight();
        float r9 = this.dvi;
        r6.topMargin = (int) (((int) ((r5 * r9) / 100.0f)) - ((r8 * r9) / 100.0f));
        float r10 = this.nih;
        r6.leftMargin = (int) (((int) ((r4 * r10) / 100.0f)) - ((r7 * r10) / 100.0f));
        setLayoutParams(r6);
    }

    public int getSize() {
        return this.sh.size();
    }

    public void lej() {
        this.sh.clear();
        removeAllViews();
    }

    public abstract Drawable nf(int r3);

    public void nf() {
        View r3 = new View(getContext());
        r3.setClickable(false);
        if ((this instanceof nf) == false) goto L5;
        this.lej = this.nf;
    L5:
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(this.nf, this.lej);
        if (getOrientation() != 1) goto L8;
        int r5 = this.no;
        r4.topMargin = r5;
        r4.bottomMargin = r5;
    L9:
        addView(r3, r4);
        r3.setBackground(nf(this.wc));
        this.sh.add(r3);
        return;
    L8:
        int r6 = this.no;
        r4.leftMargin = r6;
        r4.rightMargin = r6;
        goto L9
    }

    public void setIndicatorDirection(String r3) {
        this.oe = r3;
        if (TextUtils.equals(r3, "column") == false) goto L6;
        setOrientation(1);
        return;
    L6:
        setOrientation(0);
    }

    public void setIndicatorHeight(int r3) {
        this.lej = r3;
    }

    public void setIndicatorWidth(int r3) {
        this.nf = r3;
    }

    public void setIndicatorX(float r3) {
        this.nih = r3;
    }

    public void setIndicatorY(float r3) {
        this.dvi = r3;
    }

    public void setLoop(boolean r3) {
        this.qgq = r3;
    }

    public void setSelectedColor(int r3) {
        this.jdl = r3;
    }

    public void setUnSelectedColor(int r3) {
        this.wc = r3;
    }

    public void qam(int r4, int r5) {
        Iterator<View> r3 = this.sh.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().setBackground(nf(this.wc));
        goto L4
    L6:
        if (r4 >= 0) goto L8;
    L10:
        r4 = 0;
    L12:
        if (this.sh.size() <= 0) goto L16;
        this.sh.get(r4).setBackground(nf(this.jdl));
        this.xi = r5;
        return;
    L16:
        return;
    L8:
        if (r4 >= this.sh.size()) goto L10;
        goto L10
    }

    public void qam() {
        post(new AnonymousClass1(this));
    }

    public void qam(int r7) {
        if ((this instanceof nf) == false) goto L5;
        this.lej = this.nf;
    L5:
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(this.nf, this.lej);
        if (getOrientation() != 1) goto L8;
        int r4 = this.no;
        r3.topMargin = r4;
        r3.bottomMargin = r4;
    L9:
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(this.nf, this.lej);
        if (getOrientation() != 1) goto L12;
        int r6 = this.no;
        r5.topMargin = r6;
        r5.bottomMargin = r6;
    L13:
        int r8 = sh.qam(this.qgq, this.xi, this.sh.size());
        int r9 = sh.qam(this.qgq, r7, this.sh.size());
        if (this.sh.size() != 0) goto L17;
        r9 = 0;
    L17:
        if (this.sh.isEmpty() == false) goto L19;
        return;
    L19:
        if (sh.qam(r8, this.sh) == true) goto L21;
        return;
    L21:
        if (sh.qam(r9, this.sh) == false) goto L26;
        this.sh.get(r8).setBackground(nf(this.wc));
        this.sh.get(r8).setLayoutParams(r5);
        this.sh.get(r9).setBackground(nf(this.jdl));
        this.sh.get(r9).setLayoutParams(r3);
        this.xi = r7;
        return;
    L26:
        return;
    L12:
        int r10 = this.no;
        r5.leftMargin = r10;
        r5.rightMargin = r10;
        goto L13
    L8:
        int r11 = this.no;
        r3.leftMargin = r11;
        r3.rightMargin = r11;
        goto L9
    }
}
