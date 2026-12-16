package com.simplemobiletools.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.simplemobiletools.commons.R;
import com.simplemobiletools.commons.views.MyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogMessageBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MyTextView f78623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MyTextView f78624b;

    private DialogMessageBinding(MyTextView r3, MyTextView r4) {
        this.f78623a = r3;
        this.f78624b = r4;
    }

    public static DialogMessageBinding a(View r3) {
        if (r3 == null) goto L6;
        MyTextView r4 = (MyTextView) r3;
        return new DialogMessageBinding(r4, r4);
    L6:
        throw new NullPointerException("rootView");
    }

    public static DialogMessageBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogMessageBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_message, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public MyTextView b() {
        return this.f78623a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
