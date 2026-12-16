package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class PopupWindowCompat {
    private static final String TAG = "PopupWindowCompatApi21";
    private static Method sGetWindowLayoutTypeMethod;
    private static boolean sGetWindowLayoutTypeMethodAttempted;
    private static Field sOverlapAnchorField;
    private static boolean sOverlapAnchorFieldAttempted;
    private static Method sSetWindowLayoutTypeMethod;
    private static boolean sSetWindowLayoutTypeMethodAttempted;

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        static boolean getOverlapAnchor(PopupWindow r3) {
            return r3.getOverlapAnchor();
        }

        static int getWindowLayoutType(PopupWindow r3) {
            return r3.getWindowLayoutType();
        }

        static void setOverlapAnchor(PopupWindow r3, boolean r4) {
            r3.setOverlapAnchor(r4);
        }

        static void setWindowLayoutType(PopupWindow r3, int r4) {
            r3.setWindowLayoutType(r4);
        }
    }

    private PopupWindowCompat() {
    }

    public static boolean getOverlapAnchor(@NonNull PopupWindow r3) {
        return Api23Impl.getOverlapAnchor(r3);
    }

    public static int getWindowLayoutType(@NonNull PopupWindow r3) {
        return Api23Impl.getWindowLayoutType(r3);
    }

    public static void setOverlapAnchor(@NonNull PopupWindow r3, boolean r4) {
        Api23Impl.setOverlapAnchor(r3, r4);
    }

    public static void setWindowLayoutType(@NonNull PopupWindow r3, int r4) {
        Api23Impl.setWindowLayoutType(r3, r4);
    }

    @ReplaceWith(expression = "popup.showAsDropDown(anchor, xoff, yoff, gravity)")
    @Deprecated
    public static void showAsDropDown(@NonNull PopupWindow r3, @NonNull View r4, int r5, int r6, int r7) {
        r3.showAsDropDown(r4, r5, r6, r7);
    }
}
