package com.rocks.music.hamburger;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;

/* JADX INFO: loaded from: classes6.dex */
public class CustomTypefaceSpan extends TypefaceSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f65110a;

    public CustomTypefaceSpan(String r3, Typeface r4) {
        super(r3);
        this.f65110a = r4;
    }

    private static void a(Paint r3, Typeface r4) {
        Typeface r5 = r3.getTypeface();
        if (r5 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = r6 & (~r4.getStyle());
        if ((r7 & 1) == 0) goto L10;
        r3.setFakeBoldText(true);
    L10:
        if ((r7 & 2) == 0) goto L12;
        r3.setTextSkewX(-0.25f);
    L12:
        r3.setTypeface(r4);
        return;
    L5:
        r6 = r5.getStyle();
        goto L6
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint r3) {
        a(r3, this.f65110a);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint r3) {
        a(r3, this.f65110a);
    }
}
