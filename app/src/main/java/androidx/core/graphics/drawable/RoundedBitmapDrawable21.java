package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
class RoundedBitmapDrawable21 extends RoundedBitmapDrawable {
    protected RoundedBitmapDrawable21(Resources r3, Bitmap r4) {
        super(r3, r4);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline r3) {
        updateDstRect();
        r3.setRoundRect(this.mDstRect, getCornerRadius());
    }

    @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
    void gravityCompatApply(int r7, int r8, int r9, Rect r10, Rect r11) {
        Gravity.apply(r7, r8, r9, r10, r11, 0);
    }

    @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
    public boolean hasMipMap() {
        Bitmap r3 = this.mBitmap;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.hasMipMap() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
    public void setMipMap(boolean r3) {
        Bitmap r4 = this.mBitmap;
        if (r4 == null) goto L6;
        r4.setHasMipMap(r3);
        invalidateSelf();
        return;
    }
}
