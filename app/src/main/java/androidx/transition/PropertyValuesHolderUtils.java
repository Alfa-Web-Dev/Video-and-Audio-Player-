package androidx.transition;

import android.animation.PropertyValuesHolder;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.Property;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
class PropertyValuesHolderUtils {

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        @DoNotInline
        static <V> PropertyValuesHolder ofObject(Property<?, V> r3, Path r4) {
            return PropertyValuesHolder.ofObject(r3, null, r4);
        }
    }

    private PropertyValuesHolderUtils() {
    }

    static PropertyValuesHolder ofPointF(Property<?, PointF> r3, Path r4) {
        return Api21Impl.ofObject(r3, r4);
    }
}
