package com.example.asd_cleaner.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.asd_cleaner.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentWhatsappHubBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f27443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f27444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f27445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CardView f27446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CardView f27447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f27448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f27449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CardView f27450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f27451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f27452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageView f27453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ImageView f27454l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImageView f27455m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final FrameLayout f27456n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final FrameLayout f27457o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f27458p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextView f27459q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f27460r;

    private FragmentWhatsappHubBinding(LinearLayout r3, TextView r4, LinearLayout r5, CardView r6, CardView r7, LinearLayout r8, LinearLayout r9, CardView r10, ImageView r11, ImageView r12, ImageView r13, ImageView r14, ImageView r15, FrameLayout r16, FrameLayout r17, TextView r18, TextView r19, TextView r110) {
        this.f27443a = r3;
        this.f27444b = r4;
        this.f27445c = r5;
        this.f27446d = r6;
        this.f27447e = r7;
        this.f27448f = r8;
        this.f27449g = r9;
        this.f27450h = r10;
        this.f27451i = r11;
        this.f27452j = r12;
        this.f27453k = r13;
        this.f27454l = r14;
        this.f27455m = r15;
        this.f27456n = r16;
        this.f27457o = r17;
        this.f27458p = r18;
        this.f27459q = r19;
        this.f27460r = r110;
    }

    public static FragmentWhatsappHubBinding a(View r22) {
        int r3 = R.id.availableStatus;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r22, r3);
        if (r5 == null) goto L39;
        r3 = R.id.cvBrowseIcon;
        LinearLayout r6 = (LinearLayout) ViewBindings.findChildViewById(r22, r3);
        if (r6 == null) goto L39;
        r3 = R.id.cvBrowseMedia;
        CardView r7 = (CardView) ViewBindings.findChildViewById(r22, r3);
        if (r7 == null) goto L39;
        r3 = R.id.cvCleaner;
        CardView r8 = (CardView) ViewBindings.findChildViewById(r22, r3);
        if (r8 == null) goto L39;
        r3 = R.id.cvCleanerIcon;
        LinearLayout r9 = (LinearLayout) ViewBindings.findChildViewById(r22, r3);
        if (r9 == null) goto L39;
        r3 = R.id.cvStatusIcon;
        LinearLayout r10 = (LinearLayout) ViewBindings.findChildViewById(r22, r3);
        if (r10 == null) goto L39;
        r3 = R.id.cvStatusSaver;
        CardView r11 = (CardView) ViewBindings.findChildViewById(r22, r3);
        if (r11 == null) goto L39;
        r3 = R.id.ivBack;
        ImageView r12 = (ImageView) ViewBindings.findChildViewById(r22, r3);
        if (r12 == null) goto L39;
        r3 = R.id.ivBrowseArrow;
        ImageView r13 = (ImageView) ViewBindings.findChildViewById(r22, r3);
        if (r13 == null) goto L39;
        r3 = R.id.ivCleanerArrow;
        ImageView r14 = (ImageView) ViewBindings.findChildViewById(r22, r3);
        if (r14 == null) goto L39;
        r3 = R.id.ivMore;
        ImageView r15 = (ImageView) ViewBindings.findChildViewById(r22, r3);
        if (r15 == null) goto L39;
        r3 = R.id.ivStatusArrow;
        ImageView r16 = (ImageView) ViewBindings.findChildViewById(r22, r3);
        if (r16 == null) goto L39;
        r3 = R.id.native_ad_container;
        FrameLayout r17 = (FrameLayout) ViewBindings.findChildViewById(r22, r3);
        if (r17 == null) goto L39;
        r3 = R.id.nativeIconAdContainer;
        FrameLayout r18 = (FrameLayout) ViewBindings.findChildViewById(r22, r3);
        if (r18 == null) goto L39;
        r3 = R.id.totalFiles;
        TextView r19 = (TextView) ViewBindings.findChildViewById(r22, r3);
        if (r19 == null) goto L39;
        r3 = R.id.totalStorage;
        TextView r20 = (TextView) ViewBindings.findChildViewById(r22, r3);
        if (r20 == null) goto L39;
        r3 = R.id.tvTitle;
        TextView r21 = (TextView) ViewBindings.findChildViewById(r22, r3);
        if (r21 == null) goto L39;
        return new FragmentWhatsappHubBinding((LinearLayout) r22, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r3)));
    }

    public static FragmentWhatsappHubBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.fragment_whatsapp_hub, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f27443a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
