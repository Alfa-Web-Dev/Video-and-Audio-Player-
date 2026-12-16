package androidx.core.view;

import android.graphics.Insets;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.ObjectsCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DisplayCutoutCompat {
    private final DisplayCutout mDisplayCutout;

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static DisplayCutout createDisplayCutout(Rect r3, List<Rect> r4) {
            return new DisplayCutout(r3, r4);
        }

        static List<Rect> getBoundingRects(DisplayCutout r3) {
            return r3.getBoundingRects();
        }

        static int getSafeInsetBottom(DisplayCutout r3) {
            return r3.getSafeInsetBottom();
        }

        static int getSafeInsetLeft(DisplayCutout r3) {
            return r3.getSafeInsetLeft();
        }

        static int getSafeInsetRight(DisplayCutout r3) {
            return r3.getSafeInsetRight();
        }

        static int getSafeInsetTop(DisplayCutout r3) {
            return r3.getSafeInsetTop();
        }
    }

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        static DisplayCutout createDisplayCutout(Insets r6, Rect r7, Rect r8, Rect r9, Rect r10) {
            return new DisplayCutout(r6, r7, r8, r9, r10);
        }
    }

    @RequiresApi(30)
    static class Api30Impl {
        private Api30Impl() {
        }

        static DisplayCutout createDisplayCutout(Insets r7, Rect r8, Rect r9, Rect r10, Rect r11, Insets r12) {
            return new DisplayCutout(r7, r8, r9, r10, r11, r12);
        }

        static Insets getWaterfallInsets(DisplayCutout r3) {
            return r3.getWaterfallInsets();
        }
    }

    @RequiresApi(31)
    static class Api31Impl {
        private Api31Impl() {
        }

        @Nullable
        static Path getCutoutPath(DisplayCutout r3) {
            return r3.getCutoutPath();
        }
    }

    @RequiresApi(33)
    static class Api33Impl {
        private Api33Impl() {
        }

        static DisplayCutout createDisplayCutout(Insets r3, Rect r4, Rect r5, Rect r6, Rect r7, Insets r8, Path r9) {
            return new DisplayCutout.Builder().setSafeInsets(r3).setBoundingRectLeft(r4).setBoundingRectTop(r5).setBoundingRectRight(r6).setBoundingRectBottom(r7).setWaterfallInsets(r8).setCutoutPath(r9).build();
        }
    }

    public DisplayCutoutCompat(@Nullable Rect r3, @Nullable List<Rect> r4) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        DisplayCutout r5 = Api28Impl.createDisplayCutout(r3, r4);
    L6:
        this(r5);
        return;
    L5:
        r5 = null;
        goto L6
    }

    private static DisplayCutout constructDisplayCutout(@NonNull androidx.core.graphics.Insets r3, @Nullable Rect r4, @Nullable Rect r5, @Nullable Rect r6, @Nullable Rect r7, @NonNull androidx.core.graphics.Insets r8, @Nullable Path r9) {
        int r10 = Build.VERSION.SDK_INT;
        if (r10 < 33) goto L7;
        return Api33Impl.createDisplayCutout(r3.toPlatformInsets(), r4, r5, r6, r7, r8.toPlatformInsets(), r9);
    L7:
        if (r10 < 30) goto L11;
        return Api30Impl.createDisplayCutout(r3.toPlatformInsets(), r4, r5, r6, r7, r8.toPlatformInsets());
    L11:
        if (r10 < 29) goto L15;
        return Api29Impl.createDisplayCutout(r3.toPlatformInsets(), r4, r5, r6, r7);
    L15:
        if (r10 < 28) goto L27;
        Rect r11 = new Rect(r3.left, r3.top, r3.right, r3.bottom);
        ArrayList r12 = new ArrayList();
        if (r4 == null) goto L19;
        r12.add(r4);
    L19:
        if (r5 == null) goto L21;
        r12.add(r5);
    L21:
        if (r6 == null) goto L23;
        r12.add(r6);
    L23:
        if (r7 == null) goto L26;
        r12.add(r7);
    L26:
        return Api28Impl.createDisplayCutout(r11, r12);
    L27:
        return null;
    }

    static DisplayCutoutCompat wrap(DisplayCutout r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new DisplayCutoutCompat(r3);
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (DisplayCutoutCompat.class == r3.getClass()) goto L10;
        return false;
    L10:
        return ObjectsCompat.equals(this.mDisplayCutout, ((DisplayCutoutCompat) r3).mDisplayCutout);
    }

    @NonNull
    public List<Rect> getBoundingRects() {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return Api28Impl.getBoundingRects(this.mDisplayCutout);
    L7:
        return Collections.EMPTY_LIST;
    }

    @Nullable
    public Path getCutoutPath() {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        return null;
    L5:
        return Api31Impl.getCutoutPath(this.mDisplayCutout);
    }

    public int getSafeInsetBottom() {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return 0;
    L5:
        return Api28Impl.getSafeInsetBottom(this.mDisplayCutout);
    }

    public int getSafeInsetLeft() {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return 0;
    L5:
        return Api28Impl.getSafeInsetLeft(this.mDisplayCutout);
    }

    public int getSafeInsetRight() {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return 0;
    L5:
        return Api28Impl.getSafeInsetRight(this.mDisplayCutout);
    }

    public int getSafeInsetTop() {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return 0;
    L5:
        return Api28Impl.getSafeInsetTop(this.mDisplayCutout);
    }

    @NonNull
    public androidx.core.graphics.Insets getWaterfallInsets() {
        if (Build.VERSION.SDK_INT < 30) goto L7;
        return androidx.core.graphics.Insets.toCompatInsets(Api30Impl.getWaterfallInsets(this.mDisplayCutout));
    L7:
        return androidx.core.graphics.Insets.NONE;
    }

    public int hashCode() {
        DisplayCutout r3 = this.mDisplayCutout;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return s.a(r3);
    }

    @NonNull
    public String toString() {
        return "DisplayCutoutCompat{" + this.mDisplayCutout + "}";
    }

    @RequiresApi(28)
    DisplayCutout unwrap() {
        return this.mDisplayCutout;
    }

    public DisplayCutoutCompat(@NonNull androidx.core.graphics.Insets r8, @Nullable Rect r9, @Nullable Rect r10, @Nullable Rect r11, @Nullable Rect r12, @NonNull androidx.core.graphics.Insets r13) {
        this(constructDisplayCutout(r8, r9, r10, r11, r12, r13, null));
    }

    public DisplayCutoutCompat(@NonNull androidx.core.graphics.Insets r3, @Nullable Rect r4, @Nullable Rect r5, @Nullable Rect r6, @Nullable Rect r7, @NonNull androidx.core.graphics.Insets r8, @Nullable Path r9) {
        this(constructDisplayCutout(r3, r4, r5, r6, r7, r8, r9));
    }

    private DisplayCutoutCompat(DisplayCutout r3) {
        this.mDisplayCutout = r3;
    }
}
