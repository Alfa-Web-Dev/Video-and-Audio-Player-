package androidx.core.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutInflaterCompat {
    private static final String TAG = "LayoutInflaterCompatHC";
    private static boolean sCheckedField;
    private static Field sLayoutInflaterFactory2Field;

    static class Factory2Wrapper implements LayoutInflater.Factory2 {
        final LayoutInflaterFactory mDelegateFactory;

        Factory2Wrapper(LayoutInflaterFactory r3) {
            this.mDelegateFactory = r3;
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String r3, Context r4, AttributeSet r5) {
            return this.mDelegateFactory.onCreateView(null, r3, r4, r5);
        }

        @NonNull
        public String toString() {
            return getClass().getName() + "{" + this.mDelegateFactory + "}";
        }

        @Override // android.view.LayoutInflater.Factory2
        public View onCreateView(View r3, String r4, Context r5, AttributeSet r6) {
            return this.mDelegateFactory.onCreateView(r3, r4, r5, r6);
        }
    }

    private LayoutInflaterCompat() {
    }

    private static void forceSetFactory2(LayoutInflater r7, LayoutInflater.Factory2 r8) {
        if (sCheckedField == false) goto L17;
    L10:
        Field r3 = sLayoutInflaterFactory2Field;
        if (r3 == null) goto L21;
        r3.set(r7, r8);     // Catch: IllegalAccessException -> L14
        return;
    L14:
        e = move-exception;
        Log.e(TAG, "forceSetFactory2 could not set the Factory2 on LayoutInflater " + r7 + "; inflation may have unexpected results.", e);
        return;
    L21:
        return;
    L17:
        Field r4 = LayoutInflater.class.getDeclaredField("mFactory2");     // Catch: NoSuchFieldException -> L7
        sLayoutInflaterFactory2Field = r4;     // Catch: NoSuchFieldException -> L7
        r4.setAccessible(true);     // Catch: NoSuchFieldException -> L7
    L9:
        sCheckedField = true;
    L7:
        e = move-exception;
        Log.e(TAG, "forceSetFactory2 Could not find field 'mFactory2' on class " + LayoutInflater.class.getName() + "; inflation may have unexpected results.", e);
        goto L9
    }

    @Deprecated
    public static LayoutInflaterFactory getFactory(LayoutInflater r3) {
        LayoutInflater.Factory r4 = r3.getFactory();
        if ((r4 instanceof Factory2Wrapper) == true) goto L5;
        return null;
    L5:
        return ((Factory2Wrapper) r4).mDelegateFactory;
    }

    @Deprecated
    public static void setFactory(@NonNull LayoutInflater r3, @NonNull LayoutInflaterFactory r4) {
        r3.setFactory2(new Factory2Wrapper(r4));
    }

    public static void setFactory2(@NonNull LayoutInflater r3, @NonNull LayoutInflater.Factory2 r4) {
        r3.setFactory2(r4);
    }
}
