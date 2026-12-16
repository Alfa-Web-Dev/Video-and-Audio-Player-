package com.afollestad.materialdialogs.internal;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class AllCapsTransformationMethod implements TransformationMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Locale f22300a;

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence r3, View r4) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return r3.toString().toUpperCase(this.f22300a);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View r3, CharSequence r4, boolean r5, int r6, Rect r7) {
    }
}
