package com.example.common_player.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.common_player.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemLanguageOptionBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f29343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RadioButton f29344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f29345c;

    private ItemLanguageOptionBinding(LinearLayout r3, RadioButton r4, TextView r5) {
        this.f29343a = r3;
        this.f29344b = r4;
        this.f29345c = r5;
    }

    public static ItemLanguageOptionBinding a(View r3) {
        int r4 = R.id.rbLang;
        RadioButton r5 = (RadioButton) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L9;
        r4 = R.id.tvLangName;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r6 == null) goto L9;
        return new ItemLanguageOptionBinding((LinearLayout) r3, r5, r6);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static ItemLanguageOptionBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.item_language_option, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f29343a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
