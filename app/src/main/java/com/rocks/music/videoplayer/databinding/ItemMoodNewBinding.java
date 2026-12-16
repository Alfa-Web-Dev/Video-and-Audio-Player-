package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.rocks.music.videoplayer.R;
import com.rocks.music.ytube.RoundCornerImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemMoodNewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoundCornerImageView f70288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoundCornerImageView f70289b;

    private ItemMoodNewBinding(RoundCornerImageView r3, RoundCornerImageView r4) {
        this.f70288a = r3;
        this.f70289b = r4;
    }

    public static ItemMoodNewBinding a(View r3) {
        if (r3 == null) goto L6;
        RoundCornerImageView r4 = (RoundCornerImageView) r3;
        return new ItemMoodNewBinding(r4, r4);
    L6:
        throw new NullPointerException("rootView");
    }

    public static ItemMoodNewBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.item_mood_new, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public RoundCornerImageView b() {
        return this.f70288a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
