package com.rocks.music.ytubesearch;

import android.content.Context;
import android.util.AttributeSet;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes6.dex */
public class CustomSwipeRefresh extends SwipeRefreshLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CanChildScrollUpCallback f71960a;

    public interface CanChildScrollUpCallback {
        boolean a();
    }

    public CustomSwipeRefresh(Context r3, AttributeSet r4) {
        super(r3, r4);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout
    public boolean canChildScrollUp() {
        CanChildScrollUpCallback r3 = this.f71960a;
        if (r3 == null) goto L7;
        return r3.a();
    L7:
        return super.canChildScrollUp();
    }

    public void setCanChildScrollUpCallback(CanChildScrollUpCallback r3) {
        this.f71960a = r3;
    }
}
