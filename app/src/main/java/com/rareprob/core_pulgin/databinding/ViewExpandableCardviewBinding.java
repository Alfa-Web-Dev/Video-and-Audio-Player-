package com.rareprob.core_pulgin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rareprob.core_pulgin.CustomRelativeLayoutForCorePlugin;
import com.rareprob.core_pulgin.R;

/* JADX INFO: loaded from: classes5.dex */
public final class ViewExpandableCardviewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f59028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageButton f59029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f59030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CustomRelativeLayoutForCorePlugin f59031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageButton f59032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f59033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewStub f59034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f59035h;

    private ViewExpandableCardviewBinding(LinearLayout r3, ImageButton r4, LinearLayout r5, CustomRelativeLayoutForCorePlugin r6, ImageButton r7, LinearLayout r8, ViewStub r9, TextView r10) {
        this.f59028a = r3;
        this.f59029b = r4;
        this.f59030c = r5;
        this.f59031d = r6;
        this.f59032e = r7;
        this.f59033f = r8;
        this.f59034g = r9;
        this.f59035h = r10;
    }

    public static ViewExpandableCardviewBinding a(View r11) {
        int r3 = R.id.card_arrow;
        ImageButton r4 = (ImageButton) ViewBindings.findChildViewById(r11, r3);
        if (r4 == null) goto L17;
        r3 = R.id.card_container;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r11, r3);
        if (r5 == null) goto L17;
        r3 = R.id.card_header;
        CustomRelativeLayoutForCorePlugin r6 = (CustomRelativeLayoutForCorePlugin) ViewBindings.findChildViewById(r11, r3);
        if (r6 == null) goto L17;
        r3 = R.id.card_icon;
        ImageButton r7 = (ImageButton) ViewBindings.findChildViewById(r11, r3);
        if (r7 == null) goto L17;
        LinearLayout r8 = (LinearLayout) r11;
        r3 = R.id.card_stub;
        ViewStub r9 = (ViewStub) ViewBindings.findChildViewById(r11, r3);
        if (r9 == null) goto L17;
        r3 = R.id.card_title;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r10 == null) goto L17;
        return new ViewExpandableCardviewBinding(r8, r4, r5, r6, r7, r8, r9, r10);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r3)));
    }

    public static ViewExpandableCardviewBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.view_expandable_cardview, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f59028a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
