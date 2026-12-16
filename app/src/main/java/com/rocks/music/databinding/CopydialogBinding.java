package com.rocks.music.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.BaseRelativeLayout;
import com.rocks.music.R;

/* JADX INFO: loaded from: classes5.dex */
public final class CopydialogBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BaseRelativeLayout f62800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f62801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f62802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BaseRelativeLayout f62803d;

    private CopydialogBinding(BaseRelativeLayout r3, TextView r4, TextView r5, BaseRelativeLayout r6) {
        this.f62800a = r3;
        this.f62801b = r4;
        this.f62802c = r5;
        this.f62803d = r6;
    }

    public static CopydialogBinding a(View r4) {
        int r3 = R.id.copyNo;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L11;
        r3 = R.id.copyyes;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r6 == null) goto L11;
        r3 = R.id.shape;
        BaseRelativeLayout r7 = (BaseRelativeLayout) ViewBindings.findChildViewById(r4, r3);
        if (r7 == null) goto L11;
        return new CopydialogBinding((BaseRelativeLayout) r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public BaseRelativeLayout b() {
        return this.f62800a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
