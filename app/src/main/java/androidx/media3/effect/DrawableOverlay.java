package androidx.media3.effect;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class DrawableOverlay extends BitmapOverlay {
    private Bitmap lastBitmap;
    private Drawable lastDrawable;

    public DrawableOverlay() {
    }

    public static DrawableOverlay createStaticDrawableOverlay(final Drawable r3, final StaticOverlaySettings r4) {
        return new AnonymousClass1(r3, r4);
    }

    @Override // androidx.media3.effect.BitmapOverlay
    public Bitmap getBitmap(long r3) {
        Drawable r4 = getDrawable(r3);
        if (r4.equals(this.lastDrawable) == true) goto L13;
        this.lastDrawable = r4;
        Bitmap r5 = this.lastBitmap;
        if (r5 != null) goto L7;
    L10:
        this.lastBitmap = Bitmap.createBitmap(this.lastDrawable.getIntrinsicWidth(), this.lastDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
    L11:
        Canvas r6 = new Canvas(this.lastBitmap);
        r6.drawColor(0, PorterDuff.Mode.CLEAR);
        this.lastDrawable.draw(r6);
        goto L13
    L7:
        if (r5.getWidth() != this.lastDrawable.getIntrinsicWidth()) goto L10;
        if (this.lastBitmap.getHeight() == this.lastDrawable.getIntrinsicHeight()) goto L11;
    L13:
        return (Bitmap) Preconditions.t(this.lastBitmap);
    }

    public abstract Drawable getDrawable(long r3);
}
