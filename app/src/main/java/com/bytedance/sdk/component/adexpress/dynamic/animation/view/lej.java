package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.internal.view.SupportMenu;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.dvi;
import com.bytedance.sdk.component.adexpress.dynamic.sh.no;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    private int jdl;
    Path lej;
    Path nf;
    Paint qam;
    private int sh;
    private int wc;

    public lej() {
        this.nf = new Path();
        this.lej = new Path();
        Paint r3 = new Paint();
        this.qam = r3;
        r3.setAntiAlias(true);
    }

    public void qam(Canvas r26, IAnimation r27, View r28) {
        if (r27.getRippleValue() == 0.0f) goto L21;
        if (com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej() == null) goto L19;
        String r4 = "";
        String r5 = (String) r28.getTag(2097610712);     // Catch: Exception -> L12
        float[] r3 = no.nf(r5);     // Catch: Exception -> L10
    L15:
        if (r5.startsWith("#") == false) goto L17;
        this.qam.setColor(Color.parseColor(r5));
        this.qam.setAlpha(90);
        goto L19
    L17:
        if (r3 == null) goto L19;
        this.qam.setColor(com.bytedance.sdk.component.adexpress.sh.no.qam(r3[3] * (1.0f - r27.getRippleValue()), r3[0] / 256.0f, r3[1] / 256.0f, r3[2] / 256.0f));
    L10:
        e = e;
        r4 = r5;
    L13:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6EmUuMsgQqzZ4mWQ9JK", "euAkmAKoYMiOfcVcnAGlOg==", "VOAJhwKr", 42);
        r3 = null;
        r5 = r4;
    L12:
        e = e;
    L19:
        ((ViewGroup) r28.getParent()).setClipChildren(true);
        int r6 = this.sh;
        int r7 = this.jdl;
        r26.drawCircle(r6, r7, (Math.min(r6, r7) * 2) * r27.getRippleValue(), this.qam);
    L21:
        if (r27.getShineValue() == 0.0f) goto L40;
        if (r28.getParent() == null) goto L26;
        ((ViewGroup) r28.getParent()).setClipChildren(true);
    L26:
        if (r28.getParent().getParent() == null) goto L28;
        ((ViewGroup) r28.getParent().getParent()).setClipChildren(true);
    L28:
        this.nf.reset();
        int r8 = ((Integer) r28.getTag(2097610711)).intValue();     // Catch: Exception -> L31
    L33:
        if (r8 < 0) goto L40;
        int r9 = ((int) ((((this.sh * 4) + (r8 * 2)) + (this.jdl * 2)) * r27.getShineValue())) - ((this.jdl * 2) + r8);
        float r10 = r9;
        int r11 = this.jdl;
        this.qam.setShader(new LinearGradient(r10, 0.0f, ((r8 + r11) / 2) + r9, r11 / 2, new int[]{Color.parseColor("#20ffffff"), Color.parseColor("#60ffffff"), Color.parseColor("#65ffffff")}, null, Shader.TileMode.MIRROR));
        this.qam.setStrokeWidth(this.sh * 2);
        Path r12 = this.lej;
        if (r12 == null) goto L37;
        r26.clipPath(r12, Region.Op.INTERSECT);
    L37:
        int r13 = r9 + r8;
        int r14 = this.jdl;
        r26.drawLine(r10, 0.0f, r13 + r14, r14, this.qam);
    L31:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6EmUuMsgQqzZ4mWQ9JK", "euAkmAKoYMiOfcVcnAGlOg==", "VOAJhwKr", 67);
        r8 = 0;
    L40:
        if (r27.getMarqueeValue() != 0.0f) goto L49;
        return;
    L49:
        int r15 = ((Integer) r28.getTag(2097610709)).intValue();     // Catch: Exception -> L44
    L46:
        if (r15 < 0) goto L58;
        this.nf.reset();
        this.nf.moveTo(0.0f, 0.0f);
        this.nf.lineTo(this.sh * 2, 0.0f);
        this.nf.lineTo(this.sh * 2, this.jdl * 2);
        this.nf.lineTo(0.0f, this.jdl * 2);
        this.nf.lineTo(0.0f, 0.0f);
        this.qam.setShader(new LinearGradient(0.0f, 0.0f, this.sh * 2, this.jdl * 2, new int[]{(int) (r27.getMarqueeValue() * (-65536.0f)), (int) ((1.0f - r27.getMarqueeValue()) * (-65536.0f))}, null, Shader.TileMode.CLAMP));
        this.qam.setColor(SupportMenu.CATEGORY_MASK);
        this.qam.setStyle(Paint.Style.STROKE);
        this.qam.setStrokeWidth(r15);
        r26.drawPath(this.nf, this.qam);
        return;
    L58:
        return;
    L44:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6EmUuMsgQqzZ4mWQ9JK", "euAkmAKoYMiOfcVcnAGlOg==", "VOAJhwKr", 89);
        r15 = 0;
        goto L46
    }

    public void qam(View r5, float r6) {
        ViewGroup.LayoutParams r3 = r5.getLayoutParams();
        int r4 = this.wc;
        int r7 = (int) (r4 * r6);
        r3.width = r7;
        r5.setTranslationX((r4 - r7) / 2);
        if ((r5 instanceof dvi) == false) goto L8;
        int r8 = 0;
    L5:
        ViewGroup r9 = (ViewGroup) r5;
        if (r8 >= r9.getChildCount()) goto L8;
        r9.getChildAt(r8).setTranslationX((-(this.wc - r3.width)) / 2);
        r8 = r8 + 1;
    L8:
        r5.setLayoutParams(r3);
    }

    public void qam(View r6, int r7, int r8) {
        this.sh = r7 / 2;
        this.jdl = r8 / 2;
        String r3 = "";
        if (this.wc != 0) goto L25;
        if (r6.getLayoutParams().width <= 0) goto L25;
        this.wc = r6.getLayoutParams().width;
    L25:
        String r4 = (String) r6.getTag(2097610710);     // Catch: Exception -> L13
        this.lej.addRoundRect(new RectF(0.0f, 0.0f, r7, r8), r8 / 2, r8 / 2, Path.Direction.CW);     // Catch: Exception -> L11
    L16:
        if ("right".equals(r4) == false) goto L20;
        r6.setPivotX(this.sh * 2);
        r6.setPivotY(this.jdl);
        return;
    L20:
        if ("left".equals(r4) == false) goto L23;
        r6.setPivotX(0.0f);
        r6.setPivotY(this.jdl);
        return;
    L23:
        r6.setPivotX(this.sh);
        r6.setPivotY(this.jdl);
        return;
    L11:
        e = e;
        r3 = r4;
    L14:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6EmUuMsgQqzZ4mWQ9JK", "euAkmAKoYMiOfcVcnAGlOg==", "VOAenBm5Ss+BRNBYiA==", 136);
        r4 = r3;
    L13:
        e = e;
        goto L14
    }
}
