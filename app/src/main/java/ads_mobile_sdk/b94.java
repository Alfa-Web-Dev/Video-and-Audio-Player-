package ads_mobile_sdk;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class b94 {
    public static void a(Context r3, View r4, String r5) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "view");
        r4.setClickable(false);
        r4.setFocusable(false);
        if (TextUtils.isEmpty(r5) == true) goto L21;
        Context r6 = r3.getApplicationContext();
        if (r6 == null) goto L9;
        r3 = r6;
    L9:
        Resources r7 = r3.getResources();
        if (r7 == null) goto L22;
        DisplayMetrics r8 = r7.getDisplayMetrics();
        if (r8 == null) goto L23;
        byte[] r9 = Base64.decode(r5, 0);     // Catch: IllegalArgumentException -> L18
        Intrinsics.e(r9);     // Catch: IllegalArgumentException -> L18
        BitmapDrawable r10 = new BitmapDrawable(r7, BitmapFactory.decodeByteArray(r9, 0, r9.length));
        r10.setTargetDensity(r8.densityDpi);
        Shader.TileMode r11 = Shader.TileMode.REPEAT;
        r10.setTileModeXY(r11, r11);
        r4.setBackground(r10);
        return;
    L24:
        return;
    L23:
        return;
    L22:
        return;
    }
}
