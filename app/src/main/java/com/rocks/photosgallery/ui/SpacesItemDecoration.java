package com.rocks.photosgallery.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class SpacesItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f73104a;

    public SpacesItemDecoration(int r3) {
        this.f73104a = r3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect r3, View r4, RecyclerView r5, RecyclerView.State r6) {
        int r7 = this.f73104a;
        r3.left = r7;
        r3.right = r7;
        r3.bottom = r7;
        if (r5.getChildLayoutPosition(r4) != 0) goto L6;
        r3.top = this.f73104a;
        return;
    L6:
        r3.top = this.f73104a;
    }
}
