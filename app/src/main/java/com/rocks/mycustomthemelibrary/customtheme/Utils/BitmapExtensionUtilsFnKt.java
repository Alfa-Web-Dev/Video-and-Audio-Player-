package com.rocks.mycustomthemelibrary.customtheme.Utils;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Environment;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig;
import com.rocks.customtheme.ConstantsKt;
import com.rocks.themelibrary.ThemeSharedPreferences;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\t\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\r\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroid/graphics/Bitmap;", "", "scale", "", "radius", "c", "(Landroid/graphics/Bitmap;FI)Landroid/graphics/Bitmap;", "newWidth", "newHeight", "d", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "contrast", "opacity", "a", "(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;", "Landroid/app/Activity;", "activity", "", "e", "(Landroid/graphics/Bitmap;Landroid/app/Activity;)V", "customthemelib_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BitmapExtensionUtilsFnKt {
    public static final Bitmap a(Bitmap r4, float r5, float r6) {
        Intrinsics.h(r4, "<this>");
        if (r4.getConfig() != null) goto L5;
        return r4;
    L5:
        ColorMatrix r3 = new ColorMatrix(new float[]{r5, 0.0f, 0.0f, 0.0f, r6, 0.0f, r5, 0.0f, 0.0f, r6, 0.0f, 0.0f, r5, 0.0f, r6, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        int r7 = r4.getWidth();
        int r8 = r4.getHeight();
        Bitmap.Config r9 = r4.getConfig();
        Intrinsics.e(r9);
        Bitmap r10 = Bitmap.createBitmap(r7, r8, r9);
        Intrinsics.g(r10, "createBitmap(...)");
        Canvas r11 = new Canvas(r10);
        Paint r12 = new Paint();
        r12.setColorFilter(new ColorMatrixColorFilter(r3));
        r11.drawBitmap(r4, 0.0f, 0.0f, r12);
        return r10;
    }

    public static /* synthetic */ Bitmap b(Bitmap r3, float r4, float r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = 1.0f;
    L6:
        return a(r3, r4, r5);
    }

    public static final Bitmap c(Bitmap r38, float r39, int r40) {
        int r3 = r40;
        Intrinsics.h(r38, "<this>");
        Bitmap r4 = Bitmap.createScaledBitmap(r38, Math.round(r38.getWidth() * r39), Math.round(r38.getHeight() * r39), false);
        Bitmap.Config r5 = r4.getConfig();
        if (r5 == null) goto L48;
        Bitmap r6 = r4.copy(r5, true);
        int r8 = r6.getWidth();
        int r12 = r6.getHeight();
        int r7 = r8 * r12;
        int[] r9 = new int[r7];
        Log.e("radiusxxxx", r8 + " " + r12 + " " + r3);
        r6.getPixels(r9, 0, r8, 0, 0, r8, r12);
        int r10 = r8 + (-1);
        int r11 = r12 + (-1);
        int r13 = r3 + r3;
        int r14 = r13 + 1;
        int[] r15 = new int[r7];
        int[] r16 = new int[r7];
        int[] r17 = new int[r7];
        int[] r18 = new int[Math.max(r8, r12)];
        int r19 = (r13 + 2) >> 1;
        int r20 = r19 * r19;
        int r21 = r20 * 256;
        int[] r22 = new int[r21];
        int r23 = 0;
    L5:
        if (r23 >= r21) goto L7;
        r22[r23] = r23 / r20;
        r23 = r23 + 1;
        goto L5
    L7:
        int[][] r24 = new int[r14][];
        int r25 = 0;
    L8:
        if (r25 >= r14) goto L10;
        r24[r25] = new int[3];
        r25 = r25 + 1;
        goto L8
    L10:
        int r26 = r3 + 1;
        int r27 = 0;
        int r110 = 0;
        int r28 = 0;
    L11:
        if (r27 >= r12) goto L28;
        int[][] r29 = r24;
        int r30 = -r3;
        int r210 = 0;
        int r211 = 0;
        int r212 = 0;
        int r213 = 0;
        int r214 = 0;
        int r215 = 0;
        int r216 = 0;
        int r217 = 0;
        int r31 = 0;
    L14:
        if (r30 > r3) goto L20;
        int r33 = r26;
        Bitmap r34 = r6;
        int r32 = r9[r110 + Math.min(r10, Math.max(r30, 0))];
        int[] r35 = r29[r30 + r3];
        r35[0] = (r32 & 16711680) >> 16;
        r35[1] = (r32 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        r35[2] = r32 & 255;
        int r36 = r33 - Math.abs(r30);
        int r37 = r35[0];
        r31 = r31 + (r37 * r36);
        int r41 = r35[1];
        r210 = r210 + (r41 * r36);
        int r310 = r35[2];
        r211 = r211 + (r36 * r310);
        if (r30 <= 0) goto L18;
        r215 = r215 + r37;
        r216 = r216 + r41;
        r217 = r217 + r310;
    L19:
        r30 = r30 + 1;
        r26 = r33;
        r6 = r34;
        goto L14
    L18:
        r212 = r212 + r37;
        r213 = r213 + r41;
        r214 = r214 + r310;
        goto L19
    L20:
        int r311 = r26;
        Bitmap r312 = r6;
        int r42 = r3;
        int r43 = 0;
    L21:
        if (r43 >= r8) goto L27;
        r15[r110] = r22[r31];
        r16[r110] = r22[r210];
        r17[r110] = r22[r211];
        int r313 = r31 - r212;
        int r218 = r210 - r213;
        int r219 = r211 - r214;
        int[] r44 = r29[((r42 - r3) + r14) % r14];
        int r220 = r212 - r44[0];
        int r221 = r213 - r44[1];
        int r222 = r214 - r44[2];
        if (r27 != 0) goto L25;
        int r314 = r43;
        r18[r314] = Math.min((r43 + r3) + 1, r10);
    L26:
        int r45 = r9[r28 + r18[r314]];
        int r315 = (r45 & 16711680) >> 16;
        r44[0] = r315;
        int r316 = (r45 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        r44[1] = r316;
        int r46 = r45 & 255;
        r44[2] = r46;
        int r223 = r215 + r315;
        int r224 = r216 + r316;
        int r225 = r217 + r46;
        r31 = r313 + r223;
        r210 = r218 + r224;
        r211 = r219 + r225;
        r42 = (r42 + 1) % r14;
        int[] r47 = r29[r42 % r14];
        int r48 = r47[0];
        r212 = r220 + r48;
        int r317 = r47[1];
        r213 = r221 + r317;
        int r49 = r47[2];
        r214 = r222 + r49;
        r215 = r223 - r48;
        r216 = r224 - r317;
        r217 = r225 - r49;
        r110 = r110 + 1;
        r43 = r314 + 1;
        goto L21
    L25:
        r314 = r43;
        goto L26
    L27:
        r28 = r28 + r8;
        r27 = r27 + 1;
        r24 = r29;
        r26 = r311;
        r6 = r312;
        goto L11
    L28:
        int[][] r226 = r24;
        int r318 = r26;
        Bitmap r319 = r6;
        int r50 = 0;
    L29:
        if (r50 >= r8) goto L46;
        int r51 = -r3;
        int r52 = r51 * r8;
        int r53 = 0;
        int r54 = 0;
        int r111 = 0;
        int r227 = 0;
        int r228 = 0;
        int r229 = 0;
        int r230 = 0;
        int r231 = 0;
        int r232 = 0;
    L31:
        if (r51 > r3) goto L39;
        int r233 = Math.max(0, r52) + r50;
        int[] r234 = r226[r51 + r40];
        r234[0] = r15[r233];
        r234[1] = r16[r233];
        r234[2] = r17[r233];
        int r55 = r318 - Math.abs(r51);
        r231 = r231 + (r15[r233] * r55);
        r232 = r232 + (r16[r233] * r55);
        r53 = r53 + (r17[r233] * r55);
        if (r51 <= 0) goto L35;
        r228 = r228 + r234[0];
        r229 = r229 + r234[1];
        r230 = r230 + r234[2];
    L36:
        if (r51 >= r11) goto L38;
        r52 = r52 + r8;
    L38:
        r51 = r51 + 1;
        r3 = r40;
        goto L31
    L35:
        r54 = r54 + r234[0];
        r111 = r111 + r234[1];
        r227 = r227 + r234[2];
        goto L36
    L39:
        int r56 = r231;
        int r57 = r232;
        int r58 = 0;
        int r235 = r40;
        int r236 = r50;
    L40:
        if (r58 >= r12) goto L45;
        r9[r236] = (((r9[r236] & ViewCompat.MEASURED_STATE_MASK) | (r22[r56] << 16)) | (r22[r57] << 8)) | r22[r53];
        int r59 = r56 - r54;
        int r60 = r57 - r111;
        int r61 = r53 - r227;
        int[] r237 = r226[((r235 - r40) + r14) % r14];
        int r62 = r54 - r237[0];
        int r112 = r111 - r237[1];
        int r238 = r227 - r237[2];
        int r239 = r58;
        if (r50 != 0) goto L44;
        r18[r239] = Math.min(r239 + r318, r11) * r8;
    L44:
        int r63 = r18[r239] + r50;
        int r240 = r15[r63];
        r237[0] = r240;
        int r320 = r16[r63];
        r237[1] = r320;
        int r64 = r17[r63];
        r237[2] = r64;
        int r241 = r228 + r240;
        int r242 = r229 + r320;
        int r243 = r230 + r64;
        r56 = r59 + r241;
        r57 = r60 + r242;
        r53 = r61 + r243;
        r235 = (r235 + 1) % r14;
        int[] r65 = r226[r235];
        int r244 = r65[0];
        r54 = r62 + r244;
        int r245 = r65[1];
        r111 = r112 + r245;
        int r66 = r65[2];
        r227 = r238 + r66;
        r228 = r241 - r244;
        r229 = r242 - r245;
        r230 = r243 - r66;
        r236 = r236 + r8;
        r58 = r239 + 1;
        goto L40
    L45:
        r50 = r50 + 1;
        r3 = r40;
        goto L29
    L46:
        Log.e("pix", r8 + " " + r12 + " " + r7);
        r319.setPixels(r9, 0, r8, 0, 0, r8, r12);
        return r319;
    L48:
        return r4;
    }

    public static final Bitmap d(Bitmap r4, int r5, int r6) {
        Intrinsics.h(r4, "<this>");
        Bitmap r7 = Bitmap.createBitmap(EngagementPanelDisplayConfig.MIN_WIDTH_DP, 600, Bitmap.Config.ARGB_8888);
        Intrinsics.g(r7, "createBitmap(...)");
        float r8 = EngagementPanelDisplayConfig.MIN_WIDTH_DP;
        float r3 = r8 / r4.getWidth();
        float r9 = 600;
        float r10 = r9 / r4.getHeight();
        float r11 = r8 / 2.0f;
        float r12 = r9 / 2.0f;
        Matrix r13 = new Matrix();
        r13.setScale(r3, r10, r11, r12);
        Canvas r14 = new Canvas(r7);
        r14.setMatrix(r13);
        r14.drawBitmap(r4, r11 - (r4.getWidth() >> 1), r12 - (r4.getHeight() >> 1), new Paint(2));
        return r7;
    }

    public static final void e(Bitmap r5, Activity r6) {
        Intrinsics.h(r5, "<this>");
        Intrinsics.h(r6, "activity");
        File r3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), ConstantsKt.a());
        if (r3.exists() == true) goto L5;
        r3.mkdirs();
    L5:
        File r4 = new File(r3, "Image-" + System.currentTimeMillis() + ".jpg");
        if (r4.exists() == false) goto L13;
        r4.delete();
    L13:
        FileOutputStream r7 = new FileOutputStream(r4);     // Catch: Exception -> L10
        r5.compress(Bitmap.CompressFormat.JPEG, 90, r7);     // Catch: Exception -> L10
        r7.flush();     // Catch: Exception -> L10
        r7.close();     // Catch: Exception -> L10
        ThemeSharedPreferences.Companion r8 = ThemeSharedPreferences.f75123a;     // Catch: Exception -> L10
        String r9 = r4.getAbsolutePath();     // Catch: Exception -> L10
        Intrinsics.g(r9, "getAbsolutePath(...)");     // Catch: Exception -> L10
        r8.b(r6, r9);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
    }
}
