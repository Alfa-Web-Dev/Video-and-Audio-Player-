package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface ItemTouchUIUtil {
    void clearView(View r3);

    void onDraw(Canvas r3, RecyclerView r4, View r5, float r6, float r7, int r8, boolean r9);

    void onDrawOver(Canvas r3, RecyclerView r4, View r5, float r6, float r7, int r8, boolean r9);

    void onSelected(View r3);
}
