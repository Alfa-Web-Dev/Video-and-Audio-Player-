package com.example.asd_cleaner.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.asd_cleaner.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityWhatsappHubBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f27392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f27393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LayoutWpNowPlayingBinding f27394c;

    private ActivityWhatsappHubBinding(ConstraintLayout r3, FrameLayout r4, LayoutWpNowPlayingBinding r5) {
        this.f27392a = r3;
        this.f27393b = r4;
        this.f27394c = r5;
    }

    public static ActivityWhatsappHubBinding a(View r3) {
        int r4 = R.id.fragment_container;
        FrameLayout r5 = (FrameLayout) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L9;
        r4 = R.id.nowPlayingStrip;
        View r6 = ViewBindings.findChildViewById(r3, r4);
        if (r6 == null) goto L9;
        ConstraintLayout r7 = (ConstraintLayout) r3;
        return new ActivityWhatsappHubBinding(r7, r5, LayoutWpNowPlayingBinding.a(r6));
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static ActivityWhatsappHubBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static ActivityWhatsappHubBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.activity_whatsapp_hub, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f27392a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
