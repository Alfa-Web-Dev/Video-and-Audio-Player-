package androidx.core.graphics;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes.dex */
public final class BitmapCompat {

    @RequiresApi(27)
    static class Api27Impl {
        private Api27Impl() {
        }

        static Bitmap copyBitmapIfHardware(Bitmap r3) {
            if (r3.getConfig() != Bitmap.Config.HARDWARE) goto L9;
            Bitmap.Config r4 = Bitmap.Config.ARGB_8888;
            if (Build.VERSION.SDK_INT < 31) goto L8;
            r4 = Api31Impl.getHardwareBitmapConfig(r3);
        L8:
            return r3.copy(r4, true);
        L9:
            return r3;
        }

        static Bitmap createBitmapWithSourceColorspace(int r3, int r4, Bitmap r5, boolean r6) {
            Bitmap.Config r7 = r5.getConfig();
            ColorSpace r8 = r5.getColorSpace();
            ColorSpace r9 = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            if (r6 == false) goto L8;
            if (r5.getColorSpace().equals(r9) == true) goto L8;
            r7 = Bitmap.Config.RGBA_F16;
            r8 = r9;
        L13:
            return Bitmap.createBitmap(r3, r4, r7, r5.hasAlpha(), r8);
        L8:
            if (r5.getConfig() != Bitmap.Config.HARDWARE) goto L13;
            r7 = Bitmap.Config.ARGB_8888;
            if (Build.VERSION.SDK_INT < 31) goto L13;
            r7 = Api31Impl.getHardwareBitmapConfig(r5);
            goto L13
        }

