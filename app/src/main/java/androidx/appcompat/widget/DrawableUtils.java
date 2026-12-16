package androidx.appcompat.widget;

import ads_mobile_sdk.ho4;
import ads_mobile_sdk.io4;
import ads_mobile_sdk.jo4;
import ads_mobile_sdk.ko4;
import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.DrawableCompat;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class DrawableUtils {
    private static final int[] CHECKED_STATE_SET = null;
    private static final int[] EMPTY_STATE_SET = null;
    public static final Rect INSETS_NONE = null;

    static class Api18Impl {
        private static final Field sBottom = null;
        private static final Method sGetOpticalInsets = null;
        private static final Field sLeft = null;
        private static final boolean sReflectionSuccessful = false;
        private static final Field sRight = null;
        private static final Field sTop = null;

        static {
            Class<?> r3 = Class.forName("android.graphics.Insets");     // Catch: NoSuchFieldException -> L20 ClassNotFoundException -> L21 NoSuchMethodException -> L22
            Method r4 = Drawable.class.getMethod("getOpticalInsets", null);     // Catch: NoSuchFieldException -> L20 ClassNotFoundException -> L21 NoSuchMethodException -> L22
        L37:
            Field r5 = r3.getField("left");     // Catch: NoSuchFieldException -> L14 ClassNotFoundException -> L16 NoSuchMethodException -> L18
            Field r6 = r3.getField(ViewHierarchyConstants.DIMENSION_TOP_KEY);     // Catch: NoSuchFieldException -> L10 ClassNotFoundException -> L12 NoSuchMethodException -> L13
            Field r7 = r3.getField("right");     // Catch: Throwable -> L9
            Field r8 = r3.getField("bottom");     // Catch: Throwable -> L28
            boolean r9 = true;
        L24:
            if (r9 == false) goto L26;
            sGetOpticalInsets = r4;
            sLeft = r5;
            sTop = r6;
            sRight = r7;
            sBottom = r8;
            sReflectionSuccessful = true;
            return;
        L26:
            sGetOpticalInsets = null;
            sLeft = null;
            sTop = null;
            sRight = null;
            sBottom = null;
            sReflectionSuccessful = false;
            return;
        L23:
            r8 = null;
            r9 = false;
        L9:
            r7 = null;
            goto L23
        L12:
            r6 = null;
        L11:
            r7 = r6;
        L10:
            r6 = null;
        L13:
            r6 = null;
            goto L11
        L16:
            r5 = null;
        L17:
            r6 = r5;
        L14:
            r5 = null;
        L15:
            r6 = r5;
        L18:
            r5 = null;
        L19:
            r6 = r5;
        L21:
            r4 = null;
            r5 = null;
        L20:
            r4 = null;
            r5 = null;
        L22:
            r4 = null;
            r5 = null;
            goto L19
        }

        private Api18Impl() {
        }

        @NonNull
        static Rect getOpticalInsets(@NonNull Drawable r5) {
            if (Build.VERSION.SDK_INT >= 29) goto L11;
            if (sReflectionSuccessful == false) goto L11;
            Object r6 = sGetOpticalInsets.invoke(r5, null);     // Catch: Throwable -> L12
            if (r6 == null) goto L11;
            return new Rect(sLeft.getInt(r6), sTop.getInt(r6), sRight.getInt(r6), sBottom.getInt(r6));
        L11:
            return DrawableUtils.INSETS_NONE;
        }
    }

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        @DoNotInline
        static Insets getOpticalInsets(Drawable r3) {
            return r3.getOpticalInsets();
        }
    }

    static {
        CHECKED_STATE_SET = new int[]{R.attr.state_checked};
        EMPTY_STATE_SET = new int[0];
        INSETS_NONE = new Rect();
    }

    private DrawableUtils() {
    }

    @Deprecated
    public static boolean canSafelyMutateDrawable(@NonNull Drawable r3) {
        return true;
    }

    static void fixDrawable(@NonNull Drawable r3) {
        String r4 = r3.getClass().getName();
        int r5 = Build.VERSION.SDK_INT;
        if (r5 >= 29) goto L5;
        return;
    L5:
        if (r5 < 31) goto L7;
        return;
    L7:
        if ("android.graphics.drawable.ColorStateListDrawable".equals(r4) == false) goto L12;
        forceDrawableStateChange(r3);
        return;
    }

    private static void forceDrawableStateChange(Drawable r3) {
        int[] r4 = r3.getState();
        if (r4 != null) goto L5;
    L8:
        r3.setState(CHECKED_STATE_SET);
    L9:
        r3.setState(r4);
        return;
    L5:
        if (r4.length == 0) goto L8;
        r3.setState(EMPTY_STATE_SET);
        goto L9
    }

    @NonNull
    public static Rect getOpticalBounds(@NonNull Drawable r4) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        Insets r5 = Api29Impl.getOpticalInsets(r4);
        return new Rect(ho4.a(r5), io4.a(r5), jo4.a(r5), ko4.a(r5));
    L7:
        return Api18Impl.getOpticalInsets(DrawableCompat.unwrap(r4));
    }

    public static PorterDuff.Mode parseTintMode(int r3, PorterDuff.Mode r4) {
        if (r3 == 3) goto L21;
        if (r3 == 5) goto L19;
        if (r3 == 9) goto L17;
        switch(r3) {
            case 14: goto L15;
            case 15: goto L13;
            case 16: goto L11;
            default: goto L9;
        };
    L9:
        return r4;
    L11:
        return PorterDuff.Mode.ADD;
    L13:
        return PorterDuff.Mode.SCREEN;
    L15:
        return PorterDuff.Mode.MULTIPLY;
    L17:
        return PorterDuff.Mode.SRC_ATOP;
    L19:
        return PorterDuff.Mode.SRC_IN;
    L21:
        return PorterDuff.Mode.SRC_OVER;
    }
}
