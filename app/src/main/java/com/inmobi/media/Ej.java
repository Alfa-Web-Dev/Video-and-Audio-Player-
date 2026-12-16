package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Ej implements M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f46510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46511b;

    public Ej(String r3, byte[] r4) {
        Intrinsics.h(r4, "imageBytes");
        Intrinsics.h(r3, "location");
        this.f46510a = r4;
        this.f46511b = r3;
    }

    @Override // com.inmobi.media.M0
    public final Object a() {
        byte[] r3 = this.f46510a;
        Bitmap r4 = BitmapFactory.decodeByteArray(r3, 0, r3.length);
        Intrinsics.e(r4);
        return a(r4);
    }

    public final String a(Bitmap r6) {
        String r3 = UUID.randomUUID().toString();
        Intrinsics.g(r3, "toString(...)");
        String r4 = r3 + ".jpg";
        File r5 = new File(this.f46511b);
        if (r5.exists() == true) goto L5;
        r5.mkdirs();
    L5:
        r6.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(new File(this.f46511b + "/" + r4)));
        return this.f46511b + "/" + r4;
    }
}
