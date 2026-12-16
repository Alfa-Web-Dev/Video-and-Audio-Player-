package com.malmstein.fenster.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.malmstein.fenster.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes5.dex */
public final class QueueRowBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f50525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CardView f50526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f50527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f50528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CustomRelativeLayout f50529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f50530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f50531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f50532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f50533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CustomRelativeLayout f50534j;

    private QueueRowBinding(CustomRelativeLayout r3, CardView r4, TextView r5, TextView r6, CustomRelativeLayout r7, TextView r8, LinearLayout r9, ImageView r10, TextView r11, CustomRelativeLayout r12) {
        this.f50525a = r3;
        this.f50526b = r4;
        this.f50527c = r5;
        this.f50528d = r6;
        this.f50529e = r7;
        this.f50530f = r8;
        this.f50531g = r9;
        this.f50532h = r10;
        this.f50533i = r11;
        this.f50534j = r12;
    }

    public static QueueRowBinding a(View r13) {
        int r3 = R.id.card_view;
        CardView r4 = (CardView) ViewBindings.findChildViewById(r13, r3);
        if (r4 == null) goto L21;
        r3 = R.id.creationtime;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r5 == null) goto L21;
        r3 = R.id.duration;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r6 == null) goto L21;
        r3 = R.id.relativeLayout;
        CustomRelativeLayout r7 = (CustomRelativeLayout) ViewBindings.findChildViewById(r13, r3);
        if (r7 == null) goto L21;
        r3 = R.id.size;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r8 == null) goto L21;
        r3 = R.id.textholder;
        LinearLayout r9 = (LinearLayout) ViewBindings.findChildViewById(r13, r3);
        if (r9 == null) goto L21;
        r3 = R.id.thumbnailimageView1;
        ImageView r10 = (ImageView) ViewBindings.findChildViewById(r13, r3);
        if (r10 == null) goto L21;
        r3 = R.id.title;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r11 == null) goto L21;
        CustomRelativeLayout r12 = (CustomRelativeLayout) r13;
        return new QueueRowBinding(r12, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r3)));
    }

    public static QueueRowBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.queue_row, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f50525a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
