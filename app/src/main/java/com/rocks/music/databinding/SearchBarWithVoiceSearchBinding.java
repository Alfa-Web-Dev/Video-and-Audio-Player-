package com.rocks.music.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.R;

/* JADX INFO: loaded from: classes5.dex */
public final class SearchBarWithVoiceSearchBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f62887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f62888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f62889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EditText f62890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f62891e;

    private SearchBarWithVoiceSearchBinding(LinearLayout r3, ImageView r4, ImageView r5, EditText r6, LinearLayout r7) {
        this.f62887a = r3;
        this.f62888b = r4;
        this.f62889c = r5;
        this.f62890d = r6;
        this.f62891e = r7;
    }

    public static SearchBarWithVoiceSearchBinding a(View r8) {
        int r3 = R.id.backpress_button;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L11;
        r3 = R.id.img_voice_search;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L11;
        r3 = R.id.search_edit_text;
        EditText r6 = (EditText) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L11;
        LinearLayout r7 = (LinearLayout) r8;
        return new SearchBarWithVoiceSearchBinding(r7, r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public LinearLayout b() {
        return this.f62887a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
