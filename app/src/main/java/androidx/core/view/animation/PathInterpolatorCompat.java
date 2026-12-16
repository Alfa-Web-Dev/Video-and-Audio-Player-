package androidx.core.view.animation;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class PathInterpolatorCompat {

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static Interpolator createPathInterpolator(Path r3) {
            return new PathInterpolator(r3);
        }

        static Interpolator createPathInterpolator(float r3, float r4) {
            return new PathInterpolator(r3, r4);
        }

        static Interpolator createPathInterpolator(float r3, float r4, float r5, float r6) {
            return new PathInterpolator(r3, r4, r5, r6);
        }
    }

    private PathInterpolatorCompat() {
    }

    @NonNull
    public static Interpolator create(@NonNull Path r3) {
        return Api21Impl.createPathInterpolator(r3);
    }

    @NonNull
    public static Interpolator create(float r3, float r4) {
        return Api21Impl.createPathInterpolator(r3, r4);
    }

    @NonNull
    public static Interpolator create(float r3, float r4, float r5, float r6) {
        return Api21Impl.createPathInterpolator(r3, r4, r5, r6);
    }
}
