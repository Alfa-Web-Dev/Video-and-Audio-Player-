package com.sothree.slidinguppanel;

import android.view.View;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class ScrollableViewHelper {
    public int a(View r4, boolean r5) {
        if (r4 != null) goto L6;
        return 0;
    L6:
        if ((r4 instanceof ScrollView) == false) goto L13;
        if (r5 == true) goto L9;
        ScrollView r6 = (ScrollView) r4;
        return r6.getChildAt(0).getBottom() - (r6.getHeight() + r6.getScrollY());
    L9:
        return r4.getScrollY();
    L13:
        if ((r4 instanceof ListView) == false) goto L25;
        ListView r3 = (ListView) r4;
        if (r3.getChildCount() <= 0) goto L25;
        if (r3.getAdapter() != null) goto L19;
        return 0;
    L19:
        if (r5 == false) goto L22;
        View r7 = r3.getChildAt(0);
        return (r3.getFirstVisiblePosition() * r7.getHeight()) - r7.getTop();
    L22:
        View r8 = r3.getChildAt(r3.getChildCount() - 1);
        return ((((r3.getAdapter().getCount() - r3.getLastVisiblePosition()) - 1) * r8.getHeight()) + r8.getBottom()) - r3.getBottom();
    L25:
        if ((r4 instanceof RecyclerView) == false) goto L36;
        RecyclerView r9 = (RecyclerView) r4;
        if (r9.getChildCount() <= 0) goto L37;
        RecyclerView.LayoutManager r10 = r9.getLayoutManager();
        if (r9.getAdapter() != null) goto L31;
        return 0;
    L31:
        if (r5 == false) goto L34;
        View r11 = r9.getChildAt(0);
        return (r9.getChildLayoutPosition(r11) * r10.getDecoratedMeasuredHeight(r11)) - r10.getDecoratedTop(r11);
    L34:
        View r12 = r9.getChildAt(r9.getChildCount() - 1);
        return (((r9.getAdapter().getItemCount() - 1) * r10.getDecoratedMeasuredHeight(r12)) + r10.getDecoratedBottom(r12)) - r9.getBottom();
    L37:
        return 0;
    L36:
        return 0;
    }
}
