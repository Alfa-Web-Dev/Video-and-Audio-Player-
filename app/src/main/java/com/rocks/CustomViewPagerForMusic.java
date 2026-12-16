package com.rocks;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010 J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010#J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010'J\u000f\u0010(\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010\u0019J\u0019\u0010+\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/rocks/CustomViewPagerForMusic;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "ev", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onInterceptTouchEvent", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "computeScroll", "()V", "reverseDrawingOrder", "Landroidx/viewpager/widget/ViewPager$PageTransformer;", "transformer", "setPageTransformer", "(ZLandroidx/viewpager/widget/ViewPager$PageTransformer;)V", "pageLayerType", "(ZLandroidx/viewpager/widget/ViewPager$PageTransformer;I)V", "limit", "setOffscreenPageLimit", "(I)V", "item", "setCurrentItem", "smoothScroll", "(IZ)V", "endFakeDrag", "Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomViewPagerForMusic extends ViewPager {
    public CustomViewPagerForMusic(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.h(r3, "context");
        super(r3, r4);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void computeScroll() {
        super.computeScroll();     // Catch: Throwable -> L4
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void draw(Canvas r3) {
        Intrinsics.h(r3, "canvas");
        super.draw(r3);     // Catch: Throwable -> L5
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void endFakeDrag() {
        super.endFakeDrag();     // Catch: Throwable -> L4
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        return super.onInterceptTouchEvent(r3);
    L4:
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);     // Catch: Throwable -> L4
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onRestoreInstanceState(Parcelable r3) {
        super.onRestoreInstanceState(r3);     // Catch: Throwable -> L4
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        return super.onTouchEvent(r3);
    L4:
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int r3) {
        super.setCurrentItem(r3);     // Catch: Throwable -> L4
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setOffscreenPageLimit(int r3) {
        super.setOffscreenPageLimit(r3);     // Catch: Throwable -> L4
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setPageTransformer(boolean r3, ViewPager.PageTransformer r4) {
        super.setPageTransformer(r3, r4);     // Catch: Throwable -> L4
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int r3, boolean r4) {
        super.setCurrentItem(r3, r4);     // Catch: Throwable -> L4
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setPageTransformer(boolean r3, ViewPager.PageTransformer r4, int r5) {
        super.setPageTransformer(r3, r4, r5);     // Catch: Throwable -> L4
        return;
    }
}
