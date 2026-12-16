package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class DrawableCompat {
    private static final String TAG = "DrawableCompat";
    private static Method sGetLayoutDirectionMethod;
    private static boolean sGetLayoutDirectionMethodFetched;
    private static Method sSetLayoutDirectionMethod;
    private static boolean sSetLayoutDirectionMethodFetched;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static void applyTheme(Drawable r3, Resources.Theme r4) {
            r3.applyTheme(r4);
        }

        static boolean canApplyTheme(Drawable r3) {
            return r3.canApplyTheme();
        }

        static ColorFilter getColorFilter(Drawable r3) {
            return r3.getColorFilter();
        }

        static void inflate(Drawable r3, Resources r4, XmlPullParser r5, AttributeSet r6, Resources.Theme r7) throws XmlPullParserException, IOException {
            r3.inflate(r4, r5, r6, r7);
        }

        static void setHotspot(Drawable r3, float r4, float r5) {
            r3.setHotspot(r4, r5);
        }

        static void setHotspotBounds(Drawable r3, int r4, int r5, int r6, int r7) {
            r3.setHotspotBounds(r4, r5, r6, r7);
        }

        static void setTint(Drawable r3, int r4) {
            r3.setTint(r4);
        }

        static void setTintList(Drawable r3, ColorStateList r4) {
            r3.setTintList(r4);
        }

        static void setTintMode(Drawable r3, PorterDuff.Mode r4) {
            r3.setTintMode(r4);
        }
    }

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        static int getLayoutDirection(Drawable r3) {
            return r3.getLayoutDirection();
        }

        static boolean setLayoutDirection(Drawable r3, int r4) {
            return r3.setLayoutDirection(r4);
        }
    }

    private DrawableCompat() {
    }

    public static void applyTheme(@NonNull Drawable r3, @NonNull Resources.Theme r4) {
        Api21Impl.applyTheme(r3, r4);
    }

    public static boolean canApplyTheme(@NonNull Drawable r3) {
        return Api21Impl.canApplyTheme(r3);
    }

    public static void clearColorFilter(@NonNull Drawable r3) {
        r3.clearColorFilter();
    }

    @ReplaceWith(expression = "drawable.getAlpha()")
    @Deprecated
    public static int getAlpha(@NonNull Drawable r3) {
        return r3.getAlpha();
    }

    @Nullable
    public static ColorFilter getColorFilter(@NonNull Drawable r3) {
        return Api21Impl.getColorFilter(r3);
    }

    public static int getLayoutDirection(@NonNull Drawable r3) {
        return Api23Impl.getLayoutDirection(r3);
    }

    public static void inflate(@NonNull Drawable r3, @NonNull Resources r4, @NonNull XmlPullParser r5, @NonNull AttributeSet r6, @Nullable Resources.Theme r7) throws XmlPullParserException, IOException {
        Api21Impl.inflate(r3, r4, r5, r6, r7);
    }

    @ReplaceWith(expression = "drawable.isAutoMirrored()")
    @Deprecated
    public static boolean isAutoMirrored(@NonNull Drawable r3) {
        return r3.isAutoMirrored();
    }

    @ReplaceWith(expression = "drawable.jumpToCurrentState()")
    @Deprecated
    public static void jumpToCurrentState(@NonNull Drawable r3) {
        r3.jumpToCurrentState();
    }

    @ReplaceWith(expression = "drawable.setAutoMirrored(mirrored)")
    @Deprecated
    public static void setAutoMirrored(@NonNull Drawable r3, boolean r4) {
        r3.setAutoMirrored(r4);
    }

    public static void setHotspot(@NonNull Drawable r3, float r4, float r5) {
        Api21Impl.setHotspot(r3, r4, r5);
    }

    public static void setHotspotBounds(@NonNull Drawable r3, int r4, int r5, int r6, int r7) {
        Api21Impl.setHotspotBounds(r3, r4, r5, r6, r7);
    }

    public static boolean setLayoutDirection(@NonNull Drawable r3, int r4) {
        return Api23Impl.setLayoutDirection(r3, r4);
    }

    public static void setTint(@NonNull Drawable r3, @ColorInt int r4) {
        Api21Impl.setTint(r3, r4);
    }

    public static void setTintList(@NonNull Drawable r3, @Nullable ColorStateList r4) {
        Api21Impl.setTintList(r3, r4);
    }

    public static void setTintMode(@NonNull Drawable r3, @Nullable PorterDuff.Mode r4) {
        Api21Impl.setTintMode(r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Drawable> T unwrap(@NonNull Drawable r3) {
        if ((r3 instanceof WrappedDrawable) == true) goto L5;
        return r3;
    L5:
        return (T) ((WrappedDrawable) r3).getWrappedDrawable();
    }

    @NonNull
    public static Drawable wrap(@NonNull Drawable r3) {
        return r3;
    }
}
