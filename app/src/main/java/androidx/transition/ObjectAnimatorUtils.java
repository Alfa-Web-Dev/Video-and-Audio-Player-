package androidx.transition;

import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.Property;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
class ObjectAnimatorUtils {

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        @DoNotInline
        static <T, V> ObjectAnimator ofObject(T r3, Property<T, V> r4, Path r5) {
            return ObjectAnimator.ofObject(r3, r4, null, r5);
        }
    }

    private ObjectAnimatorUtils() {
    }

    static <T> ObjectAnimator ofPointF(T r3, Property<T, PointF> r4, Path r5) {
        return Api21Impl.ofObject(r3, r4, r5);
    }
}
