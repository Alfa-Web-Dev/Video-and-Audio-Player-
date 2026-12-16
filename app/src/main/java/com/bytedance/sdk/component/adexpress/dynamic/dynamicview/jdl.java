package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jdl extends FrameLayout implements IAnimation, fj, ouv {
    private static final View.OnClickListener as = null;
    private static final View.OnTouchListener ev = null;
    private float bb;
    protected DynamicRootView cd;
    protected Context dvi;
    protected float jdl;
    private com.bytedance.sdk.component.utils.sks jgs;
    protected float lej;
    protected com.bytedance.sdk.component.adexpress.dynamic.sh.qgq mug;
    private float nf;
    protected int nih;
    protected int no;
    protected com.bytedance.sdk.component.adexpress.dynamic.sh.no oe;
    private float qam;
    protected int qgq;
    protected View qi;
    com.bytedance.sdk.component.adexpress.dynamic.animation.view.lej qz;
    protected boolean rmk;
    protected float sh;
    private float vpf;
    protected float wc;
    protected int xi;
    protected com.bytedance.sdk.component.adexpress.dynamic.animation.qam.nf xp;

    static {
        ev = new AnonymousClass2();
        as = new AnonymousClass3();
    }

    public jdl(Context r3, DynamicRootView r4, com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r5) {
        super(r3);
        this.dvi = r3;
        this.cd = r4;
        this.mug = r5;
        this.lej = r5.wc();
        this.sh = r5.no();
        this.jdl = r5.qgq();
        this.wc = r5.xi();
        this.xi = (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.lej);
        this.nih = (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.sh);
        this.no = (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.jdl);
        this.qgq = (int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.wc);
        com.bytedance.sdk.component.adexpress.dynamic.sh.no r6 = new com.bytedance.sdk.component.adexpress.dynamic.sh.no(r5.nih());
        this.oe = r6;
        if (r6.qz() <= 0) goto L11;
        this.no += this.oe.qz() * 2;
        this.qgq += this.oe.qz() * 2;
        this.xi -= this.oe.qz();
        this.nih -= this.oe.qz();
        List<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r7 = r5.dvi();
        if (r7 == null) goto L11;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qgq> r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L11;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r9 = r8.next();
        r9.lej(r9.wc() + com.bytedance.sdk.component.adexpress.sh.no.nf(this.dvi, this.oe.qz()));
        r9.sh(r9.no() + com.bytedance.sdk.component.adexpress.sh.no.nf(this.dvi, this.oe.qz()));
        r9.qam(com.bytedance.sdk.component.adexpress.sh.no.nf(this.dvi, this.oe.qz()));
        r9.nf(com.bytedance.sdk.component.adexpress.sh.no.nf(this.dvi, this.oe.qz()));
    L11:
        if (this.oe.cd() <= 0.0d) goto L13;
        boolean r10 = true;
    L14:
        this.rmk = r10;
        this.qz = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.lej();
        return;
    L13:
        r10 = false;
        goto L14
    }

    protected Drawable getBackgroundDrawable() {
        return qam(false, "");
    }

    public boolean getBeginInvisibleAndShow() {
        return this.rmk;
    }

    public int getClickArea() {
        return this.oe.xb();
    }

    protected GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.bytedance.sdk.component.adexpress.dynamic.wc.qam getDynamicClickListener() {
        return this.cd.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.qgq;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.sh.wc getDynamicLayoutBrickValue() {
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r3 = this.mug;
        if (r3 != null) goto L5;
        return null;
    L5:
        com.bytedance.sdk.component.adexpress.dynamic.sh.jdl r4 = r3.nih();
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.jdl();
    }

    public int getDynamicWidth() {
        return this.no;
    }

    public String getImageObjectFit() {
        return this.oe.cnh();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.bb;
    }

    protected Drawable getMutilBackgroundDrawable() {
        return new LayerDrawable(qam(nf(this.oe.fa().replaceAll("/\\*.*\\*/", ""))));
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61auWBWdJqhRWnLU8=", "XOs5uBaoYMuiS9RWiwOvPVXqCYcCq2jFjE8=", 394);
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.qam;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.nf;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.vpf;
    }

    public boolean jdl() {
        com.bytedance.sdk.component.adexpress.dynamic.sh.no r3 = this.oe;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.xb() == 0) goto L11;
        return true;
    L11:
        return false;
    }

    public boolean lej() {
        xi();
        wc();
        sh();
        return true;
    }

    protected void nf(@NonNull View r3) {
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r4 = this.mug;
        if (r4 == null) goto L10;
        com.bytedance.sdk.component.adexpress.dynamic.sh.wc r5 = r4.nih().jdl();
        if (r5 == null) goto L9;
        r3.setTag(2097610716, Boolean.valueOf(r5.cf()));
        return;
    L9:
        return;
    }

    public void no() {
        if (qgq() == false) goto L5;
        return;
    L5:
        View r3 = this.qi;
        if (r3 != null) goto L8;
        r3 = this;
    L8:
        this.xp = new com.bytedance.sdk.component.adexpress.dynamic.animation.qam.nf(r3, this.mug.nih().jdl().oud());
        post(new AnonymousClass1(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        no();
        qam();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        nf();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
        this.qz.qam(r3, this, this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.lej r7 = this.qz;
        View r8 = this.qi;
        if (r8 != null) goto L5;
        r8 = this;
    L5:
        r7.qam(r8, r3, r4);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r3) {
    }

    protected void qam(View r6) {
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L6
        r3.put("width", this.mug.qgq());     // Catch: JSONException -> L6
        r3.put("height", this.mug.xi());     // Catch: JSONException -> L6
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L8;
        r6.setTag(com.bytedance.sdk.component.adexpress.dynamic.qam.vpf, this.oe.il());     // Catch: JSONException -> L6
        r6.setTag(com.bytedance.sdk.component.adexpress.dynamic.qam.jgs, this.mug.nih().nf());     // Catch: JSONException -> L6
        r6.setTag(com.bytedance.sdk.component.adexpress.dynamic.qam.ev, this.mug.lej());     // Catch: JSONException -> L6
        r6.setTag(com.bytedance.sdk.component.adexpress.dynamic.qam.as, r3.toString());     // Catch: JSONException -> L6
        return;
    L8:
        r6.setTag(2097610717, this.oe.il());     // Catch: JSONException -> L6
        r6.setTag(2097610715, this.mug.nih().nf());     // Catch: JSONException -> L6
        r6.setTag(2097610714, this.mug.lej());     // Catch: JSONException -> L6
        r6.setTag(2097610713, r3.toString());     // Catch: JSONException -> L6
        int r4 = com.bytedance.sdk.component.adexpress.dynamic.nf.qam.qam(this.oe);     // Catch: JSONException -> L6
        if (r4 != 1) goto L15;
        r6.setTag(2097610707, new Pair(this.oe.gow(), Long.valueOf(this.oe.szh())));     // Catch: JSONException -> L6
        r6.setTag(2097610708, Integer.valueOf(r4));     // Catch: JSONException -> L6
        return;
    L15:
        return;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61auWBWdJqhRWnLU8=", "WuoptgyxZMiOftZa", 228);
    }

    protected boolean qgq() {
        com.bytedance.sdk.component.adexpress.dynamic.sh.qgq r3 = this.mug;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.nih() != null) goto L7;
        return true;
    L7:
        if (this.mug.nih().jdl() != null) goto L9;
        return true;
    L9:
        if (this.mug.nih().jdl().oud() == null) goto L17;
        return false;
    L17:
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float r3) {
        this.bb = r3;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float r3) {
        this.qam = r3;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float r3) {
        this.nf = r3;
        postInvalidate();
    }

    public void setShouldInvisible(boolean r3) {
        this.rmk = r3;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float r3) {
        this.vpf = r3;
        this.qz.qam(this, r3);
    }

    protected boolean sh() {
        View r3 = this.qi;
        View r4 = r3;
        if (r3 != null) goto L6;
        r4 = this;
    L6:
        if (jdl() == false) goto L8;
        View.OnTouchListener r5 = (View.OnTouchListener) getDynamicClickListener();
        View.OnClickListener r6 = (View.OnClickListener) getDynamicClickListener();
    L9:
        if (r5 == null) goto L18;
        if (r6 == null) goto L18;
        r4.setOnTouchListener(r5);
        r4.setOnClickListener(r6);
        int r7 = com.bytedance.sdk.component.adexpress.dynamic.nf.qam.qam(this.oe);
        if (r7 != 2) goto L14;
    L17:
        r4.setOnClickListener(as);
        goto L18
    L14:
        if (r7 == 3) goto L17;
        r4.setOnClickListener(r6);
    L18:
        qam(r4);
        nf(r4);
        return true;
    L8:
        r5 = ev;
        r6 = as;
        goto L9
    }

    public void wc() {
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(this.no, this.qgq);
        r3.topMargin = this.nih;
        int r4 = this.xi;
        r3.leftMargin = r4;
        r3.setMarginStart(r4);
        r3.setMarginEnd(r3.rightMargin);
        setLayoutParams(r3);
    }

    private List<String> nf(String r9) {
        ArrayList r3 = new ArrayList();
        int r4 = 0;
        int r5 = 0;
        boolean r6 = false;
        int r7 = 0;
    L4:
        if (r4 >= r9.length()) goto L15;
        if (r9.charAt(r4) != '(') goto L9;
        r5 = r5 + 1;
        r6 = true;
    L14:
        r4 = r4 + 1;
        goto L4
    L9:
        if (r9.charAt(r4) != ')') goto L14;
        r5 = r5 - 1;
        if (r5 != 0) goto L14;
        if (r6 == false) goto L14;
        int r8 = r4 + 1;
        r3.add(r9.substring(r7, r8));
        r7 = r8;
        r6 = false;
        goto L14
    L15:
        return r3;
    }

    public void nf() {
        com.bytedance.sdk.component.adexpress.dynamic.animation.qam.nf r3 = this.xp;
        if (r3 == null) goto L6;
        r3.nf();
        return;
    }

    protected Drawable qam(boolean r17, String r18) {
        if (TextUtils.isEmpty(this.oe.fa()) == false) goto L57;
    L28:
        GradientDrawable r3 = getDrawable();
        r3.setShape(0);
        float r4 = com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.oe.qi());
        r3.setCornerRadius(r4);
        if (r4 >= 1.0f) goto L43;
        float r5 = com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.oe.ssv());
        float r6 = com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.oe.fko());
        float r7 = com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.oe.kk());
        float r11 = com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.oe.fj());
        float[] r12 = new float[8];
        if (r5 <= 0.0f) goto L34;
        r12[0] = r5;
        r12[1] = r5;
    L34:
        if (r6 <= 0.0f) goto L37;
        r12[2] = r6;
        r12[3] = r6;
    L37:
        if (r7 <= 0.0f) goto L40;
        r12[4] = r7;
        r12[5] = r7;
    L40:
        if (r11 <= 0.0f) goto L42;
        r12[6] = r11;
        r12[7] = r11;
    L42:
        r3.setCornerRadii(r12);
    L43:
        if (r17 == false) goto L45;
        int r8 = Color.parseColor(r18);
    L46:
        r3.setColor(r8);
        if (this.oe.xp() <= 0.0f) goto L50;
        r3.setStroke((int) com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.oe.xp()), this.oe.rmk());
        return r3;
    L50:
        if (this.oe.qz() <= 0) goto L60;
        r3.setStroke(this.oe.qz(), this.oe.rmk());
        r3.setAlpha(50);
        if (TextUtils.equals(this.mug.nih().nf(), "video-vd") == false) goto L61;
        setLayerType(1, null);
        return new bb((int) r4, this.oe.qz());
    L61:
        return r3;
    L60:
        return r3;
    L45:
        r8 = this.oe.hvj();
        goto L46
    L57:
        String r9 = this.oe.fa();     // Catch: Exception -> L10
        String r10 = r9.substring(r9.indexOf("(") + 1, r9.length() - 1);     // Catch: Exception -> L10
        if (r10.contains("rgba") == true) goto L7;
    L12:
        String[] r13 = r10.split(", ");     // Catch: Exception -> L10
        int[] r14 = {com.bytedance.sdk.component.adexpress.dynamic.sh.no.qam(r13[1].substring(0, 7)), com.bytedance.sdk.component.adexpress.dynamic.sh.no.qam(r13[2].substring(0, 7))};     // Catch: Exception -> L10
    L9:
        int[] r15 = r14;
        String[] r16 = r13;
        double r19 = Double.parseDouble(r10.substring(r10.indexOf("linear-gradient(") + 1, r10.indexOf("deg")));     // Catch: Exception -> L20
        if (r19 > 225.0d) goto L17;
    L23:
        GradientDrawable r20 = qam(qam(r16[0]), r15);     // Catch: Exception -> L10
        r20.setShape(0);     // Catch: Exception -> L10
        r20.setCornerRadius(com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.oe.qi()));     // Catch: Exception -> L10
        return r20;
    L17:
        if (r19 >= 315.0d) goto L23;
        int r21 = r15[1];     // Catch: Exception -> L20
        r15[1] = r15[0];     // Catch: Exception -> L20
        r15[0] = r21;     // Catch: Exception -> L20
    L20:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61auWBWdJqhRWnLU8=", "XOs5twK/YsCSRcJTiDWyKUzvL5kG", 309);     // Catch: Exception -> L10
        goto L23
    L7:
        if (r10.contains("%") == false) goto L12;
        r13 = new String[]{r10.substring(0, r10.indexOf(",")).trim(), r10.substring(r10.indexOf(",") + 1, r10.indexOf("%") + 1).trim(), r10.substring(r10.indexOf("%") + 2).trim()};     // Catch: Exception -> L10
        r14 = new int[]{com.bytedance.sdk.component.adexpress.dynamic.sh.no.qam(r13[1]), com.bytedance.sdk.component.adexpress.dynamic.sh.no.qam(r13[2])};     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61auWBWdJqhRWnLU8=", "XOs5twK/YsCSRcJTiDWyKUzvL5kG", 317);
        Drawable r22 = getMutilBackgroundDrawable();
        if (r22 == null) goto L28;
        return r22;
    }

    protected nf qam(Bitmap r3) {
        return new qam(r3, null);
    }

    private Drawable[] qam(List<String> r11) {
        Drawable[] r3 = new Drawable[r11.size()];
        int r4 = 0;
    L4:
        if (r4 >= r11.size()) goto L12;
        String r5 = r11.get(r4);
        if (r5.contains("linear-gradient") == false) goto L11;
        String[] r6 = r5.substring(r5.indexOf("(") + 1, r5.length() - 1).split(", ");
        int r7 = r6.length - 1;
        int[] r8 = new int[r7];
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L10;
        int r10 = r9 + 1;
        r8[r9] = com.bytedance.sdk.component.adexpress.dynamic.sh.no.qam(r6[r10].substring(0, 7));
        r9 = r10;
        goto L8
    L10:
        GradientDrawable r12 = qam(qam(r6[0]), r8);
        r12.setShape(0);
        r12.setCornerRadius(com.bytedance.sdk.component.adexpress.sh.no.qam(this.dvi, this.oe.qi()));
        r3[(r11.size() - 1) - r4] = r12;
    L11:
        r4 = r4 + 1;
        goto L4
    L12:
        return r3;
    }

    protected GradientDrawable qam(GradientDrawable.Orientation r3, @ColorInt int[] r4) {
        if (r4 == null) goto L13;
        if (r4.length == 0) goto L13;
        if (r4.length != 1) goto L11;
        GradientDrawable r5 = new GradientDrawable();
        r5.setColor(r4[0]);
        return r5;
    L11:
        return new GradientDrawable(r3, r4);
    L13:
        return new GradientDrawable();
    }

    protected GradientDrawable.Orientation qam(String r5) {
        int r6 = (int) Float.parseFloat(r5.substring(0, r5.length() - 3));     // Catch: Exception -> L6
        if (r6 > 90) goto L9;
        return GradientDrawable.Orientation.LEFT_RIGHT;
    L9:
        if (r6 > 180) goto L13;
        return GradientDrawable.Orientation.TOP_BOTTOM;
    L13:
        if (r6 > 270) goto L17;
        return GradientDrawable.Orientation.RIGHT_LEFT;
    L17:
        return GradientDrawable.Orientation.BOTTOM_TOP;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61auWBWdJqhRWnLU8=", "XOs5uhG1fcaUQ9hT", 473);
        return GradientDrawable.Orientation.LEFT_RIGHT;
    }

    private void qam() {
        if (isShown() == false) goto L26;
        int r3 = com.bytedance.sdk.component.adexpress.dynamic.nf.qam.qam(this.oe);
        if (r3 != 2) goto L15;
        if (this.jgs != null) goto L10;
        this.jgs = new com.bytedance.sdk.component.utils.sks(getContext().getApplicationContext(), 1);
    L10:
        new AnonymousClass4(this);
        com.bytedance.sdk.component.adexpress.nf.mug r4 = this.cd.getRenderRequest();
        if (r4 == null) goto L23;
        r4.qi();
        r4.jgs();
        r4.bb();
        return;
    L23:
        return;
    L15:
        if (r3 == 3) goto L17;
        return;
    L17:
        if (this.jgs != null) goto L19;
        this.jgs = new com.bytedance.sdk.component.utils.sks(getContext().getApplicationContext(), 2);
    L19:
        new AnonymousClass5(this);
        com.bytedance.sdk.component.adexpress.nf.mug r5 = this.cd.getRenderRequest();
        if (r5 == null) goto L25;
        r5.xp();
        r5.ev();
        r5.qz();
        r5.vpf();
        return;
    L25:
        return;
    }
}
