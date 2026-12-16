package androidx.media3.effect;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class TextOverlay extends BitmapOverlay {
    public static final int TEXT_SIZE_PIXELS = 100;
    private Bitmap lastBitmap;
    private SpannableString lastText;

    public TextOverlay() {
    }

    @SuppressLint({"InlinedApi"})
    private StaticLayout createStaticLayout(SpannableString r3, TextPaint r4, int r5) {
        return StaticLayout.Builder.obtain(r3, 0, r3.length(), r4, r5).build();
    }

    public static TextOverlay createStaticTextOverlay(final SpannableString r3) {
        return new AnonymousClass1(r3);
    }

    private int getSpannedTextWidth(SpannableString r4, TextPaint r5) {
        int r3 = 0;
        StaticLayout r6 = createStaticLayout(r4, r5, (int) r5.measureText(r4, 0, r4.length()));
        int r7 = r6.getLineCount();
        float r8 = 0.0f;
    L3:
        if (r3 >= r7) goto L6;
        r8 = r8 + r6.getLineWidth(r3);
        r3 = r3 + 1;
        goto L3
    L6:
        return (int) Math.ceil(r8);
    }

    @Override // androidx.media3.effect.BitmapOverlay
    public Bitmap getBitmap(long r3) {
        SpannableString r4 = getText(r3);
        if (r4.equals(this.lastText) == true) goto L13;
        this.lastText = r4;
        TextPaint r5 = new TextPaint();
        r5.setTextSize(100.0f);
        StaticLayout r6 = createStaticLayout(r4, r5, getSpannedTextWidth(r4, r5));
        Bitmap r7 = this.lastBitmap;
        if (r7 != null) goto L7;
    L10:
        this.lastBitmap = Bitmap.createBitmap(r6.getWidth(), r6.getHeight(), Bitmap.Config.ARGB_8888);
    L11:
        Canvas r8 = new Canvas((Bitmap) Preconditions.t(this.lastBitmap));
        r8.drawColor(0, PorterDuff.Mode.CLEAR);
        r6.draw(r8);
        goto L13
    L7:
        if (r7.getWidth() != r6.getWidth()) goto L10;
        if (this.lastBitmap.getHeight() == r6.getHeight()) goto L11;
    L13:
        return (Bitmap) Preconditions.t(this.lastBitmap);
    }

    public abstract SpannableString getText(long r3);

    public static TextOverlay createStaticTextOverlay(final SpannableString r3, final StaticOverlaySettings r4) {
        return new AnonymousClass2(r3, r4);
    }
}
