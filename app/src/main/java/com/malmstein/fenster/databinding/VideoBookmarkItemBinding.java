package com.malmstein.fenster.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.malmstein.fenster.R;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoBookmarkItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f50546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f50547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f50548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f50549d;

    private VideoBookmarkItemBinding(LinearLayout r3, TextView r4, ImageView r5, TextView r6) {
        this.f50546a = r3;
        this.f50547b = r4;
        this.f50548c = r5;
        this.f50549d = r6;
    }

    public static VideoBookmarkItemBinding a(View r4) {
        int r3 = R.id.bookmark_time;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L11;
        r3 = R.id.img_options;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r4, r3);
        if (r6 == null) goto L11;
        r3 = R.id.tv_bookmark_name;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r7 == null) goto L11;
        return new VideoBookmarkItemBinding((LinearLayout) r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public static VideoBookmarkItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.video_bookmark_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f50546a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
