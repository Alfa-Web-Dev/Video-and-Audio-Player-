package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class NativeHomeAdLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f75816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f75817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f75818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f75819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f75820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f75821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f75822g;

    private NativeHomeAdLayoutBinding(LinearLayout r3, TextView r4, TextView r5, Button r6, FrameLayout r7, ImageView r8, LinearLayout r9) {
        this.f75816a = r3;
        this.f75817b = r4;
        this.f75818c = r5;
        this.f75819d = r6;
        this.f75820e = r7;
        this.f75821f = r8;
        this.f75822g = r9;
    }

    public static NativeHomeAdLayoutBinding a(View r10) {
        int r3 = R.id.app_detail;
        TextView r4 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r4 == null) goto L17;
        r3 = R.id.app_name;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r5 == null) goto L17;
        r3 = R.id.button;
        Button r6 = (Button) ViewBindings.findChildViewById(r10, r3);
        if (r6 == null) goto L17;
        r3 = R.id.card_view;
        FrameLayout r7 = (FrameLayout) ViewBindings.findChildViewById(r10, r3);
        if (r7 == null) goto L17;
        r3 = R.id.icon;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r10, r3);
        if (r8 == null) goto L17;
        r3 = R.id.without_banner_view;
        LinearLayout r9 = (LinearLayout) ViewBindings.findChildViewById(r10, r3);
        if (r9 == null) goto L17;
        return new NativeHomeAdLayoutBinding((LinearLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r3)));
    }

    public static NativeHomeAdLayoutBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.native_home_ad_layout, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f75816a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
