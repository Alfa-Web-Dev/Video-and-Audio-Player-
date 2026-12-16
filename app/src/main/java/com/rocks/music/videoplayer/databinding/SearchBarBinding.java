package com.rocks.music.videoplayer.databinding;

import android.view.View;
import android.widget.EditText;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.BaseRelativeLayout;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class SearchBarBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BaseRelativeLayout f70837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EditText f70838b;

    private SearchBarBinding(BaseRelativeLayout r3, EditText r4) {
        this.f70837a = r3;
        this.f70838b = r4;
    }

    public static SearchBarBinding a(View r3) {
        int r4 = R.id.search_edit_text;
        EditText r5 = (EditText) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L7;
        return new SearchBarBinding((BaseRelativeLayout) r3, r5);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public BaseRelativeLayout b() {
        return this.f70837a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
