package com.rocks.music.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f69179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f69180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f69181c;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect r3, View r4, RecyclerView r5, RecyclerView.State r6) {
        int r7 = r5.getChildAdapterPosition(r4);
        int r8 = this.f69179a;
        int r9 = r7 % r8;
        if (this.f69181c == false) goto L9;
        int r10 = this.f69180b;
        r3.left = r10 - ((r9 * r10) / r8);
        r3.right = ((r9 + 1) * r10) / r8;
        if (r7 >= r8) goto L7;
        r3.top = r10;
    L7:
        r3.bottom = r10;
        return;
    L9:
        int r11 = this.f69180b;
        r3.left = (r9 * r11) / r8;
        r3.right = r11 - (((r9 + 1) * r11) / r8);
        if (r7 < r8) goto L13;
        r3.top = r11;
        return;
    }
}
