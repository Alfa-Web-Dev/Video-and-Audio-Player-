package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogLtoFeedbackBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f69830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f69831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f69832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EditText f69833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f69834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f69835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f69836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f69837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f69838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f69839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f69840k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f69841l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImageView f69842m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ImageView f69843n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ImageView f69844o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ImageView f69845p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ImageView f69846q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f69847r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f69848s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f69849t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f69850u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f69851v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f69852w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f69853x;

    private DialogLtoFeedbackBinding(ConstraintLayout r3, TextView r4, TextView r5, EditText r6, ImageView r7, TextView r8, TextView r9, View r10, View r11, View r12, View r13, View r14, ImageView r15, ImageView r16, ImageView r17, ImageView r18, ImageView r19, TextView r110, TextView r111, TextView r20, TextView r21, TextView r22, TextView r23, TextView r24) {
        this.f69830a = r3;
        this.f69831b = r4;
        this.f69832c = r5;
        this.f69833d = r6;
        this.f69834e = r7;
        this.f69835f = r8;
        this.f69836g = r9;
        this.f69837h = r10;
        this.f69838i = r11;
        this.f69839j = r12;
        this.f69840k = r13;
        this.f69841l = r14;
        this.f69842m = r15;
        this.f69843n = r16;
        this.f69844o = r17;
        this.f69845p = r18;
        this.f69846q = r19;
        this.f69847r = r110;
        this.f69848s = r111;
        this.f69849t = r20;
        this.f69850u = r21;
        this.f69851v = r22;
        this.f69852w = r23;
        this.f69853x = r24;
    }

    public static DialogLtoFeedbackBinding a(View r28) {
        int r3 = R.id.additionalFeedbackText;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r5 == null) goto L51;
        r3 = R.id.decsText;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r6 == null) goto L51;
        r3 = R.id.editTextFeedback;
        EditText r7 = (EditText) ViewBindings.findChildViewById(r28, r3);
        if (r7 == null) goto L51;
        r3 = R.id.feedbackClose;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r28, r3);
        if (r8 == null) goto L51;
        r3 = R.id.feedbackExit;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r9 == null) goto L51;
        r3 = R.id.feedbackHeadline;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r10 == null) goto L51;
        r3 = R.id.feedbackItem1;
        View r11 = ViewBindings.findChildViewById(r28, r3);
        if (r11 == null) goto L51;
        r3 = R.id.feedbackItem2;
        View r12 = ViewBindings.findChildViewById(r28, r3);
        if (r12 == null) goto L51;
        r3 = R.id.feedbackItem3;
        View r13 = ViewBindings.findChildViewById(r28, r3);
        if (r13 == null) goto L51;
        r3 = R.id.feedbackItem4;
        View r14 = ViewBindings.findChildViewById(r28, r3);
        if (r14 == null) goto L51;
        r3 = R.id.feedbackItem5;
        View r15 = ViewBindings.findChildViewById(r28, r3);
        if (r15 == null) goto L51;
        r3 = R.id.feedbackItemImage1;
        ImageView r16 = (ImageView) ViewBindings.findChildViewById(r28, r3);
        if (r16 == null) goto L51;
        r3 = R.id.feedbackItemImage2;
        ImageView r17 = (ImageView) ViewBindings.findChildViewById(r28, r3);
        if (r17 == null) goto L51;
        r3 = R.id.feedbackItemImage3;
        ImageView r18 = (ImageView) ViewBindings.findChildViewById(r28, r3);
        if (r18 == null) goto L51;
        r3 = R.id.feedbackItemImage4;
        ImageView r19 = (ImageView) ViewBindings.findChildViewById(r28, r3);
        if (r19 == null) goto L51;
        r3 = R.id.feedbackItemImage5;
        ImageView r20 = (ImageView) ViewBindings.findChildViewById(r28, r3);
        if (r20 == null) goto L51;
        r3 = R.id.feedbackItemText1;
        TextView r21 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r21 == null) goto L51;
        r3 = R.id.feedbackItemText2;
        TextView r22 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r22 == null) goto L51;
        r3 = R.id.feedbackItemText3;
        TextView r23 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r23 == null) goto L51;
        r3 = R.id.feedbackItemText4;
        TextView r24 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r24 == null) goto L51;
        r3 = R.id.feedbackItemText5;
        TextView r25 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r25 == null) goto L51;
        r3 = R.id.feedbackSubmit;
        TextView r26 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r26 == null) goto L51;
        r3 = R.id.feedbackTitleText;
        TextView r27 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r27 == null) goto L51;
        return new DialogLtoFeedbackBinding((ConstraintLayout) r28, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27);
    L51:
        throw new NullPointerException("Missing required view with ID: ".concat(r28.getResources().getResourceName(r3)));
    }

    public static DialogLtoFeedbackBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_lto_feedback, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f69830a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
