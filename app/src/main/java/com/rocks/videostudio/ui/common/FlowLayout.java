package com.rocks.videostudio.ui.common;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/rocks/videostudio/ui/common/FlowLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "", "hGap", "vGap", "<init>", "(Landroid/content/Context;II)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "", "changed", CmcdData.STREAM_TYPE_LIVE, "t", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "onLayout", "(ZIIII)V", "a", "I", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FlowLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77323b;

    public FlowLayout(Context r3, int r4, int r5) {
        Intrinsics.h(r3, "context");
        super(r3);
        this.f77322a = r4;
        this.f77323b = r5;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        int r14 = r12 - r10;
        int r15 = (r14 - getPaddingLeft()) - getPaddingRight();
        boolean r16 = true;
        if (getLayoutDirection() == 1) goto L6;
        r16 = false;
    L6:
        int r17 = getPaddingTop();
        int r3 = getChildCount();
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L7:
        if (r4 >= r3) goto L19;
        View r7 = getChildAt(r4);
        if (r7.getVisibility() == 8) goto L18;
        if (r5 > 0) goto L12;
    L14:
        if (r16 == false) goto L16;
        int r8 = ((r14 - getPaddingRight()) - r5) - r7.getMeasuredWidth();
    L17:
        r7.layout(r8, r17, r7.getMeasuredWidth() + r8, r7.getMeasuredHeight() + r17);
        r5 = r5 + (r7.getMeasuredWidth() + this.f77322a);
        r6 = Math.max(r6, r7.getMeasuredHeight());
        goto L18
    L16:
        r8 = getPaddingLeft() + r5;
        goto L17
    L12:
        if ((r7.getMeasuredWidth() + r5) <= r15) goto L14;
        r17 = r17 + (r6 + this.f77323b);
        r5 = 0;
        r6 = 0;
    L18:
        r4 = r4 + 1;
        goto L7
    }

    @Override // android.view.View
    protected void onMeasure(int r10, int r11) {
        int r12 = (View.MeasureSpec.getSize(r10) - getPaddingLeft()) - getPaddingRight();
        int r3 = getChildCount();
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r4 >= r3) goto L13;
        View r8 = getChildAt(r4);
        if (r8.getVisibility() == 8) goto L12;
        measureChild(r8, View.MeasureSpec.makeMeasureSpec(r12, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (r7 > 0) goto L9;
    L11:
        r7 = r7 + (r8.getMeasuredWidth() + this.f77322a);
        r6 = Math.max(r6, r8.getMeasuredHeight());
        goto L12
    L9:
        if ((r8.getMeasuredWidth() + r7) <= r12) goto L11;
        r5 = r5 + (r6 + this.f77323b);
        r6 = 0;
        r7 = 0;
    L12:
        r4 = r4 + 1;
        goto L3
    L13:
        setMeasuredDimension(View.MeasureSpec.getSize(r10), ((r5 + r6) + getPaddingTop()) + getPaddingBottom());
    }
}