        static boolean isAlreadyF16AndLinear(Bitmap r3) {
            ColorSpace r4 = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            if (r3.getConfig() == Bitmap.Config.RGBA_F16) goto L5;
            return false;
        L5:
            if (r3.getColorSpace().equals(r4) == false) goto L10;
            return true;
        L10:
            return false;
        }
    }

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        static void setPaintBlendMode(Paint r3) {
            r3.setBlendMode(BlendMode.SRC);
        }
    }

    @RequiresApi(31)
    static class Api31Impl {
        private Api31Impl() {
        }

        static Bitmap.Config getHardwareBitmapConfig(Bitmap r3) {
            if (r3.getHardwareBuffer().getFormat() != 22) goto L7;
            return Bitmap.Config.RGBA_F16;
        L7:
            return Bitmap.Config.ARGB_8888;
        }
    }

    private BitmapCompat() {
    }

    @NonNull
    public static Bitmap createScaledBitmap(@NonNull Bitmap r20, int r21, int r22, @Nullable Rect r23, boolean r24) {
        if (r21 <= 0) goto L143;
        if (r22 <= 0) goto L143;
        if (r23 != null) goto L7;
    L19:
        int r4 = Build.VERSION.SDK_INT;
        if (r4 < 27) goto L22;
        Bitmap r6 = Api27Impl.copyBitmapIfHardware(r20);
    L23:
        if (r23 == null) goto L25;
        int r7 = r23.width();
    L26:
        if (r23 == null) goto L28;
        int r8 = r23.height();
    L29:
        float r9 = r21 / r7;
        float r10 = r22 / r8;
        if (r23 == null) goto L32;
        int r12 = r23.left;
    L33:
        if (r23 == null) goto L35;
        int r3 = r23.top;
    L37:
        if (r12 != 0) goto L49;
        if (r3 != 0) goto L49;
        if (r21 != r20.getWidth()) goto L49;
        if (r22 != r20.getHeight()) goto L49;
        if (r20.isMutable() == false) goto L48;
        if (r20 != r6) goto L48;
        return r20.copy(r20.getConfig(), true);
    L48:
        return r6;
    L49:
        Paint r14 = new Paint(1);
        r14.setFilterBitmap(true);
        if (r4 < 29) goto L52;
        Api29Impl.setPaintBlendMode(r14);
    L53:
        if (r7 != r21) goto L57;
        if (r8 != r22) goto L57;
        Bitmap r5 = Bitmap.createBitmap(r21, r22, r6.getConfig());
        new Canvas(r5).drawBitmap(r6, -r12, -r3, r14);
        return r5;
    L57:
        double r16 = Math.log(2.0d);
        if (r9 <= 1.0f) goto L61;
        double r11 = Math.ceil(Math.log(r9) / r16);
    L60:
        int r13 = (int) r11;
        if (r10 <= 1065353216(0x3f800000, float:1.0)) goto L66;
        double r15 = Math.ceil(Math.log(r10) / r16);
    L65:
        int r17 = (int) r15;
        if (r24 == false) goto L78;
        if (r4 < 27) goto L78;
        if (Api27Impl.isAlreadyF16AndLinear(r20) == true) goto L78;
        if (r13 <= 0) goto L73;
        int r18 = sizeAtStep(r7, r21, 1, r13);
    L74:
        if (r17 <= 0) goto L76;
        int r19 = sizeAtStep(r8, r22, 1, r17);
    L77:
        Bitmap r25 = Api27Impl.createBitmapWithSourceColorspace(r18, r19, r20, true);
        new Canvas(r25).drawBitmap(r6, -r12, -r3, r14);
        Bitmap r26 = r6;
        r6 = r25;
        Bitmap r27 = r26;
        int r110 = 1;
        r3 = 0;
        int r111 = 0;
    L79:
        Rect r112 = new Rect(r111, r3, r7, r8);
        Rect r28 = new Rect();
        int r113 = r13;
        int r114 = r17;
    L80:
        if (r113 != 0) goto L87;
        if (r114 != 0) goto L87;
        if (r27 == r20) goto L86;
        if (r27 == null) goto L86;
        r27.recycle();
    L86:
        return r6;
    L87:
        if (r113 >= 0) goto L89;
        r113 = r113 + 1;
    L91:
        if (r114 >= 0) goto L94;
        r114 = r114 + 1;
    L93:
        int r115 = r114;
        int r116 = r110;
        int r117 = r113;
        r28.set(0, 0, sizeAtStep(r7, r21, r113, r13), sizeAtStep(r8, r22, r115, r17));
        if (r117 != 0) goto L100;
        if (r115 != 0) goto L100;
        boolean r29 = true;
    L101:
        if (r27 != null) goto L103;
    L107:
        boolean r118 = false;
    L108:
        if (r27 == null) goto L122;
        if (r27 == r20) goto L122;
        if (r24 == false) goto L116;
        boolean r119 = r29;
        if (Build.VERSION.SDK_INT >= 27) goto L114;
    L117:
        if (r119 == false) goto L121;
        if (r118 == false) goto L123;
        if (r116 == 0) goto L121;
    L123:
        if (r27 == r20) goto L126;
        if (r27 == null) goto L126;
        r27.recycle();
    L126:
        if (r117 <= 0) goto L128;
        int r30 = r116;
    L129:
        int r31 = sizeAtStep(r7, r21, r30, r13);
        if (r115 <= 0) goto L132;
        int r32 = r116;
    L133:
        int r33 = sizeAtStep(r8, r22, r32, r17);
        char r120 = 27;
        if (Build.VERSION.SDK_INT < 27) goto L140;
        if (r24 == false) goto L138;
        if (r119 == true) goto L138;
        boolean r121 = true;
    L139:
        r27 = Api27Impl.createBitmapWithSourceColorspace(r31, r33, r20, r121);
    L141:
        new Canvas(r27).drawBitmap(r6, r112, r28, r14);
        r112.set(r28);
        Bitmap r34 = r6;
        r6 = r27;
        r27 = r34;
        r114 = r115;
        r110 = r116;
        r113 = r117;
    L138:
        r121 = false;
        goto L139
    L140:
        r27 = Bitmap.createBitmap(r31, r33, r6.getConfig());
        goto L141
    L132:
        r32 = r115;
        goto L133
    L128:
        r30 = r117;
    L121:
        r120 = 27;
        goto L141
    L114:
        if (Api27Impl.isAlreadyF16AndLinear(r27) == false) goto L123;
    L116:
        r119 = r29;
    L122:
        r119 = r29;
        goto L123
    L103:
        if (r27.getWidth() != r21) goto L107;
        if (r27.getHeight() != r22) goto L107;
        r118 = true;
    L100:
        r29 = false;
        goto L101
    L94:
        if (r114 <= 0) goto L93;
        r114 = r114 - 1;
        goto L93
    L89:
        if (r113 <= 0) goto L91;
        r113 = r113 - 1;
        goto L91
    L76:
        r19 = r8;
        goto L77
    L73:
        r18 = r7;
    L78:
        r27 = null;
        r111 = r12;
        r110 = 0;
        goto L79
    L66:
        r15 = Math.floor(Math.log(r10) / r16);
        goto L65
    L61:
        r11 = Math.floor(Math.log(r9) / r16);
        goto L60
    L52:
        r14.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        goto L53
    L35:
        r3 = 0;
        goto L37
    L32:
        r12 = 0;
        goto L33
    L28:
        r8 = r20.getHeight();
        goto L29
    L25:
        r7 = r20.getWidth();
        goto L26
    L22:
        r6 = r20;
        goto L23
    L7:
        if (r23.isEmpty() == true) goto L18;
        if (r23.left < 0) goto L18;
        if (r23.right > r20.getWidth()) goto L18;
        if (r23.top < 0) goto L18;
        if (r23.bottom <= r20.getHeight()) goto L19;
    L18:
        throw new IllegalArgumentException("srcRect must be contained by srcBm!");
    L143:
        throw new IllegalArgumentException("dstW and dstH must be > 0!");
    }

    @ReplaceWith(expression = "bitmap.getAllocationByteCount()")
    @Deprecated
    public static int getAllocationByteCount(@NonNull Bitmap r3) {
        return r3.getAllocationByteCount();
    }

    @ReplaceWith(expression = "bitmap.hasMipMap()")
    @Deprecated
    public static boolean hasMipMap(@NonNull Bitmap r3) {
        return r3.hasMipMap();
    }

    @ReplaceWith(expression = "bitmap.setHasMipMap(hasMipMap)")
    @Deprecated
    public static void setHasMipMap(@NonNull Bitmap r3, boolean r4) {
        r3.setHasMipMap(r4);
    }

    @VisibleForTesting
    static int sizeAtStep(int r3, int r4, int r5, int r6) {
        if (r5 != 0) goto L5;
        return r4;
    L5:
        if (r5 <= 0) goto L9;
        return r3 * (1 << (r6 - r5));
    L9:
        return r4 << ((-r5) - 1);
    }
}
