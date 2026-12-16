package com.google.android.material.timepicker;

import android.text.InputFilter;
import android.text.Spanned;

/* JADX INFO: loaded from: classes4.dex */
class MaxInputValidator implements InputFilter {
    private int max;

    public MaxInputValidator(int r3) {
        this.max = r3;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence r3, int r4, int r5, Spanned r6, int r7, int r8) {
        StringBuilder r9 = new StringBuilder(r6);     // Catch: NumberFormatException -> L8
        r9.replace(r7, r8, r3.subSequence(r4, r5).toString());     // Catch: NumberFormatException -> L8
        if (Integer.parseInt(r9.toString()) > this.max) goto L6;
        return null;
    L6:
        return "";
    L11:
        return "";
    }

    public int getMax() {
        return this.max;
    }

    public void setMax(int r3) {
        this.max = r3;
    }
}
