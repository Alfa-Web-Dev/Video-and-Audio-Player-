package androidx.dynamicanimation.animation;

import android.util.FloatProperty;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public abstract class FloatPropertyCompat<T> {
    final String mPropertyName;

    public FloatPropertyCompat(String r3) {
        this.mPropertyName = r3;
    }

    @RequiresApi(24)
    public static <T> FloatPropertyCompat<T> createFloatPropertyCompat(final FloatProperty<T> r3) {
        final String r4 = r3.getName();
        return new AnonymousClass1(r4, r3);
    }

    public abstract float getValue(T r3);

    public abstract void setValue(T r3, float r4);
}
