package androidx.core.graphics;

import android.graphics.Matrix;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0014\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u001a\u001a\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003\u001a\u001a\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u001a\u0015\u0010\f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0086\n\u001a\r\u0010\u000e\u001a\u00020\u000f*\u00020\u0001H\u0086\b¨\u0006\u0010"}, d2 = {"rotationMatrix", "Landroid/graphics/Matrix;", "degrees", "", "px", "py", "scaleMatrix", "sx", "sy", "translationMatrix", "tx", "ty", "times", CmcdData.OBJECT_TYPE_MANIFEST, "values", "", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class MatrixKt {
    @NotNull
    public static final Matrix rotationMatrix(float r3, float r4, float r5) {
        Matrix r6 = new Matrix();
        r6.setRotate(r3, r4, r5);
        return r6;
    }

    public static /* synthetic */ Matrix rotationMatrix$default(float r3, float r4, float r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = 0.0f;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r5 = 0.0f;
    L9:
        return rotationMatrix(r3, r4, r5);
    }

    @NotNull
    public static final Matrix scaleMatrix(float r3, float r4) {
        Matrix r5 = new Matrix();
        r5.setScale(r3, r4);
        return r5;
    }

    public static /* synthetic */ Matrix scaleMatrix$default(float r3, float r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = 1.0f;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r4 = 1.0f;
    L9:
        return scaleMatrix(r3, r4);
    }

    @NotNull
    public static final Matrix times(@NotNull Matrix r3, @NotNull Matrix r4) {
        Matrix r5 = new Matrix(r3);
        r5.preConcat(r4);
        return r5;
    }

    @NotNull
    public static final Matrix translationMatrix(float r3, float r4) {
        Matrix r5 = new Matrix();
        r5.setTranslate(r3, r4);
        return r5;
    }

    public static /* synthetic */ Matrix translationMatrix$default(float r3, float r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = 0.0f;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r4 = 0.0f;
    L9:
        return translationMatrix(r3, r4);
    }

    @NotNull
    public static final float[] values(@NotNull Matrix r3) {
        float[] r4 = new float[9];
        r3.getValues(r4);
        return r4;
    }
}
