package com.example.game_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.game_lib.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityWebViewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f31327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f31328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RelativeLayout f31329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f31330d;

    private ActivityWebViewBinding(ConstraintLayout r3, WebView r4, RelativeLayout r5, ConstraintLayout r6) {
        this.f31327a = r3;
        this.f31328b = r4;
        this.f31329c = r5;
        this.f31330d = r6;
    }

    public static ActivityWebViewBinding a(View r3) {
        int r4 = R.id.howToPlay;
        WebView r5 = (WebView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L9;
        r4 = R.id.loading;
        RelativeLayout r6 = (RelativeLayout) ViewBindings.findChildViewById(r3, r4);
        if (r6 == null) goto L9;
        ConstraintLayout r7 = (ConstraintLayout) r3;
        return new ActivityWebViewBinding(r7, r5, r6, r7);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static ActivityWebViewBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static ActivityWebViewBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.activity_web_view, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f31327a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
