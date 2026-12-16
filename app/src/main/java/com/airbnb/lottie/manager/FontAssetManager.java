package com.airbnb.lottie.manager;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.airbnb.lottie.FontAssetDelegate;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.MutablePair;
import com.airbnb.lottie.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class FontAssetManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MutablePair f22779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f22780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f22781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AssetManager f22782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FontAssetDelegate f22783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f22784f;

    public FontAssetManager(Drawable.Callback r3, FontAssetDelegate r4) {
        this.f22779a = new MutablePair();
        this.f22780b = new HashMap();
        this.f22781c = new HashMap();
        this.f22784f = ".ttf";
        this.f22783e = r4;
        if ((r3 instanceof View) == true) goto L6;
        Logger.c("LottieDrawable must be inside of a view for images to work.");
        this.f22782d = null;
        return;
    L6:
        this.f22782d = ((View) r3).getContext().getAssets();
    }

    private Typeface a(Font r6) {
        String r3 = r6.a();
        Typeface r4 = (Typeface) this.f22781c.get(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        String r5 = r6.c();
        String r7 = r6.b();
        FontAssetDelegate r8 = this.f22783e;
        if (r8 == null) goto L10;
        Typeface r9 = r8.b(r3, r5, r7);
        if (r9 != null) goto L11;
        r9 = this.f22783e.a(r3);
    L11:
        FontAssetDelegate r10 = this.f22783e;
        if (r10 == null) goto L20;
        if (r9 != null) goto L20;
        String r11 = r10.d(r3, r5, r7);
        if (r11 != null) goto L17;
        r11 = this.f22783e.c(r3);
    L17:
        if (r11 == null) goto L20;
        r9 = Typeface.createFromAsset(this.f22782d, r11);
    L20:
        if (r6.d() != null) goto L22;
        if (r9 != null) goto L25;
        r9 = Typeface.createFromAsset(this.f22782d, "fonts/" + r3 + this.f22784f);
    L25:
        this.f22781c.put(r3, r9);
        return r9;
    L22:
        return r6.d();
    L10:
        r9 = null;
        goto L11
    }

    private Typeface e(Typeface r3, String r4) {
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

    public Typeface b(Font r4) {
        this.f22779a.b(r4.a(), r4.c());
        Typeface r3 = (Typeface) this.f22780b.get(this.f22779a);
        if (r3 == null) goto L5;
        return r3;
    L5:
        Typeface r5 = e(a(r4), r4.c());
        this.f22780b.put(this.f22779a, r5);
        return r5;
    }

    public void c(String r3) {
        this.f22784f = r3;
    }

    public void d(FontAssetDelegate r3) {
        this.f22783e = r3;
    }
}
