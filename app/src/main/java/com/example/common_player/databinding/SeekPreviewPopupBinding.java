package com.example.common_player.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.common_player.R;

/* JADX INFO: loaded from: classes3.dex */
public final class SeekPreviewPopupBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f29429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f29430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f29431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f29432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f29433e;

    private SeekPreviewPopupBinding(LinearLayout r3, ImageView r4, ImageView r5, LinearLayout r6, TextView r7) {
        this.f29429a = r3;
        this.f29430b = r4;
        this.f29431c = r5;
        this.f29432d = r6;
        this.f29433e = r7;
    }

    public static SeekPreviewPopupBinding a(View r8) {
        int r3 = R.id.seekPreviewArrow;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L11;
        r3 = R.id.seekPreviewImage;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L11;
        LinearLayout r6 = (LinearLayout) r8;
        r3 = R.id.seekPreviewText;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L11;
        return new SeekPreviewPopupBinding(r6, r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public LinearLayout b() {
        return this.f29429a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
