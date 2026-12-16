package marabillas.loremar.lmvideodownloader.utils;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

/* JADX INFO: loaded from: classes7.dex */
public class NonScrollListView extends ListView {
    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int r3, int r4) {
        super.onMeasure(r3, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        ViewGroup.LayoutParams r5 = getLayoutParams();
        r5.height = getMeasuredHeight();
    }
}
