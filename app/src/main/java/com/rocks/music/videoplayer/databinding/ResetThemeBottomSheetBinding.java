package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ResetThemeBottomSheetBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f70779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CheckBox f70780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckBox f70781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f70782d;

    private ResetThemeBottomSheetBinding(LinearLayout r3, CheckBox r4, CheckBox r5, Button r6) {
        this.f70779a = r3;
        this.f70780b = r4;
        this.f70781c = r5;
        this.f70782d = r6;
    }

    public static ResetThemeBottomSheetBinding a(View r4) {
        int r3 = R.id.app_theme;
        CheckBox r5 = (CheckBox) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L11;
        r3 = R.id.player_theme;
        CheckBox r6 = (CheckBox) ViewBindings.findChildViewById(r4, r3);
        if (r6 == null) goto L11;
        r3 = R.id.reset;
        Button r7 = (Button) ViewBindings.findChildViewById(r4, r3);
        if (r7 == null) goto L11;
        return new ResetThemeBottomSheetBinding((LinearLayout) r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public static ResetThemeBottomSheetBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static ResetThemeBottomSheetBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.reset_theme_bottom_sheet, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f70779a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
