package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityOverlayPermissionGuideBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RelativeLayout f75484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f75485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f75486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f75487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f75488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f75489f;

    private ActivityOverlayPermissionGuideBinding(RelativeLayout r3, TextView r4, TextView r5, ConstraintLayout r6, FrameLayout r7, TextView r8) {
        this.f75484a = r3;
        this.f75485b = r4;
        this.f75486c = r5;
        this.f75487d = r6;
        this.f75488e = r7;
        this.f75489f = r8;
    }

    public static ActivityOverlayPermissionGuideBinding a(View r9) {
        int r3 = R.id.btn_got_it;
        TextView r4 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r4 == null) goto L15;
        r3 = R.id.btn_use_this_folder_mock;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r5 == null) goto L15;
        r3 = R.id.cl_instruction_card;
        ConstraintLayout r6 = (ConstraintLayout) ViewBindings.findChildViewById(r9, r3);
        if (r6 == null) goto L15;
        r3 = R.id.folder_icon_container;
        FrameLayout r7 = (FrameLayout) ViewBindings.findChildViewById(r9, r3);
        if (r7 == null) goto L15;
        r3 = R.id.tv_almost_done;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r8 == null) goto L15;
        return new ActivityOverlayPermissionGuideBinding((RelativeLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r3)));
    }

    public static ActivityOverlayPermissionGuideBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static ActivityOverlayPermissionGuideBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.activity_overlay_permission_guide, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public RelativeLayout b() {
        return this.f75484a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
