package com.bytedance.adsdk.nf.nf;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.adsdk.nf.lej;
import com.bytedance.adsdk.nf.lej.no;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private lej jdl;
    private final Map<String, Typeface> lej;
    private final Map<no<String>, Typeface> nf;
    private final no<String> qam;
    private final AssetManager sh;
    private String wc;

    public qam(Drawable.Callback r3, lej r4) {
        this.qam = new no();
        this.nf = new HashMap();
        this.lej = new HashMap();
        this.wc = ".ttf";
        this.jdl = r4;
        if ((r3 instanceof View) == true) goto L6;
        this.sh = null;
        return;
    L6:
        this.sh = ((View) r3).getContext().getAssets();
    }

    private Typeface nf(com.bytedance.adsdk.nf.lej.lej r6) {
        String r3 = r6.qam();
        Typeface r4 = this.lej.get(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        String r5 = r6.lej();
        String r7 = r6.nf();
        lej r8 = this.jdl;
        if (r8 == null) goto L10;
        Typeface r9 = r8.qam(r3, r5, r7);
        if (r9 != null) goto L11;
        r9 = this.jdl.qam(r3);
    L11:
        lej r10 = this.jdl;
        if (r10 == null) goto L22;
        if (r9 != null) goto L22;
        String r11 = r10.nf(r3, r5, r7);
        if (r11 != null) goto L17;
        r11 = this.jdl.nf(r3);
    L17:
        if (r11 == null) goto L22;
        r9 = Typeface.createFromAsset(this.sh, r11);     // Catch: Throwable -> L20
    L20:
        r9 = Typeface.DEFAULT;
    L22:
        if (r6.sh() != null) goto L24;
        if (r9 == null) goto L34;
    L30:
        this.lej.put(r3, r9);
        return r9;
    L34:
        r9 = Typeface.createFromAsset(this.sh, "fonts/" + r3 + this.wc);     // Catch: Throwable -> L29
    L29:
        r9 = Typeface.DEFAULT;
        goto L30
    L24:
        return r6.sh();
    L10:
        r9 = null;
        goto L11
    }

    public void qam(lej r3) {
        this.jdl = r3;
    }

    public void qam(String r3) {
        this.wc = r3;
    }

    public Typeface qam(com.bytedance.adsdk.nf.lej.lej r4) {
        this.qam.qam(r4.qam(), r4.lej());
        Typeface r3 = this.nf.get(this.qam);
        if (r3 == null) goto L5;
        return r3;
    L5:
        Typeface r5 = qam(nf(r4), r4.lej());
        this.nf.put(this.qam, r5);
        return r5;
    }

    private Typeface qam(Typeface r3, String r4) {
        boolean r5 = r4.contains("Italic");
        boolean r6 = r4.contains("Bold");
        if (r5 == false) goto L6;
        if (r6 == false) goto L6;
        int r7 = 3;
    L12:
        if (r3.getStyle() != r7) goto L15;
        return r3;
    L15:
        return Typeface.create(r3, r7);
    L6:
        if (r5 == false) goto L8;
        r7 = 2;
        goto L12
    L8:
        if (r6 == false) goto L10;
        r7 = 1;
        goto L12
    L10:
        r7 = 0;
        goto L12
    }
}
