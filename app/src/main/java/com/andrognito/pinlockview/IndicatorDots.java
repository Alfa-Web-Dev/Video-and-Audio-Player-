package com.andrognito.pinlockview;

import android.animation.LayoutTransition;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class IndicatorDots extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f23359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23360g;

    @Retention(RetentionPolicy.SOURCE)
    public @interface IndicatorType {
    }

    private void a(View r3) {
        r3.setBackgroundResource(this.f23357d);
    }

    private void b(View r3) {
        r3.setBackgroundResource(this.f23356c);
    }

    private void c(Context r6) {
        ViewCompat.setLayoutDirection(this, 0);
        int r3 = this.f23359f;
        if (r3 != 0) goto L9;
        int r4 = 0;
    L6:
        if (r4 >= this.f23358e) goto L14;
        View r5 = new View(r6);
        a(r5);
        int r7 = this.f23354a;
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(r7, r7);
        int r9 = this.f23355b;
        r8.setMargins(r9, 0, r9, 0);
        r5.setLayoutParams(r8);
        addView(r5);
        r4 = r4 + 1;
        goto L6
    L14:
        return;
    L9:
        if (r3 != 2) goto L13;
        setLayoutTransition(new LayoutTransition());
        return;
    }

    void d(int r5) {
        if (this.f23359f != 0) goto L17;
        if (r5 > 0) goto L6;
        int r6 = 0;
    L13:
        if (r6 >= getChildCount()) goto L15;
        a(getChildAt(r6));
        r6 = r6 + 1;
        goto L13
    L15:
        this.f23360g = 0;
        return;
    L6:
        if (r5 <= this.f23360g) goto L8;
        b(getChildAt(r5 - 1));
    L9:
        this.f23360g = r5;
        return;
    L8:
        a(getChildAt(r5));
        goto L9
    L17:
        if (r5 > 0) goto L19;
        removeAllViews();
        this.f23360g = 0;
        return;
    L19:
        if (r5 <= this.f23360g) goto L21;
        View r3 = new View(getContext());
        b(r3);
        int r4 = this.f23354a;
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(r4, r4);
        int r8 = this.f23355b;
        r7.setMargins(r8, 0, r8, 0);
        r3.setLayoutParams(r7);
        addView(r3, r5 - 1);
    L22:
        this.f23360g = r5;
        return;
    L21:
        removeViewAt(r5);
        goto L22
    }

    public int getIndicatorType() {
        return this.f23359f;
    }

    public int getPinLength() {
        return this.f23358e;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f23359f == 0) goto L6;
        ViewGroup.LayoutParams r3 = getLayoutParams();
        r3.height = this.f23354a;
        requestLayout();
        return;
    }

    public void setIndicatorType(int r3) {
        this.f23359f = r3;
        removeAllViews();
        c(getContext());
    }

    public void setPinLength(int r3) {
        this.f23358e = r3;
        removeAllViews();
        c(getContext());
    }
}
