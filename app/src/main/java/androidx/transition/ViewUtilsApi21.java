package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(21)
class ViewUtilsApi21 extends ViewUtilsApi19 {
    private static boolean sTryHiddenSetAnimationMatrix = true;
    private static boolean sTryHiddenTransformMatrixToGlobal = true;
    private static boolean sTryHiddenTransformMatrixToLocal = true;

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        @DoNotInline
        static void setAnimationMatrix(View r3, Matrix r4) {
            k.a(r3, r4);
        }

        @DoNotInline
        static void transformMatrixToGlobal(View r3, Matrix r4) {
            l.a(r3, r4);
        }

        @DoNotInline
        static void transformMatrixToLocal(View r3, Matrix r4) {
            m.a(r3, r4);
        }
    }

    static {
    }

    ViewUtilsApi21() {
    }

    @Override // androidx.transition.ViewUtilsApi19
    @SuppressLint({"NewApi"})
    public void setAnimationMatrix(@NonNull View r3, @Nullable Matrix r4) {
        if (sTryHiddenSetAnimationMatrix == false) goto L10;
        Api29Impl.setAnimationMatrix(r3, r4);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        sTryHiddenSetAnimationMatrix = false;
        return;
    }

    @Override // androidx.transition.ViewUtilsApi19
    @SuppressLint({"NewApi"})
    public void transformMatrixToGlobal(@NonNull View r3, @NonNull Matrix r4) {
        if (sTryHiddenTransformMatrixToGlobal == false) goto L10;
        Api29Impl.transformMatrixToGlobal(r3, r4);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        sTryHiddenTransformMatrixToGlobal = false;
        return;
    }

    @Override // androidx.transition.ViewUtilsApi19
    @SuppressLint({"NewApi"})
    public void transformMatrixToLocal(@NonNull View r3, @NonNull Matrix r4) {
        if (sTryHiddenTransformMatrixToLocal == false) goto L10;
        Api29Impl.transformMatrixToLocal(r3, r4);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        sTryHiddenTransformMatrixToLocal = false;
        return;
    }
}
