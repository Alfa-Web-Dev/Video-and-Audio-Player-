package com.bumptech.glide.util;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.ListPreloader;
import com.bumptech.glide.request.target.CustomViewTarget;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.transition.Transition;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class ViewPreloadSizeProvider<T> implements ListPreloader.PreloadSizeProvider<T>, SizeReadyCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f25605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SizeViewTarget f25606b;

    static final class SizeViewTarget extends CustomViewTarget<View, Object> {
        @Override // com.bumptech.glide.request.target.Target
        public void e(Object r3, Transition r4) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public void i(Drawable r3) {
        }

        @Override // com.bumptech.glide.request.target.CustomViewTarget
        protected void l(Drawable r3) {
        }
    }

    @Override // com.bumptech.glide.ListPreloader.PreloadSizeProvider
    public int[] a(Object r3, int r4, int r5) {
        int[] r6 = this.f25605a;
        if (r6 != null) goto L7;
        return null;
    L7:
        return Arrays.copyOf(r6, r6.length);
    }

    @Override // com.bumptech.glide.request.target.SizeReadyCallback
    public void d(int r3, int r4) {
        this.f25605a = new int[]{r3, r4};
        this.f25606b = null;
    }
}
