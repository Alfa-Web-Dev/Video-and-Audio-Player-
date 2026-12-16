package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class NewOnboardingAdapterV2Binding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f70492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f70493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f70494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f70495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f70496e;

    private NewOnboardingAdapterV2Binding(FrameLayout r3, ImageView r4, LinearLayout r5, TextView r6, TextView r7) {
        this.f70492a = r3;
        this.f70493b = r4;
        this.f70494c = r5;
        this.f70495d = r6;
        this.f70496e = r7;
    }

    public static NewOnboardingAdapterV2Binding a(View r8) {
        int r3 = R.id.ivHdr;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L13;
        r3 = R.id.rootCard;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L13;
        r3 = R.id.tvDesc;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L13;
        r3 = R.id.tvTitle;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L13;
        return new NewOnboardingAdapterV2Binding((FrameLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static NewOnboardingAdapterV2Binding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.new_onboarding_adapter_v2, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public FrameLayout b() {
        return this.f70492a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
