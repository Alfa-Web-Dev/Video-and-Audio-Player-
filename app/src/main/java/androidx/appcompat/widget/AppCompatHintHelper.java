package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: loaded from: classes.dex */
class AppCompatHintHelper {
    private AppCompatHintHelper() {
    }

    static InputConnection onCreateInputConnection(InputConnection r3, EditorInfo r4, View r5) {
        if (r3 != null) goto L4;
    L13:
        return r3;
    L4:
        if (r4.hintText != null) goto L13;
        ViewParent r6 = r5.getParent();
    L7:
        if ((r6 instanceof View) == false) goto L13;
        if ((r6 instanceof WithHint) == true) goto L10;
        r6 = r6.getParent();
        goto L7
    L10:
        r4.hintText = ((WithHint) r6).getHint();
        return r3;
    }
}
