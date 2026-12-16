package com.example.common_player.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.common_player.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogAiSubtitleTranslationBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f29272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f29273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f29274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f29275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f29276e;

    private DialogAiSubtitleTranslationBinding(ConstraintLayout r3, TextView r4, TextView r5, TextView r6, TextView r7) {
        this.f29272a = r3;
        this.f29273b = r4;
        this.f29274c = r5;
        this.f29275d = r6;
        this.f29276e = r7;
    }

    public static DialogAiSubtitleTranslationBinding a(View r8) {
        int r3 = R.id.btnTranslate;
        TextView r4 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L13;
        r3 = R.id.tvSelectedLanguage;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L13;
        r3 = R.id.tvSubtitle;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L13;
        r3 = R.id.tvTitle;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L13;
        return new DialogAiSubtitleTranslationBinding((ConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static DialogAiSubtitleTranslationBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogAiSubtitleTranslationBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_ai_subtitle_translation, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f29272a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
