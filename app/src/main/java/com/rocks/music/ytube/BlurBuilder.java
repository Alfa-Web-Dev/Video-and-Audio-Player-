package com.rocks.music.ytube;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/rocks/music/ytube/BlurBuilder;", "", "<init>", "()V", "BITMAP_SCALE", "", "BLUR_RADIUS", "blur", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "image", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BlurBuilder {
    private static final float BITMAP_SCALE = 5.0f;
    private static final float BLUR_RADIUS = 25.0f;

    @NotNull
    public static final BlurBuilder INSTANCE = null;

    static {
        INSTANCE = new BlurBuilder();
    }

    private BlurBuilder() {
    }

    @Nullable
    public final Bitmap blur(@NotNull Context r5, @NotNull Bitmap r6) {
        Intrinsics.h(r5, "context");
        Intrinsics.h(r6, "image");
        int r3 = r6.getWidth();
        int r4 = MathKt.d(r6.getHeight() * BITMAP_SCALE);
        Bitmap r7 = Bitmap.createScaledBitmap(r6, r3, r4, false);
        Intrinsics.g(r7, "createScaledBitmap(...)");
        Bitmap r8 = Bitmap.createBitmap(r7, 0, 0, r3, r4);
        Intrinsics.g(r8, "createBitmap(...)");
        RenderScript r9 = RenderScript.create(r5);
        ScriptIntrinsicBlur r10 = ScriptIntrinsicBlur.create(r9, Element.U8_4(r9));
        Allocation r11 = Allocation.createFromBitmap(r9, r7);
        Allocation r12 = Allocation.createFromBitmap(r9, r8);
        r10.setRadius(BLUR_RADIUS);
        r10.setInput(r11);
        r10.forEach(r12);
        r12.copyTo(r8);
        return r8;
    }
}
