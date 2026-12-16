package androidx.legacy.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class Space extends View {
    @Deprecated
    public Space(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        if (getVisibility() != 0) goto L6;
        setVisibility(4);
        return;
    }

    private static int getDefaultSize2(int r3, int r4) {
        int r5 = View.MeasureSpec.getMode(r4);
        int r6 = View.MeasureSpec.getSize(r4);
        if (r5 == Integer.MIN_VALUE) goto L9;
        if (r5 == 1073741824) goto L7;
        return r3;
    L7:
        return r6;
    L9:
        return Math.min(r3, r6);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    @Deprecated
    public void draw(Canvas r3) {
    }

    @Override // android.view.View
    @Deprecated
    protected void onMeasure(int r3, int r4) {
        setMeasuredDimension(getDefaultSize2(getSuggestedMinimumWidth(), r3), getDefaultSize2(getSuggestedMinimumHeight(), r4));
    }

    @Deprecated
    public Space(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, 0);
    }

    @Deprecated
    public Space(@NonNull Context r3) {
        this(r3, null);
    }
}
