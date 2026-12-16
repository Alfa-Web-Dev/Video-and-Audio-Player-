package com.rocks.customview;

import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/rocks/customview/AspectRatioCardView;", "Landroidx/cardview/widget/CardView;", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "", "a", "F", "ratio", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AspectRatioCardView extends CardView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f60952a;

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        if (this.f60952a <= 0.0f) goto L6;
        int r5 = (int) (getMeasuredWidth() * this.f60952a);
        setMeasuredDimension(getMeasuredWidth(), r5);
        ViewGroup.LayoutParams r6 = getLayoutParams();
        r6.height = r5;
        setLayoutParams(r6);
        return;
    }
}
