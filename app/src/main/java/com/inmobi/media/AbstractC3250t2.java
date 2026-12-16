package com.inmobi.media;

import android.graphics.Bitmap;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3250t2 implements M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdConfig.AdQualityConfig f49275a;

    public AbstractC3250t2(AdConfig.AdQualityConfig r3) {
        Intrinsics.h(r3, "adQualityConfig");
        this.f49275a = r3;
    }

    public final Bitmap a(Bitmap r15) {
        Intrinsics.h(r15, "bitmap");
        double r3 = (((double) this.f49275a.getResizedPercentage()) / 100.0d) * r15.getWidth();
        double r6 = (((double) this.f49275a.getResizedPercentage()) / 100.0d) * r15.getHeight();
        Bitmap r4 = Bitmap.createScaledBitmap(r15, (int) r3, (int) r6, true);
        Intrinsics.g(r4, "createScaledBitmap(...)");
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();
        r15.compress(Bitmap.CompressFormat.JPEG, 100, r5);
        int r16 = r5.toByteArray().length;
        if (r16 > this.f49275a.getMaxImageSize()) goto L6;
        return r4;
    L6:
        if (r16 <= this.f49275a.getMaxImageSize()) goto L13;
        double r10 = Math.sqrt(((double) this.f49275a.getMaxImageSize()) / ((double) r16));
        r3 = r3 * r10;
        r6 = r6 * r10;
        if (Math.floor(r3) > 0.0d) goto L12;
        if (Math.floor(r6) > 0.0d) goto L12;
        return r4;
    L12:
        r4 = Bitmap.createScaledBitmap(r4, (int) Math.floor(r3), (int) Math.floor(r6), true);
        Intrinsics.g(r4, "createScaledBitmap(...)");
        r5.reset();
        r4.compress(Bitmap.CompressFormat.JPEG, 100, r5);
        r16 = r5.toByteArray().length;
        goto L6
    L13:
        r5.size();
        return r4;
    }
}
