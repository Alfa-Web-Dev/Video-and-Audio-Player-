package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
class ViewUtilsApi19 {
    private static final String TAG = "ViewUtilsApi19";
    private static final int VISIBILITY_MASK = 12;
    private static boolean sSetFrameFetched = false;
    private static Method sSetFrameMethod = null;
    private static boolean sTryHiddenTransitionAlpha = true;
    private static Field sViewFlagsField;
    private static boolean sViewFlagsFieldFetched;
    private float[] mMatrixValues;

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        @DoNotInline
        static float getTransitionAlpha(View r3) {
            return j.a(r3);
        }

        @DoNotInline
        static void setTransitionAlpha(View r3, float r4) {
            i.a(r3, r4);
        }
    }

    static {
    }

    ViewUtilsApi19() {
    }

    @SuppressLint({"PrivateApi", "SoonBlockedPrivateApi"})
    private void fetchSetFrame() {
        if (sSetFrameFetched == false) goto L11;
        return;
    L11:
        Class r3 = Integer.TYPE;     // Catch: NoSuchMethodException -> L7
        Method r4 = View.class.getDeclaredMethod("setFrame", new Class[]{r3, r3, r3, r3});     // Catch: NoSuchMethodException -> L7
        sSetFrameMethod = r4;     // Catch: NoSuchMethodException -> L7
        r4.setAccessible(true);     // Catch: NoSuchMethodException -> L7
    L9:
        sSetFrameFetched = true;
        return;
    L7:
        e = move-exception;
        Log.i(TAG, "Failed to retrieve setFrame method", e);
        goto L9
    }

    public void clearNonTransitionAlpha(@NonNull View r3) {
    }

    @SuppressLint({"NewApi"})
    public float getTransitionAlpha(@NonNull View r3) {
        if (sTryHiddenTransitionAlpha == false) goto L8;
        return Api29Impl.getTransitionAlpha(r3);
    L6:
        sTryHiddenTransitionAlpha = false;
    L8:
        return r3.getAlpha();
    }

    public void saveNonTransitionAlpha(@NonNull View r3) {
    }

    public void setAnimationMatrix(@NonNull View r10, @Nullable Matrix r11) {
        if (r11 != null) goto L5;
    L16:
        r10.setPivotX(r10.getWidth() / 2);
        r10.setPivotY(r10.getHeight() / 2);
        r10.setTranslationX(0.0f);
        r10.setTranslationY(0.0f);
        r10.setScaleX(1.0f);
        r10.setScaleY(1.0f);
        r10.setRotation(0.0f);
        return;
    L5:
        if (r11.isIdentity() == true) goto L16;
        float[] r3 = this.mMatrixValues;
        if (r3 != null) goto L10;
        r3 = new float[9];
        this.mMatrixValues = r3;
    L10:
        r11.getValues(r3);
        float r12 = r3[3];
        float r4 = (float) Math.sqrt(1.0f - (r12 * r12));
        if (r3[0] >= 0.0f) goto L13;
        int r5 = -1;
    L14:
        float r6 = r4 * r5;
        float r13 = (float) Math.toDegrees(Math.atan2(r12, r6));
        float r7 = r3[0] / r6;
        float r8 = r3[4] / r6;
        float r9 = r3[2];
        float r14 = r3[5];
        r10.setPivotX(0.0f);
        r10.setPivotY(0.0f);
        r10.setTranslationX(r9);
        r10.setTranslationY(r14);
        r10.setRotation(r13);
        r10.setScaleX(r7);
        r10.setScaleY(r8);
        return;
    L13:
        r5 = 1;
        goto L14
    }

    @SuppressLint({"BanUncheckedReflection"})
    public void setLeftTopRightBottom(@NonNull View r3, int r4, int r5, int r6, int r7) {
        fetchSetFrame();
        Method r8 = sSetFrameMethod;
        if (r8 != null) goto L11;
        return;
    L11:
        r8.invoke(r3, new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6), Integer.valueOf(r7)});     // Catch: InvocationTargetException -> L6 IllegalAccessException -> L10
        return;
    L6:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    }

    @SuppressLint({"NewApi"})
    public void setTransitionAlpha(@NonNull View r3, float r4) {
        if (sTryHiddenTransitionAlpha == true) goto L9;
    L7:
        r3.setAlpha(r4);
        return;
    L9:
        Api29Impl.setTransitionAlpha(r3, r4);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        sTryHiddenTransitionAlpha = false;
        goto L7
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public void setTransitionVisibility(@NonNull View r4, int r5) {
        if (sViewFlagsFieldFetched == false) goto L16;
    L9:
        Field r3 = sViewFlagsField;
        if (r3 == null) goto L18;
        int r6 = r3.getInt(r4);     // Catch: IllegalAccessException -> L13
        sViewFlagsField.setInt(r4, r5 | (r6 & (-13)));     // Catch: IllegalAccessException -> L13
        return;
    L19:
        return;
    L18:
        return;
    L16:
        Field r7 = View.class.getDeclaredField("mViewFlags");     // Catch: NoSuchFieldException -> L7
        sViewFlagsField = r7;     // Catch: NoSuchFieldException -> L7
        r7.setAccessible(true);     // Catch: NoSuchFieldException -> L7
    L8:
        sViewFlagsFieldFetched = true;
    L7:
        Log.i(TAG, "fetchViewFlagsField: ");
        goto L8
    }

    public void transformMatrixToGlobal(@NonNull View r3, @NonNull Matrix r4) {
        Object r5 = r3.getParent();
        if ((r5 instanceof View) == false) goto L5;
        View r6 = (View) r5;
        transformMatrixToGlobal(r6, r4);
        r4.preTranslate(-r6.getScrollX(), -r6.getScrollY());
    L5:
        r4.preTranslate(r3.getLeft(), r3.getTop());
        Matrix r7 = r3.getMatrix();
        if (r7.isIdentity() == true) goto L9;
        r4.preConcat(r7);
        return;
    }

    public void transformMatrixToLocal(@NonNull View r3, @NonNull Matrix r4) {
        Object r5 = r3.getParent();
        if ((r5 instanceof View) == false) goto L5;
        View r6 = (View) r5;
        transformMatrixToLocal(r6, r4);
        r4.postTranslate(r6.getScrollX(), r6.getScrollY());
    L5:
        r4.postTranslate(-r3.getLeft(), -r3.getTop());
        Matrix r7 = r3.getMatrix();
        if (r7.isIdentity() == true) goto L11;
        Matrix r8 = new Matrix();
        if (r7.invert(r8) == false) goto L12;
        r4.postConcat(r8);
        return;
    L12:
        return;
    }
}
