package com.rocks.themelibrary.previewseekbar;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public class PreviewDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FrameLayout f76437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PreviewBar f76438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f76439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f76440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f76441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f76442f;

    public static FrameLayout b(ViewGroup r4, int r5) {
        if (r5 != (-1)) goto L5;
        return null;
    L5:
        int r3 = 0;
    L7:
        if (r3 >= r4.getChildCount()) goto L15;
        View r6 = r4.getChildAt(r3);
        if (r6.getId() != r5) goto L14;
        if ((r6 instanceof FrameLayout) == false) goto L14;
        return (FrameLayout) r6;
    L14:
        r3 = r3 + 1;
        goto L7
    L15:
        return null;
    }

    private int j(int r5, int r6) {
        if (r6 != 0) goto L5;
        return 0;
    L5:
        ViewGroup r3 = (ViewGroup) this.f76437a.getParent();
        ViewGroup.MarginLayoutParams r4 = (ViewGroup.MarginLayoutParams) this.f76437a.getLayoutParams();
        float r7 = r5 / r6;
        int r8 = this.f76437a.getLeft();
        int r9 = (r3.getWidth() - r3.getPaddingRight()) - r4.rightMargin;
        float r10 = this.f76438b.getThumbOffset();
        float r11 = ((View) this.f76438b).getLeft() + r10;
        float r12 = (r11 + (((((View) this.f76438b).getRight() - r10) - r11) * r7)) - (this.f76437a.getWidth() / 2.0f);
        float r13 = this.f76437a.getWidth() + r12;
        float r14 = r8;
        if (r12 < r14) goto L12;
        if (r13 > r9) goto L12;
        return (int) r12;
    L12:
        if (r12 >= r14) goto L15;
        return r8;
    L15:
        return r9 - this.f76437a.getWidth();
    }

    public void a(FrameLayout r3) {
        this.f76437a = r3;
        r3.setVisibility(4);
        this.f76440d = true;
    }

    public void c() {
        if (this.f76439c == true) goto L5;
        return;
    L5:
        if (this.f76440d == false) goto L9;
        this.f76439c = false;
        this.f76437a.setVisibility(0);
        this.f76437a.animate().setDuration(350).alpha(0.0f);
        return;
    }

    public boolean d() {
        return this.f76440d;
    }

    public boolean e() {
        return this.f76439c;
    }

    public boolean f() {
        return this.f76442f;
    }

    public void g(int r3, boolean r4) {
        if (this.f76440d == false) goto L15;
        this.f76437a.setX(j(r3, this.f76438b.getMax()));
        if (this.f76442f == true) goto L12;
        if (r4 == true) goto L9;
        return;
    L9:
        if (this.f76441e == false) goto L14;
        this.f76442f = true;
        i();
        return;
    L14:
        return;
    L12:
        return;
    }

    public void h() {
        this.f76442f = false;
        c();
    }

    public void i() {
        if (this.f76439c == false) goto L5;
        return;
    L5:
        if (this.f76440d == true) goto L7;
        return;
    L7:
        if (this.f76441e == false) goto L12;
        this.f76439c = true;
        this.f76437a.setVisibility(0);
        this.f76437a.animate().setDuration(350).alpha(1.0f);
        return;
    }

    public void k(int r3, int r4) {
        if (e() == true) goto L5;
        return;
    L5:
        if (f() == true) goto L9;
        g(r3, false);
        return;
    }
}
