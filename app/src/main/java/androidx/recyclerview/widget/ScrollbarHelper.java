package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
class ScrollbarHelper {
    private ScrollbarHelper() {
    }

    static int computeScrollExtent(RecyclerView.State r3, OrientationHelper r4, View r5, View r6, RecyclerView.LayoutManager r7, boolean r8) {
        if (r7.getChildCount() != 0) goto L5;
        return 0;
    L5:
        if (r3.getItemCount() == 0) goto L16;
        if (r5 == null) goto L17;
        if (r6 == null) goto L18;
        if (r8 == false) goto L11;
        int r9 = r4.getDecoratedEnd(r6) - r4.getDecoratedStart(r5);
        return Math.min(r4.getTotalSpace(), r9);
    L11:
        return Math.abs(r7.getPosition(r5) - r7.getPosition(r6)) + 1;
    L18:
        return 0;
    L17:
        return 0;
    L16:
        return 0;
    }

    static int computeScrollOffset(RecyclerView.State r4, OrientationHelper r5, View r6, View r7, RecyclerView.LayoutManager r8, boolean r9, boolean r10) {
        if (r8.getChildCount() != 0) goto L5;
    L17:
        return 0;
    L5:
        if (r4.getItemCount() == 0) goto L17;
        if (r6 == null) goto L17;
        if (r7 == null) goto L17;
        int r3 = Math.min(r8.getPosition(r6), r8.getPosition(r7));
        int r11 = Math.max(r8.getPosition(r6), r8.getPosition(r7));
        if (r10 == false) goto L12;
        int r12 = Math.max(0, (r4.getItemCount() - r11) - 1);
    L13:
        if (r9 == true) goto L16;
        return r12;
    L16:
        return Math.round((r12 * (Math.abs(r5.getDecoratedEnd(r7) - r5.getDecoratedStart(r6)) / (Math.abs(r8.getPosition(r6) - r8.getPosition(r7)) + 1))) + (r5.getStartAfterPadding() - r5.getDecoratedStart(r6)));
    L12:
        r12 = Math.max(0, r3);
        goto L13
    }

    static int computeScrollRange(RecyclerView.State r3, OrientationHelper r4, View r5, View r6, RecyclerView.LayoutManager r7, boolean r8) {
        if (r7.getChildCount() != 0) goto L5;
        return 0;
    L5:
        if (r3.getItemCount() == 0) goto L16;
        if (r5 == null) goto L17;
        if (r6 == null) goto L18;
        if (r8 == true) goto L13;
        return r3.getItemCount();
    L13:
        return (int) (((r4.getDecoratedEnd(r6) - r4.getDecoratedStart(r5)) / (Math.abs(r7.getPosition(r5) - r7.getPosition(r6)) + 1)) * r3.getItemCount());
    L18:
        return 0;
    L17:
        return 0;
    L16:
        return 0;
    }
}
