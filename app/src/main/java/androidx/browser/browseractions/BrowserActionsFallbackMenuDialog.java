package androidx.browser.browseractions;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class BrowserActionsFallbackMenuDialog extends Dialog {
    private static final long ENTER_ANIMATION_DURATION_MS = 250;
    private static final long EXIT_ANIMATION_DURATION_MS = 150;
    private final View mContentView;

    BrowserActionsFallbackMenuDialog(Context r3, View r4) {
        super(r3);
        this.mContentView = r4;
    }

    static /* synthetic */ void access$001(BrowserActionsFallbackMenuDialog r3) {
        super.dismiss();
    }

    private void startAnimation(final boolean r6) {
        float r3 = 1.0f;
        if (r6 == false) goto L5;
        float r4 = 0.0f;
    L6:
        if (r6 == true) goto L9;
        r3 = 0.0f;
    L9:
        if (r6 == false) goto L11;
        long r5 = ENTER_ANIMATION_DURATION_MS;
    L12:
        this.mContentView.setScaleX(r4);
        this.mContentView.setScaleY(r4);
        this.mContentView.animate().scaleX(r3).scaleY(r3).setDuration(r5).setInterpolator(new LinearOutSlowInInterpolator()).setListener(new AnonymousClass1(this, r6)).start();
        return;
    L11:
        r5 = 150;
        goto L12
    L5:
        r4 = 1.0f;
        goto L6
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        startAnimation(false);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent r3) {
        if (r3.getAction() != 0) goto L6;
        dismiss();
        return true;
    L6:
        return false;
    }

    @Override // android.app.Dialog
    public void show() {
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        startAnimation(true);
        super.show();
    }
}
