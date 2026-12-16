package com.simplemobiletools.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.simplemobiletools.commons.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogPropertiesBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScrollView f78625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f78626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScrollView f78627c;

    private DialogPropertiesBinding(ScrollView r3, LinearLayout r4, ScrollView r5) {
        this.f78625a = r3;
        this.f78626b = r4;
        this.f78627c = r5;
    }

    public static DialogPropertiesBinding a(View r3) {
        int r4 = R.id.properties_holder;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L7;
        ScrollView r6 = (ScrollView) r3;
        return new DialogPropertiesBinding(r6, r5, r6);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static DialogPropertiesBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogPropertiesBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_properties, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ScrollView b() {
        return this.f78625a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
