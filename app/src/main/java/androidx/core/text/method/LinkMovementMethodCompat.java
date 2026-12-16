package androidx.core.text.method;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.Touch;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.core.os.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public class LinkMovementMethodCompat extends LinkMovementMethod {
    private static LinkMovementMethodCompat sInstance;

    private LinkMovementMethodCompat() {
    }

    @NonNull
    public static LinkMovementMethodCompat getInstance() {
        if (sInstance != null) goto L6;
        sInstance = new LinkMovementMethodCompat();
    L6:
        return sInstance;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public boolean onTouchEvent(@Nullable TextView r5, @Nullable Spannable r6, @Nullable MotionEvent r7) {
        if (BuildCompat.isAtLeastV() == true) goto L19;
        int r3 = r7.getAction();
        if (r3 == 1) goto L7;
        if (r3 != 0) goto L19;
    L7:
        int r4 = (int) r7.getX();
        int r8 = (int) r7.getY();
        int r9 = r4 - r5.getTotalPaddingLeft();
        int r10 = r8 - r5.getTotalPaddingTop();
        int r11 = r9 + r5.getScrollX();
        int r12 = r10 + r5.getScrollY();
        Layout r13 = r5.getLayout();
        if (r12 >= 0) goto L10;
    L16:
        Selection.removeSelection(r6);
        return Touch.onTouchEvent(r5, r6, r7);
    L10:
        if (r12 > r13.getHeight()) goto L16;
        int r14 = r13.getLineForVertical(r12);
        float r15 = r11;
        if (r15 < r13.getLineLeft(r14)) goto L16;
        if (r15 > r13.getLineRight(r14)) goto L16;
    L19:
        return super.onTouchEvent(r5, r6, r7);
    }
}
