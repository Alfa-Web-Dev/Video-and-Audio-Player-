package com.example.common_player.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.common_player.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogLowBatteryBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f29298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f29299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f29300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckBox f29301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f29302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f29303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f29304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f29305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f29306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f29307j;

    private DialogLowBatteryBinding(ConstraintLayout r3, ImageView r4, TextView r5, CheckBox r6, View r7, ImageView r8, TextView r9, TextView r10, TextView r11, TextView r12) {
        this.f29298a = r3;
        this.f29299b = r4;
        this.f29300c = r5;
        this.f29301d = r6;
        this.f29302e = r7;
        this.f29303f = r8;
        this.f29304g = r9;
        this.f29305h = r10;
        this.f29306i = r11;
        this.f29307j = r12;
    }

    public static DialogLowBatteryBinding a(View r13) {
        int r3 = R.id.batteryIllustration;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r13, r3);
        if (r4 == null) goto L23;
        r3 = R.id.btnEnable;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r5 == null) goto L23;
        r3 = R.id.cb_disable_battery_saver;
        CheckBox r6 = (CheckBox) ViewBindings.findChildViewById(r13, r3);
        if (r6 == null) goto L23;
        r3 = R.id.glowView;
        View r7 = ViewBindings.findChildViewById(r13, r3);
        if (r7 == null) goto L23;
        r3 = R.id.ivClose;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r13, r3);
        if (r8 == null) goto L23;
        r3 = R.id.subtitle;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r9 == null) goto L23;
        r3 = R.id.title;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r10 == null) goto L23;
        r3 = R.id.tv_checkbox;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r11 == null) goto L23;
        r3 = R.id.tvNotNow;
        TextView r12 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r12 == null) goto L23;
        return new DialogLowBatteryBinding((ConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r3)));
    }

    public static DialogLowBatteryBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogLowBatteryBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_low_battery, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f29298a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
