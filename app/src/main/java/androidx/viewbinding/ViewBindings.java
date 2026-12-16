package androidx.viewbinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class ViewBindings {
    private ViewBindings() {
    }

    @Nullable
    public static <T extends View> T findChildViewById(View r4, @IdRes int r5) {
        if ((r4 instanceof ViewGroup) == true) goto L5;
        return null;
    L5:
        ViewGroup r6 = (ViewGroup) r4;
        int r3 = r6.getChildCount();
        int r7 = 0;
    L6:
        if (r7 >= r3) goto L11;
        T r8 = (T) r6.getChildAt(r7).findViewById(r5);
        if (r8 != null) goto L9;
        r7 = r7 + 1;
        goto L6
    L9:
        return r8;
    L11:
        return null;
    }
}
