package androidx.core.util;

import android.util.SizeF;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class SizeFCompat {
    private final float mHeight;
    private final float mWidth;

    @RequiresApi(21)
    private static final class Api21Impl {
        private Api21Impl() {
        }

        @NonNull
        static SizeF toSizeF(@NonNull SizeFCompat r3) {
            Preconditions.checkNotNull(r3);
            return new SizeF(r3.getWidth(), r3.getHeight());
        }

        @NonNull
        static SizeFCompat toSizeFCompat(@NonNull SizeF r3) {
            Preconditions.checkNotNull(r3);
            return new SizeFCompat(r3.getWidth(), r3.getHeight());
        }
    }

    public SizeFCompat(float r3, float r4) {
        this.mWidth = Preconditions.checkArgumentFinite(r3, "width");
        this.mHeight = Preconditions.checkArgumentFinite(r4, "height");
    }

    @NonNull
    @RequiresApi(21)
    public static SizeFCompat toSizeFCompat(@NonNull SizeF r3) {
        return Api21Impl.toSizeFCompat(r3);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SizeFCompat) == true) goto L8;
        return false;
    L8:
        SizeFCompat r6 = (SizeFCompat) r5;
        if (r6.mWidth == this.mWidth) goto L11;
    L13:
        return false;
    L11:
        if (r6.mHeight != this.mHeight) goto L13;
        return true;
    }

    public float getHeight() {
        return this.mHeight;
    }

    public float getWidth() {
        return this.mWidth;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.mWidth) ^ Float.floatToIntBits(this.mHeight);
    }

    @NonNull
    @RequiresApi(21)
    public SizeF toSizeF() {
        return Api21Impl.toSizeF(this);
    }

    @NonNull
    public String toString() {
        return this.mWidth + "x" + this.mHeight;
    }
}
