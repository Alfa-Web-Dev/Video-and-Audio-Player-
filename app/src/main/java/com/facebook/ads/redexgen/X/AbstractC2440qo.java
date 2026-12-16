package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2440qo {
    public static Bitmap A00(Bitmap r8) {
        Matrix r7 = new Matrix();
        r7.setScale(-1.0f, 1.0f);
        r7.postTranslate(r8.getWidth(), 0.0f);
        return Bitmap.createBitmap(r8, 0, 0, r8.getWidth(), r8.getHeight(), r7, true);
    }

    public static Bitmap A01(EnumC2439qn r3) {
        byte[] r4 = Base64.decode(r3.A01(AbstractC2388px.A02), 0);
        return BitmapFactory.decodeByteArray(r4, 0, r4.length);
    }

    public static Bitmap A02(EnumC2439qn r3) {
        byte[] r4 = Base64.decode(r3.A01(AbstractC2388px.A02), 0);
        return A00(BitmapFactory.decodeByteArray(r4, 0, r4.length));
    }

    public static Drawable A03(C0952Hc r3, EnumC2439qn r4) {
        return new BitmapDrawable(r3.getResources(), A01(r4));
    }
}
