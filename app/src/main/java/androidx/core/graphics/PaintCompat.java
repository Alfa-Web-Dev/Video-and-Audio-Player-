package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class PaintCompat {
    private static final String EM_STRING = "m";
    private static final String TOFU_STRING = "\udfffd";
    private static final ThreadLocal<Pair<Rect, Rect>> sRectThreadLocal = null;

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        static boolean hasGlyph(Paint r3, String r4) {
            return r3.hasGlyph(r4);
        }
    }

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        static void setBlendMode(Paint r3, Object r4) {
            r3.setBlendMode((BlendMode) r4);
        }
    }

    static {
        sRectThreadLocal = new ThreadLocal();
    }

    private PaintCompat() {
    }

    public static boolean hasGlyph(@NonNull Paint r3, @NonNull String r4) {
        return Api23Impl.hasGlyph(r3, r4);
    }

    private static Pair<Rect, Rect> obtainEmptyRects() {
        ThreadLocal<Pair<Rect, Rect>> r3 = sRectThreadLocal;
        Pair<Rect, Rect> r4 = r3.get();
        if (r4 != null) goto L6;
        Pair<Rect, Rect> r5 = new Pair(new Rect(), new Rect());
        r3.set(r5);
        return r5;
    L6:
        r4.first.setEmpty();
        r4.second.setEmpty();
        return r4;
    }

    public static boolean setBlendMode(@NonNull Paint r4, @Nullable BlendModeCompat r5) {
        PorterDuffXfermode r3 = null;
        Object r6 = null;
        if (Build.VERSION.SDK_INT < 29) goto L8;
        if (r5 == null) goto L6;
        r6 = BlendModeUtils.Api29Impl.obtainBlendModeFromCompat(r5);
    L6:
        Api29Impl.setBlendMode(r4, r6);
        return true;
    L8:
        if (r5 == null) goto L17;
        PorterDuff.Mode r7 = BlendModeUtils.obtainPorterDuffFromCompat(r5);
        if (r7 == null) goto L12;
        r3 = new PorterDuffXfermode(r7);
    L12:
        r4.setXfermode(r3);
        if (r7 == null) goto L15;
        return true;
    L15:
        return false;
    L17:
        r4.setXfermode(null);
        return true;
    }
}
