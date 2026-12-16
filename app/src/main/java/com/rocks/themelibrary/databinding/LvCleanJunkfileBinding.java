package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class LvCleanJunkfileBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f75733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Button f75734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f75735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ProgressBar f75736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f75737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f75738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f75739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f75740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f75741i;

    private LvCleanJunkfileBinding(LinearLayout r3, Button r4, TextView r5, ProgressBar r6, TextView r7, TextView r8, TextView r9, TextView r10, TextView r11) {
        this.f75733a = r3;
        this.f75734b = r4;
        this.f75735c = r5;
        this.f75736d = r6;
        this.f75737e = r7;
        this.f75738f = r8;
        this.f75739g = r9;
        this.f75740h = r10;
        this.f75741i = r11;
    }

    public static LvCleanJunkfileBinding a(View r12) {
        int r3 = R.id.button2;
        Button r4 = (Button) ViewBindings.findChildViewById(r12, r3);
        if (r4 == null) goto L21;
        r3 = R.id.cleaner;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r5 == null) goto L21;
        r3 = R.id.progressBar2;
        ProgressBar r6 = (ProgressBar) ViewBindings.findChildViewById(r12, r3);
        if (r6 == null) goto L21;
        r3 = R.id.textView2;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r7 == null) goto L21;
        r3 = R.id.textView3;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r8 == null) goto L21;
        r3 = R.id.textView4;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r9 == null) goto L21;
        r3 = R.id.textView5;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r10 == null) goto L21;
        r3 = R.id.textView6;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r11 == null) goto L21;
        return new LvCleanJunkfileBinding((LinearLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r3)));
    }

    public static LvCleanJunkfileBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.lv_clean_junkfile, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f75733a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
