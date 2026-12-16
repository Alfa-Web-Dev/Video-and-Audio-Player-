package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class YtVideoItemBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f71085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f71086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f71087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f71088d;

    protected YtVideoItemBinding(Object r3, View r4, int r5, ImageView r6, LinearLayout r7, TextView r8, TextView r9) {
        super(r3, r4, r5);
        this.f71085a = r6;
        this.f71086b = r7;
        this.f71087c = r8;
        this.f71088d = r9;
    }

    public static YtVideoItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        return d(r3, r4, r5, DataBindingUtil.getDefaultComponent());
    }

    public static YtVideoItemBinding d(LayoutInflater r3, ViewGroup r4, boolean r5, Object r6) {
        return (YtVideoItemBinding) ViewDataBinding.inflateInternal(r3, R.layout.yt_video_item, r4, r5, r6);
    }
}
