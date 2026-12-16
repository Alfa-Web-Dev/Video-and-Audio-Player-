package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
class ImageViewUtils {
    private static Field sDrawMatrixField = null;
    private static boolean sDrawMatrixFieldFetched = false;
    private static boolean sTryHiddenAnimateTransform = true;

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        @DoNotInline
        static void animateTransform(ImageView r3, Matrix r4) {
            r3.animateTransform(r4);
        }
    }

    static {
    }

    private ImageViewUtils() {
    }

    static void animateTransform(@NonNull ImageView r3, @Nullable Matrix r4) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        Api29Impl.animateTransform(r3, r4);
        return;
    L6:
        if (r4 != null) goto L11;
        Drawable r5 = r3.getDrawable();
        if (r5 == null) goto L13;
        r5.setBounds(0, 0, (r3.getWidth() - r3.getPaddingLeft()) - r3.getPaddingRight(), (r3.getHeight() - r3.getPaddingTop()) - r3.getPaddingBottom());
        r3.invalidate();
        return;
    L13:
        return;
    L11:
        hiddenAnimateTransform(r3, r4);
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    private static void fetchDrawMatrixField() {
        if (sDrawMatrixFieldFetched == false) goto L9;
        return;
    L9:
        Field r3 = ImageView.class.getDeclaredField("mDrawMatrix");     // Catch: NoSuchFieldException -> L8
        sDrawMatrixField = r3;     // Catch: NoSuchFieldException -> L8
        r3.setAccessible(true);     // Catch: NoSuchFieldException -> L8
    L6:
        sDrawMatrixFieldFetched = true;
    }

    @RequiresApi(21)
    @SuppressLint({"NewApi"})
    private static void hiddenAnimateTransform(@NonNull ImageView r3, @Nullable Matrix r4) {
        if (sTryHiddenAnimateTransform == false) goto L10;
        Api29Impl.animateTransform(r3, r4);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        sTryHiddenAnimateTransform = false;
        return;
    }
}
