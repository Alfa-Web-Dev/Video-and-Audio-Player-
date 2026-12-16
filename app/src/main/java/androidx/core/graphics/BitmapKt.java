package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Point;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0086\b\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0087\b\u001a&\u0010\u000b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H\u0086\b\u001a\u0015\u0010\u0011\u001a\u00020\b*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0013H\u0086\n\u001a\u0015\u0010\u0011\u001a\u00020\b*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0014H\u0086\n\u001a\u001d\u0010\u0015\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0086\n\u001a'\u0010\u0018\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\bH\u0086\b\u001a'\u0010\u001a\u001a\u00020\u000f*\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\b\b\u0001\u0010\u001b\u001a\u00020\u0003H\u0086\n¨\u0006\u001c"}, d2 = {"createBitmap", "Landroid/graphics/Bitmap;", "width", "", "height", "config", "Landroid/graphics/Bitmap$Config;", "hasAlpha", "", "colorSpace", "Landroid/graphics/ColorSpace;", "applyCanvas", "block", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "", "Lkotlin/ExtensionFunctionType;", "contains", "p", "Landroid/graphics/Point;", "Landroid/graphics/PointF;", "get", "x", "y", "scale", "filter", "set", "color", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BitmapKt {
    @NotNull
    public static final Bitmap applyCanvas(@NotNull Bitmap r3, @NotNull Function1<? super Canvas, Unit> r4) {
        r4.invoke(new Canvas(r3));
        return r3;
    }

    public static final boolean contains(@NotNull Bitmap r3, @NotNull Point r4) {
        int r5 = r3.getWidth();
        int r6 = r4.x;
        if (r6 < 0) goto L11;
        if (r6 >= r5) goto L13;
        int r7 = r4.y;
        if (r7 >= 0) goto L8;
        return false;
    L8:
        if (r7 >= r3.getHeight()) goto L15;
        return true;
    L15:
        return false;
    L13:
        return false;
    L11:
        return false;
    }

    @NotNull
    public static final Bitmap createBitmap(int r3, int r4, @NotNull Bitmap.Config r5) {
        return Bitmap.createBitmap(r3, r4, r5);
    }

    public static /* synthetic */ Bitmap createBitmap$default(int r3, int r4, Bitmap.Config r5, int r6, Object r7) {
        if ((r6 & 4) == 0) goto L6;
        r5 = Bitmap.Config.ARGB_8888;
    L6:
        return Bitmap.createBitmap(r3, r4, r5);
    }

    public static final int get(@NotNull Bitmap r3, int r4, int r5) {
        return r3.getPixel(r4, r5);
    }

    @NotNull
    public static final Bitmap scale(@NotNull Bitmap r3, int r4, int r5, boolean r6) {
        return Bitmap.createScaledBitmap(r3, r4, r5, r6);
    }

    public static /* synthetic */ Bitmap scale$default(Bitmap r3, int r4, int r5, boolean r6, int r7, Object r8) {
        if ((r7 & 4) == 0) goto L6;
        r6 = true;
    L6:
        return Bitmap.createScaledBitmap(r3, r4, r5, r6);
    }

    public static final void set(@NotNull Bitmap r3, int r4, int r5, @ColorInt int r6) {
        r3.setPixel(r4, r5, r6);
    }

    public static final boolean contains(@NotNull Bitmap r3, @NotNull PointF r4) {
        float r5 = r4.x;
        if (r5 >= 0.0f) goto L5;
        return false;
    L5:
        if (r5 >= r3.getWidth()) goto L14;
        float r6 = r4.y;
        if (r6 >= 0.0f) goto L9;
        return false;
    L9:
        if (r6 >= r3.getHeight()) goto L16;
        return true;
    L16:
        return false;
    L14:
        return false;
    }

    @RequiresApi(26)
    @SuppressLint({"ClassVerificationFailure"})
    @NotNull
    public static final Bitmap createBitmap(int r3, int r4, @NotNull Bitmap.Config r5, boolean r6, @NotNull ColorSpace r7) {
        return a.a(r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ Bitmap createBitmap$default(int r3, int r4, Bitmap.Config r5, boolean r6, ColorSpace r7, int r8, Object r9) {
        if ((r8 & 4) == 0) goto L6;
        r5 = Bitmap.Config.ARGB_8888;
    L6:
        if ((r8 & 8) == 0) goto L9;
        r6 = true;
    L9:
        if ((r8 & 16) == 0) goto L12;
        r7 = c.a(b.a());
    L12:
        return a.a(r3, r4, r5, r6, r7);
    }
}
