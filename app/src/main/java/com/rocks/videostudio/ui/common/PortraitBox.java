package com.rocks.videostudio.ui.common;

import android.view.View;
import android.widget.FrameLayout;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/rocks/videostudio/ui/common/PortraitBox;", "Landroid/widget/FrameLayout;", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "a", "I", "maxHeightPx", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PortraitBox extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77328a;

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        int r5 = View.MeasureSpec.getSize(r3);
        int r6 = (r5 * 16) / 9;
        int r7 = this.f77328a;
        if (r6 <= r7) goto L5;
        r5 = (r7 * 9) / 16;
        r6 = r7;
    L5:
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r5, 1073741824), View.MeasureSpec.makeMeasureSpec(r6, 1073741824));
    }
}
