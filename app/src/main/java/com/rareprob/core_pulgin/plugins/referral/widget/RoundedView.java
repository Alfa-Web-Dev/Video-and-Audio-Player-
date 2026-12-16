package com.rareprob.core_pulgin.plugins.referral.widget;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\nR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/widget/RoundedView;", "Landroid/widget/FrameLayout;", "Landroid/graphics/Canvas;", "canvas", "", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "", "topLeftCornerRadius", "setTopLeftCornerRadius", "(F)V", "topRightCornerRadius", "setTopRightCornerRadius", "bottomLeftCornerRadius", "setBottomLeftCornerRadius", "bottomRightCornerRadius", "setBottomRightCornerRadius", "a", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RoundedView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f59319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f59320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f59321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f59322d;

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r9) {
        Intrinsics.h(r9, "canvas");
        int r3 = r9.save();
        Path r4 = new Path();
        float r5 = this.f59319a;
        float r6 = this.f59320b;
        float r7 = this.f59322d;
        float r8 = this.f59321c;
        r4.addRoundRect(new RectF(0.0f, 0.0f, r9.getWidth(), r9.getHeight()), new float[]{r5, r5, r6, r6, r7, r7, r8, r8}, Path.Direction.CW);
        r9.clipPath(r4);
        super.dispatchDraw(r9);
        r9.restoreToCount(r3);
    }

    public final void setBottomLeftCornerRadius(float r3) {
        this.f59321c = r3;
        invalidate();
    }

    public final void setBottomRightCornerRadius(float r3) {
        this.f59322d = r3;
        invalidate();
    }

    public final void setTopLeftCornerRadius(float r3) {
        this.f59319a = r3;
        invalidate();
    }

    public final void setTopRightCornerRadius(float r3) {
        this.f59320b = r3;
        invalidate();
    }
}
