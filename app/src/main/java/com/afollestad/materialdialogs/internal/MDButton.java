package com.afollestad.materialdialogs.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import com.afollestad.materialdialogs.GravityEnum;
import com.afollestad.materialdialogs.R;
import com.afollestad.materialdialogs.util.DialogUtils;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class MDButton extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GravityEnum f22302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f22304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f22305e;

    public MDButton(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f22301a = false;
        a(r3);
    }

    private void a(Context r3) {
        this.f22303c = r3.getResources().getDimensionPixelSize(R.dimen.md_dialog_frame_margin);
        this.f22302b = GravityEnum.f22207c;
    }

    void b(boolean r4, boolean r5) {
        if (this.f22301a != r4) goto L7;
        if (r5 == true) goto L7;
        return;
    L7:
        if (r4 == false) goto L9;
        int r6 = this.f22302b.d() | 16;
    L10:
        setGravity(r6);
        if (r4 == false) goto L13;
        int r7 = this.f22302b.h();
    L14:
        setTextAlignment(r7);
        if (r4 == false) goto L17;
        Drawable r8 = this.f22304d;
    L18:
        DialogUtils.t(this, r8);
        if (r4 == false) goto L21;
        setPadding(this.f22303c, getPaddingTop(), this.f22303c, getPaddingBottom());
    L21:
        this.f22301a = r4;
        return;
    L17:
        r8 = this.f22305e;
        goto L18
    L13:
        r7 = 4;
        goto L14
    L9:
        r6 = 17;
        goto L10
    }

    public void setAllCapsCompat(boolean r3) {
        setAllCaps(r3);
    }

    public void setDefaultSelector(Drawable r3) {
        this.f22305e = r3;
        if (this.f22301a == true) goto L6;
        b(false, true);
        return;
    }

    public void setStackedGravity(GravityEnum r3) {
        this.f22302b = r3;
    }

    public void setStackedSelector(Drawable r3) {
        this.f22304d = r3;
        if (this.f22301a == false) goto L6;
        b(true, true);
        return;
    }
}
