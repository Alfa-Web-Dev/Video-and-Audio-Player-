package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.BitmapCompat;
import androidx.core.view.GravityCompat;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class RoundedBitmapDrawableFactory {
    private static final String TAG = "RoundedBitmapDrawableFa";

    private static class DefaultRoundedBitmapDrawable extends RoundedBitmapDrawable {
        DefaultRoundedBitmapDrawable(Resources r3, Bitmap r4) {
            super(r3, r4);
        }

        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        void gravityCompatApply(int r7, int r8, int r9, Rect r10, Rect r11) {
            GravityCompat.apply(r7, r8, r9, r10, r11, 0);
        }

        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        public boolean hasMipMap() {
            Bitmap r3 = this.mBitmap;
            if (r3 != null) goto L5;
            return false;
        L5:
            if (BitmapCompat.hasMipMap(r3) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
        public void setMipMap(boolean r3) {
            Bitmap r4 = this.mBitmap;
            if (r4 == null) goto L6;
            BitmapCompat.setHasMipMap(r4, r3);
            invalidateSelf();
            return;
        }
    }

    private RoundedBitmapDrawableFactory() {
    }

    @NonNull
    public static RoundedBitmapDrawable create(@NonNull Resources r3, @Nullable Bitmap r4) {
        return new RoundedBitmapDrawable21(r3, r4);
    }

    @NonNull
    public static RoundedBitmapDrawable create(@NonNull Resources r3, @NonNull String r4) {
        RoundedBitmapDrawable r5 = create(r3, BitmapFactory.decodeFile(r4));
        if (r5.getBitmap() != null) goto L5;
        Log.w(TAG, "RoundedBitmapDrawable cannot decode " + r4);
    L5:
        return r5;
    }

    @NonNull
    public static RoundedBitmapDrawable create(@NonNull Resources r3, @NonNull InputStream r4) {
        RoundedBitmapDrawable r5 = create(r3, BitmapFactory.decodeStream(r4));
        if (r5.getBitmap() != null) goto L5;
        Log.w(TAG, "RoundedBitmapDrawable cannot decode " + r4);
    L5:
        return r5;
    }
}
