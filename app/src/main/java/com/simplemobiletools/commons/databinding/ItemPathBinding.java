package com.simplemobiletools.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.simplemobiletools.commons.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemPathBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f78656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f78657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f78658c;

    private ItemPathBinding(LinearLayout r3, ImageView r4, TextView r5) {
        this.f78656a = r3;
        this.f78657b = r4;
        this.f78658c = r5;
    }

    public static ItemPathBinding a(View r3) {
        int r4 = R.id.arrow;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L9;
        r4 = R.id.folder_path;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r6 == null) goto L9;
        return new ItemPathBinding((LinearLayout) r3, r5, r6);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static ItemPathBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.item_path, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f78656a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
