package androidx.databinding.adapters;

import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ListenerUtil {
    private static final SparseArray<WeakHashMap<View, WeakReference<?>>> sListeners = null;

    static {
        sListeners = new SparseArray();
    }

    public ListenerUtil() {
    }

    public static <T> T getListener(View r3, int r4) {
        return (T) r3.getTag(r4);
    }

    public static <T> T trackListener(View r3, T r4, int r5) {
        T r6 = (T) r3.getTag(r5);
        r3.setTag(r5, r4);
        return r6;
    }
}
