package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ResultForLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f70783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f70784b;

    private ResultForLayoutBinding(LinearLayout r3, TextView r4) {
        this.f70783a = r3;
        this.f70784b = r4;
    }

    public static ResultForLayoutBinding a(View r3) {
        int r4 = R.id.result;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L7;
        return new ResultForLayoutBinding((LinearLayout) r3, r5);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static ResultForLayoutBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.result_for_layout, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f70783a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
