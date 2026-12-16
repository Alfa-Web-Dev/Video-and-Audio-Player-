package androidx.media3.effect;

import android.graphics.Matrix;
import androidx.annotation.FloatRange;
import androidx.media3.common.C;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Presentation implements MatrixTransformation {
    private static final float ASPECT_RATIO_UNSET = -1.0f;
    public static final int LAYOUT_SCALE_TO_FIT = 0;
    public static final int LAYOUT_SCALE_TO_FIT_WITH_CROP = 1;
    public static final int LAYOUT_STRETCH_TO_FIT = 2;
    private final int divisor;
    private final int layout;
    private float outputHeight;
    private float outputWidth;
    private final boolean preservePortraitWhenApplicable;
    private float requestedAspectRatio;
    private final int requestedHeightPixels;
    private final int requestedWidthPixels;
    private final int textureMinFilter;
    private Matrix transformationMatrix;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Layout {
    }

    private Presentation(int r4, int r5, float r6, int r7, int r8, boolean r9, int r10) {
        if (r6 != ASPECT_RATIO_UNSET) goto L5;
    L8:
        boolean r3 = true;
    L9:
        Preconditions.e(r3, "width and aspect ratio should not both be set");
        this.requestedWidthPixels = r4;
        this.requestedHeightPixels = r5;
        this.requestedAspectRatio = r6;
        this.layout = r7;
        this.textureMinFilter = r8;
        this.preservePortraitWhenApplicable = r9;
        this.divisor = r10;
        this.outputWidth = ASPECT_RATIO_UNSET;
        this.outputHeight = ASPECT_RATIO_UNSET;
        this.transformationMatrix = new Matrix();
        return;
    L5:
        if (r4 == (-1)) goto L8;
        r3 = false;
        goto L9
    }

    @RequiresNonNull
    private void applyAspectRatio() {
        float r3 = this.outputWidth;
        float r4 = this.outputHeight;
        float r5 = r3 / r4;
        int r6 = this.layout;
        if (r6 != 0) goto L11;
        float r7 = this.requestedAspectRatio;
        if (r7 <= r5) goto L8;
        this.transformationMatrix.setScale(r5 / r7, 1.0f);
        this.outputWidth = this.outputHeight * this.requestedAspectRatio;
        return;
    L8:
        this.transformationMatrix.setScale(1.0f, r7 / r5);
        this.outputHeight = this.outputWidth / this.requestedAspectRatio;
        return;
    L11:
        if (r6 != 1) goto L19;
        float r8 = this.requestedAspectRatio;
        if (r8 <= r5) goto L16;
        this.transformationMatrix.setScale(1.0f, r8 / r5);
        this.outputHeight = this.outputWidth / this.requestedAspectRatio;
        return;
    L16:
        this.transformationMatrix.setScale(r5 / r8, 1.0f);
        this.outputWidth = this.outputHeight * this.requestedAspectRatio;
        return;
    L19:
        if (r6 != 2) goto L26;
        float r9 = this.requestedAspectRatio;
        if (r9 <= r5) goto L24;
        this.outputWidth = r4 * r9;
        return;
    L24:
        this.outputHeight = r3 / r9;
        return;
    }

    private static void checkLayout(int r3) {
        boolean r4 = true;
        if (r3 == 0) goto L9;
        if (r3 == 1) goto L9;
        if (r3 == 2) goto L9;
        r4 = false;
    L9:
        Preconditions.g(r4, "invalid layout %s", r3);
    }

    public static Presentation createForAspectRatio(@FloatRange(from = 0.0d, fromInclusive = false) float r11, int r12) {
        if (r11 <= 0.0f) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.l(r3, "aspect ratio %s must be positive", Float.valueOf(r11));
        checkLayout(r12);
        return new Presentation(-1, -1, r11, r12, C.TEXTURE_MIN_FILTER_LINEAR, false, 1);
    L5:
        r3 = false;
        goto L6
    }

    public static Presentation createForHeight(int r8) {
        return new Presentation(-1, r8, ASPECT_RATIO_UNSET, 0, C.TEXTURE_MIN_FILTER_LINEAR, false, 1);
    }

    public static Presentation createForShortSide(int r10) {
        if (r10 <= 0) goto L4;
        boolean r3 = true;
    L5:
        Preconditions.g(r3, "shortSide %s must be positive", r10);
        return new Presentation(-1, r10, ASPECT_RATIO_UNSET, 0, C.TEXTURE_MIN_FILTER_LINEAR, true, 1);
    L4:
        r3 = false;
        goto L5
    }

    public static Presentation createForWidthAndHeight(int r10, int r11, int r12) {
        boolean r3 = false;
        if (r10 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.g(r4, "width %s must be positive", r10);
        if (r11 <= 0) goto L9;
        r3 = true;
    L9:
        Preconditions.g(r3, "height %s must be positive", r11);
        checkLayout(r12);
        return new Presentation(r10, r11, ASPECT_RATIO_UNSET, r12, C.TEXTURE_MIN_FILTER_LINEAR, false, 1);
    L5:
        r4 = false;
        goto L6
    }

    @Override // androidx.media3.effect.GlMatrixTransformation
    public Size configure(int r5, int r6) {
        boolean r3 = false;
        if (r5 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.e(r4, "inputWidth must be positive");
        if (r6 <= 0) goto L9;
        r3 = true;
    L9:
        Preconditions.e(r3, "inputHeight must be positive");
        this.transformationMatrix = new Matrix();
        this.outputWidth = r5;
        this.outputHeight = r6;
        int r7 = this.requestedWidthPixels;
        if (r7 == (-1)) goto L15;
        int r8 = this.requestedHeightPixels;
        if (r8 == (-1)) goto L15;
        this.requestedAspectRatio = r7 / r8;
    L15:
        if (this.requestedAspectRatio == ASPECT_RATIO_UNSET) goto L17;
        applyAspectRatio();
    L17:
        int r9 = this.requestedHeightPixels;
        if (r9 == (-1)) goto L28;
        int r10 = this.requestedWidthPixels;
        if (r10 == (-1)) goto L23;
        this.outputWidth = r10;
        this.outputHeight = r9;
        goto L28
    L23:
        if (this.preservePortraitWhenApplicable == false) goto L26;
        if (r6 <= r5) goto L26;
        float r11 = (r9 * this.outputHeight) / this.outputWidth;
        this.outputHeight = r11;
        this.outputHeight = Math.round(((double) r11) / ((double) this.divisor)) * ((long) this.divisor);
        this.outputWidth = this.requestedHeightPixels;
    L26:
        float r12 = (r9 * this.outputWidth) / this.outputHeight;
        this.outputWidth = r12;
        this.outputWidth = Math.round(((double) r12) / ((double) this.divisor)) * ((long) this.divisor);
        this.outputHeight = this.requestedHeightPixels;
    L28:
        return new Size(Math.round(this.outputWidth), Math.round(this.outputHeight));
    L5:
        r4 = false;
        goto L6
    }

    public Presentation copyWithTextureMinFilter(int r10) {
        if (r10 != 9729) goto L5;
    L8:
        boolean r3 = true;
    L9:
        Preconditions.d(r3);
        return new Presentation(this.requestedWidthPixels, this.requestedHeightPixels, this.requestedAspectRatio, this.layout, r10, this.preservePortraitWhenApplicable, this.divisor);
    L5:
        if (r10 == 9987) goto L8;
        r3 = false;
        goto L9
    }

    public Presentation copyWithUnsetSideRoundedTo(int r10) {
        boolean r3 = false;
        if (r10 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        if (this.requestedWidthPixels == (-1)) goto L9;
    L11:
        Preconditions.z(r3);
        return new Presentation(this.requestedWidthPixels, this.requestedHeightPixels, this.requestedAspectRatio, this.layout, this.textureMinFilter, this.preservePortraitWhenApplicable, r10);
    L9:
        if (this.requestedHeightPixels == (-1)) goto L11;
        r3 = true;
        goto L11
    L5:
        r4 = false;
        goto L6
    }

    @Override // androidx.media3.effect.GlMatrixTransformation
    public int getGlTextureMinFilter() {
        return this.textureMinFilter;
    }

    @Override // androidx.media3.effect.MatrixTransformation
    public Matrix getMatrix(long r3) {
        return (Matrix) Preconditions.u(this.transformationMatrix, "configure must be called first");
    }

    @Override // androidx.media3.effect.GlEffect
    public boolean isNoOp(int r3, int r4) {
        configure(r3, r4);
        if (((Matrix) Preconditions.t(this.transformationMatrix)).isIdentity() == true) goto L5;
        return false;
    L5:
        if (r3 == Math.round(this.outputWidth)) goto L7;
        return false;
    L7:
        if (r4 != Math.round(this.outputHeight)) goto L13;
        return true;
    L13:
        return false;
    }
}
