package com.rocks.music.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.BaseRelativeLayout;
import com.rocks.music.R;

/* JADX INFO: loaded from: classes5.dex */
public final class SearchTopBarBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f62893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f62894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EditText f62895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BaseRelativeLayout f62896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f62897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f62898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f62899g;

    private SearchTopBarBinding(LinearLayout r3, ImageView r4, EditText r5, BaseRelativeLayout r6, ImageView r7, TextView r8, LinearLayout r9) {
        this.f62893a = r3;
        this.f62894b = r4;
        this.f62895c = r5;
        this.f62896d = r6;
        this.f62897e = r7;
        this.f62898f = r8;
        this.f62899g = r9;
    }

    public static SearchTopBarBinding a(View r10) {
        int r3 = R.id.backpress_button;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r10, r3);
        if (r4 == null) goto L15;
        r3 = R.id.search_edit_text;
        EditText r5 = (EditText) ViewBindings.findChildViewById(r10, r3);
        if (r5 == null) goto L15;
        r3 = R.id.searched_item;
        BaseRelativeLayout r6 = (BaseRelativeLayout) ViewBindings.findChildViewById(r10, r3);
        if (r6 == null) goto L15;
        r3 = R.id.searched_item_image;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r10, r3);
        if (r7 == null) goto L15;
        r3 = R.id.searched_text;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r8 == null) goto L15;
        LinearLayout r9 = (LinearLayout) r10;
        return new SearchTopBarBinding(r9, r4, r5, r6, r7, r8, r9);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r3)));
    }

    public LinearLayout b() {
        return this.f62893a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
