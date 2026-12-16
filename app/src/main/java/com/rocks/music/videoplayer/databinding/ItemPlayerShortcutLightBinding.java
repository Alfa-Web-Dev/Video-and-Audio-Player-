package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemPlayerShortcutLightBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f70292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f70293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f70294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f70295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f70296e;

    private ItemPlayerShortcutLightBinding(LinearLayout r3, ImageView r4, ImageView r5, LinearLayout r6, TextView r7) {
        this.f70292a = r3;
        this.f70293b = r4;
        this.f70294c = r5;
        this.f70295d = r6;
        this.f70296e = r7;
    }

    public static ItemPlayerShortcutLightBinding a(View r8) {
        int r3 = R.id.iv_shortcut_checked;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L11;
        r3 = R.id.iv_shortcut_icon;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L11;
        LinearLayout r6 = (LinearLayout) r8;
        r3 = R.id.tv_shortcut_title;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L11;
        return new ItemPlayerShortcutLightBinding(r6, r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static ItemPlayerShortcutLightBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.item_player_shortcut_light, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f70292a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
