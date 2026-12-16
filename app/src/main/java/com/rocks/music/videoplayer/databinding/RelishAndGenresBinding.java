package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class RelishAndGenresBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f70776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f70777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f70778c;

    private RelishAndGenresBinding(LinearLayout r3, RecyclerView r4, LinearLayout r5) {
        this.f70776a = r3;
        this.f70777b = r4;
        this.f70778c = r5;
    }

    public static RelishAndGenresBinding a(View r3) {
        int r4 = R.id.relish_and_genres_rv;
        RecyclerView r5 = (RecyclerView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L7;
        LinearLayout r6 = (LinearLayout) r3;
        return new RelishAndGenresBinding(r6, r5, r6);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static RelishAndGenresBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.relish_and_genres, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f70776a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
