package com.rocks.photosgallery.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f73101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73103c;

    public GridSpacingItemDecoration(int r3, int r4, boolean r5) {
        this.f73101a = r3;
        this.f73102b = r4;
        this.f73103c = r5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect r3, View r4, RecyclerView r5, RecyclerView.State r6) {
        int r7 = r5.getChildAdapterPosition(r4);
        int r8 = this.f73101a;
        int r9 = r7 % r8;
        if (this.f73103c == false) goto L9;
        int r10 = this.f73102b;
        r3.left = r10 - ((r9 * r10) / r8);
        r3.right = ((r9 + 1) * r10) / r8;
        if (r7 >= r8) goto L7;
        r3.top = r10;
    L7:
        r3.bottom = r10;
        return;
    L9:
        int r11 = this.f73102b;
        r3.left = (r9 * r11) / r8;
        r3.right = r11 - (((r9 + 1) * r11) / r8);
        if (r7 < r8) goto L13;
        r3.top = r11;
        return;
    }
}
