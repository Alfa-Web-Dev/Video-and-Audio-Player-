package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogDeleteAsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f75566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f75567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f75568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CustomRelativeLayout f75569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f75570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f75571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f75572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f75573h;

    private DialogDeleteAsBinding(CustomRelativeLayout r3, ImageView r4, TextView r5, CustomRelativeLayout r6, TextView r7, TextView r8, ImageView r9, TextView r10) {
        this.f75566a = r3;
        this.f75567b = r4;
        this.f75568c = r5;
        this.f75569d = r6;
        this.f75570e = r7;
        this.f75571f = r8;
        this.f75572g = r9;
        this.f75573h = r10;
    }

    public static DialogDeleteAsBinding a(View r11) {
        int r3 = R.id.cancel;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r4 == null) goto L17;
        r3 = R.id.dialog_body;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r5 == null) goto L17;
        CustomRelativeLayout r6 = (CustomRelativeLayout) r11;
        r3 = R.id.negative_click;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r7 == null) goto L17;
        r3 = R.id.positive_click;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r8 == null) goto L17;
        r3 = R.id.trashImg;
        ImageView r9 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r9 == null) goto L17;
        r3 = R.id.ttle;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r10 == null) goto L17;
        return new DialogDeleteAsBinding(r6, r4, r5, r6, r7, r8, r9, r10);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r3)));
    }

    public static DialogDeleteAsBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogDeleteAsBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_delete_as, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f75566a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
