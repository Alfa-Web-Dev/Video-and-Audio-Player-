package androidx.core.graphics;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class PathUtils {

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static float[] approximate(Path r3, float r4) {
            return r3.approximate(r4);
        }
    }

    private PathUtils() {
    }

    @NonNull
    @RequiresApi(26)
    public static Collection<PathSegment> flatten(@NonNull Path r3) {
        return flatten(r3, 0.5f);
    }

    @NonNull
    @RequiresApi(26)
    public static Collection<PathSegment> flatten(@NonNull Path r10, @FloatRange(from = 0.0d) float r11) {
        float[] r12 = Api26Impl.approximate(r10, r11);
        int r13 = r12.length / 3;
        ArrayList r3 = new ArrayList(r13);
        int r4 = 1;
    L3:
        if (r4 >= r13) goto L12;
        int r5 = r4 * 3;
        int r6 = (r4 - 1) * 3;
        float r7 = r12[r5];
        float r8 = r12[r5 + 1];
        float r9 = r12[r5 + 2];
        float r14 = r12[r6];
        float r15 = r12[r6 + 1];
        float r16 = r12[r6 + 2];
        if (r7 == r14) goto L11;
        if (r8 == r15) goto L9;
    L10:
        r3.add(new PathSegment(new PointF(r15, r16), r14, new PointF(r8, r9), r7));
        goto L11
    L9:
        if (r9 != r16) goto L10;
    L11:
        r4 = r4 + 1;
        goto L3
    L12:
        return r3;
    }
}
