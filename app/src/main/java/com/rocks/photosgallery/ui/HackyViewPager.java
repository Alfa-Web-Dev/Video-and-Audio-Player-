package com.rocks.photosgallery.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes6.dex */
public class HackyViewPager extends ViewPager {
    public HackyViewPager(Context r3, AttributeSet r4) {
        super(r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r3) {
        return super.dispatchTouchEvent(r3);
    L4:
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        return super.onInterceptTouchEvent(r3);
    L4:
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        super.onLayout(r3, r4, r5, r6, r7);     // Catch: Throwable -> L4
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        return super.onTouchEvent(r3);
    L4:
        return false;
    }
}
