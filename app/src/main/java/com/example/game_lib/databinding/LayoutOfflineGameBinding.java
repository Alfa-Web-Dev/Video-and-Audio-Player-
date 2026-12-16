package com.example.game_lib.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.game_lib.CustomRelativeLayout;
import com.example.game_lib.R;

/* JADX INFO: loaded from: classes3.dex */
public final class LayoutOfflineGameBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f31367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f31368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CustomRelativeLayout f31369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f31370d;

    private LayoutOfflineGameBinding(CustomRelativeLayout r3, TextView r4, CustomRelativeLayout r5, ImageView r6) {
        this.f31367a = r3;
        this.f31368b = r4;
        this.f31369c = r5;
        this.f31370d = r6;
    }

    public static LayoutOfflineGameBinding a(View r4) {
        int r3 = R.id.offlineId;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L10;
        CustomRelativeLayout r6 = (CustomRelativeLayout) r4;
        int r7 = R.id.signalErrorIc;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r4, r7);
        if (r8 != null) goto L7;
        r3 = r7;
        goto L10
    L7:
        return new LayoutOfflineGameBinding(r6, r5, r6, r8);
    L10:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public CustomRelativeLayout b() {
        return this.f31367a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
