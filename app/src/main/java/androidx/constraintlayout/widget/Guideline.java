package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {
    private boolean mFilterRedundantCalls;

    public Guideline(Context r3) {
        super(r3);
        this.mFilterRedundantCalls = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@NonNull Canvas r3) {
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean r3) {
        this.mFilterRedundantCalls = r3;
    }

    public void setGuidelineBegin(int r3) {
        ConstraintLayout.LayoutParams r4 = (ConstraintLayout.LayoutParams) getLayoutParams();
        if (this.mFilterRedundantCalls == true) goto L5;
    L7:
        r4.guideBegin = r3;
        setLayoutParams(r4);
        return;
    L5:
        if (r4.guideBegin != r3) goto L7;
    }

    public void setGuidelineEnd(int r3) {
        ConstraintLayout.LayoutParams r4 = (ConstraintLayout.LayoutParams) getLayoutParams();
        if (this.mFilterRedundantCalls == true) goto L5;
    L7:
        r4.guideEnd = r3;
        setLayoutParams(r4);
        return;
    L5:
        if (r4.guideEnd != r3) goto L7;
    }

    public void setGuidelinePercent(float r3) {
        ConstraintLayout.LayoutParams r4 = (ConstraintLayout.LayoutParams) getLayoutParams();
        if (this.mFilterRedundantCalls == true) goto L5;
    L7:
        r4.guidePercent = r3;
        setLayoutParams(r4);
        return;
    L5:
        if (r4.guidePercent != r3) goto L7;
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
    }

    public Guideline(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.mFilterRedundantCalls = true;
        super.setVisibility(8);
    }

    public Guideline(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mFilterRedundantCalls = true;
        super.setVisibility(8);
    }

    public Guideline(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5);
        this.mFilterRedundantCalls = true;
        super.setVisibility(8);
    }
}
