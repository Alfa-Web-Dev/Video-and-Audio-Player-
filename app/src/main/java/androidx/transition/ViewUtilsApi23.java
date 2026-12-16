package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(23)
class ViewUtilsApi23 extends ViewUtilsApi22 {
    private static boolean sTryHiddenSetTransitionVisibility = true;

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        @DoNotInline
        static void setTransitionVisibility(View r3, int r4) {
            o.a(r3, r4);
        }
    }

    static {
    }

    ViewUtilsApi23() {
    }

    @Override // androidx.transition.ViewUtilsApi19
    @SuppressLint({"NewApi"})
    public void setTransitionVisibility(@NonNull View r3, int r4) {
        if (Build.VERSION.SDK_INT != 28) goto L7;
        super.setTransitionVisibility(r3, r4);
        return;
    L7:
        if (sTryHiddenSetTransitionVisibility == false) goto L14;
        Api29Impl.setTransitionVisibility(r3, r4);     // Catch: NoSuchMethodError -> L10
        return;
    L10:
        sTryHiddenSetTransitionVisibility = false;
        return;
    }
}
