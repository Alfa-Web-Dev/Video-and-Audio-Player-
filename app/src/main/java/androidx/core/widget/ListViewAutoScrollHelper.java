package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class ListViewAutoScrollHelper extends AutoScrollHelper {
    private final ListView mTarget;

    public ListViewAutoScrollHelper(@NonNull ListView r3) {
        super(r3);
        this.mTarget = r3;
    }

    @Override // androidx.core.widget.AutoScrollHelper
    public boolean canTargetScrollHorizontally(int r3) {
        return false;
    }

    @Override // androidx.core.widget.AutoScrollHelper
    public boolean canTargetScrollVertically(int r8) {
        ListView r3 = this.mTarget;
        int r4 = r3.getCount();
        if (r4 != 0) goto L5;
        return false;
    L5:
        int r5 = r3.getChildCount();
        int r6 = r3.getFirstVisiblePosition();
        int r7 = r6 + r5;
        if (r8 <= 0) goto L11;
        if (r7 >= r4) goto L9;
    L16:
        return true;
    L9:
        if (r3.getChildAt(r5 - 1).getBottom() > r3.getHeight()) goto L16;
        return false;
    L11:
        if (r8 >= 0) goto L17;
        if (r6 > 0) goto L16;
        if (r3.getChildAt(0).getTop() < 0) goto L16;
        return false;
    L17:
        return false;
    }

    @Override // androidx.core.widget.AutoScrollHelper
    public void scrollTargetBy(int r3, int r4) {
        this.mTarget.scrollListBy(r4);
    }
}
