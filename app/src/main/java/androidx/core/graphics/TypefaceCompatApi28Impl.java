package androidx.core.graphics;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Array;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(28)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class TypefaceCompatApi28Impl extends TypefaceCompatApi26Impl {
    private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    private static final String DEFAULT_FAMILY = "sans-serif";
    private static final int RESOLVE_BY_FONT_TABLE = -1;

    public TypefaceCompatApi28Impl() {
    }

    @Override // androidx.core.graphics.TypefaceCompatApi26Impl
    protected Typeface createFromFamiliesWithDefault(Object r4) {
        Object r3 = Array.newInstance(this.mFontFamily, 1);     // Catch: Throwable -> L5 IllegalAccessException -> L7
        Array.set(r3, 0, r4);     // Catch: Throwable -> L5 IllegalAccessException -> L7
        return (Typeface) this.mCreateFromFamiliesWithDefault.invoke(null, new Object[]{r3, "sans-serif", -1, -1});
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // androidx.core.graphics.TypefaceCompatApi26Impl, androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    @NonNull
    Typeface createWeightStyle(@NonNull Context r3, @NonNull Typeface r4, int r5, boolean r6) {
        return Typeface.create(r4, r5, r6);
    }

    @Override // androidx.core.graphics.TypefaceCompatApi26Impl
    protected Method obtainCreateFromFamiliesWithDefaultMethod(Class<?> r4) throws NoSuchMethodException {
        Class<?> r5 = Array.newInstance(r4, 1).getClass();
        Class r3 = Integer.TYPE;
        Method r6 = Typeface.class.getDeclaredMethod(CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD, new Class[]{r5, String.class, r3, r3});
        r6.setAccessible(true);
        return r6;
    }
}
