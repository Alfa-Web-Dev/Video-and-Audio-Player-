package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class GenreTitleBinding extends ViewDataBinding {
    protected GenreTitleBinding(Object r3, View r4, int r5) {
        super(r3, r4, r5);
    }

    public static GenreTitleBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        return d(r3, r4, r5, DataBindingUtil.getDefaultComponent());
    }

    public static GenreTitleBinding d(LayoutInflater r3, ViewGroup r4, boolean r5, Object r6) {
        return (GenreTitleBinding) ViewDataBinding.inflateInternal(r3, R.layout.genre_title, r4, r5, r6);
    }
}
