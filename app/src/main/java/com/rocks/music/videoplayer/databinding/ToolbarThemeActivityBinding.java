package com.rocks.music.videoplayer.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ToolbarThemeActivityBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f70945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f70946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f70947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f70948d;

    private ToolbarThemeActivityBinding(LinearLayout r3, ImageView r4, TextView r5, TextView r6) {
        this.f70945a = r3;
        this.f70946b = r4;
        this.f70947c = r5;
        this.f70948d = r6;
    }

    public static ToolbarThemeActivityBinding a(View r4) {
        int r3 = R.id.discardChangingTheme;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L11;
        r3 = R.id.reset_theme;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r6 == null) goto L11;
        r3 = R.id.title_text_view;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r7 == null) goto L11;
        return new ToolbarThemeActivityBinding((LinearLayout) r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public LinearLayout b() {
        return this.f70945a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
