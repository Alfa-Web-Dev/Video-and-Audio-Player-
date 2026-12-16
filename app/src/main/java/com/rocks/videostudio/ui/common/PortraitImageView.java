package com.rocks.videostudio.ui.common;

import android.view.View;
import android.widget.ImageView;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/rocks/videostudio/ui/common/PortraitImageView;", "Landroid/widget/ImageView;", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PortraitImageView extends ImageView {
    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r3, int r4) {
        int r5 = View.MeasureSpec.getSize(r3);
        setMeasuredDimension(r5, (r5 * 16) / 9);
    }
}
