package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {
    private static final int MIN_DELAY_MS = 500;
    private static final int MIN_SHOW_TIME_MS = 500;
    private final Runnable mDelayedHide;
    private final Runnable mDelayedShow;
    boolean mDismissed;
    boolean mPostedHide;
    boolean mPostedShow;
    long mStartTime;

    public ContentLoadingProgressBar(@NonNull Context r3) {
        this(r3, null);
    }

    public static /* synthetic */ void a(ContentLoadingProgressBar r3) {
        r3.showOnUiThread();
    }

    public static /* synthetic */ void b(ContentLoadingProgressBar r3) {
        r3.hideOnUiThread();
    }

    public static /* synthetic */ void c(ContentLoadingProgressBar r3) {
        r3.mPostedShow = false;
        if (r3.mDismissed == true) goto L6;
        r3.mStartTime = System.currentTimeMillis();
        r3.setVisibility(0);
        return;
    }

    public static /* synthetic */ void d(ContentLoadingProgressBar r3) {
        r3.mPostedHide = false;
        r3.mStartTime = -1;
        r3.setVisibility(8);
    }

    @UiThread
    private void hideOnUiThread() {
        this.mDismissed = true;
        removeCallbacks(this.mDelayedShow);
        this.mPostedShow = false;
        long r3 = System.currentTimeMillis();
        long r4 = this.mStartTime;
        long r5 = r3 - r4;
        if (r5 < 500) goto L5;
    L11:
        setVisibility(8);
        return;
    L5:
        if (r4 == (-1)) goto L11;
        if (this.mPostedHide == true) goto L13;
        postDelayed(this.mDelayedHide, 500 - r5);
        this.mPostedHide = true;
        return;
    }

    private void removeCallbacks() {
        removeCallbacks(this.mDelayedHide);
        removeCallbacks(this.mDelayedShow);
    }

    @UiThread
    private void showOnUiThread() {
        this.mStartTime = -1;
        this.mDismissed = false;
        removeCallbacks(this.mDelayedHide);
        this.mPostedHide = false;
        if (this.mPostedShow == true) goto L6;
        postDelayed(this.mDelayedShow, 500);
        this.mPostedShow = true;
        return;
    }

    public void hide() {
        post(new d(this));
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks();
    }

    public void show() {
        post(new c(this));
    }

    public ContentLoadingProgressBar(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3, r4, 0);
        this.mStartTime = -1;
        this.mPostedHide = false;
        this.mPostedShow = false;
        this.mDismissed = false;
        this.mDelayedHide = new a(this);
        this.mDelayedShow = new b(this);
    }
}
