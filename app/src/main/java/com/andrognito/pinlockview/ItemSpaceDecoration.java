package com.andrognito.pinlockview;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class ItemSpaceDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f23364d;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect r3, View r4, RecyclerView r5, RecyclerView.State r6) {
        int r7 = r5.getChildAdapterPosition(r4);
        int r8 = this.f23363c;
        int r9 = r7 % r8;
        if (this.f23364d == false) goto L9;
        int r10 = this.f23361a;
        r3.left = r10 - ((r9 * r10) / r8);
        r3.right = ((r9 + 1) * r10) / r8;
        if (r7 >= r8) goto L7;
        r3.top = this.f23362b;
    L7:
        r3.bottom = this.f23362b;
        return;
    L9:
        int r11 = this.f23361a;
        r3.left = (r9 * r11) / r8;
        r3.right = r11 - (((r9 + 1) * r11) / r8);
        if (r7 < r8) goto L13;
        r3.top = this.f23362b;
        return;
    }
}
