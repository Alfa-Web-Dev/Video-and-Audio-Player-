package androidx.media3.common.util;

import android.os.Bundle;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class BundleCollectionUtil {
    private BundleCollectionUtil() {
    }

    public static HashMap<String, String> bundleToStringHashMap(Bundle r4) {
        HashMap<String, String> r3 = new HashMap();
        if (r4 == Bundle.EMPTY) goto L11;
        Iterator<String> r5 = r4.keySet().iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        String r6 = r5.next();
        String r7 = r4.getString(r6);
        if (r7 == null) goto L7;
        r3.put(r6, r7);
    L11:
        return r3;
    }

    public static ImmutableMap<String, String> bundleToStringImmutableMap(Bundle r3) {
        if (r3 != Bundle.EMPTY) goto L7;
        return ImmutableMap.t();
    L7:
        return ImmutableMap.j(bundleToStringHashMap(r3));
    }

    public static void ensureClassLoader(@Nullable Bundle r3) {
        if (r3 == null) goto L5;
        r3.setClassLoader((ClassLoader) Util.castNonNull(BundleCollectionUtil.class.getClassLoader()));
        return;
    }

    public static <T> ImmutableList<T> fromBundleList(Function<Bundle, T> r3, List<Bundle> r4) {
        ImmutableList.Builder r5 = ImmutableList.u();
        int r6 = 0;
    L4:
        if (r6 >= r4.size()) goto L7;
        r5.i(r3.apply((Bundle) Preconditions.t(r4.get(r6))));
        r6 = r6 + 1;
        goto L4
    L7:
        return r5.m();
    }

    public static <T> SparseArray<T> fromBundleSparseArray(Function<Bundle, T> r4, SparseArray<Bundle> r5) {
        SparseArray<T> r3 = new SparseArray(r5.size());
        int r6 = 0;
    L4:
        if (r6 >= r5.size()) goto L6;
        r3.put(r5.keyAt(r6), r4.apply(r5.valueAt(r6)));
        r6 = r6 + 1;
        goto L4
    L6:
        return r3;
    }

    public static Bundle getBundleWithDefault(Bundle r3, String r4, Bundle r5) {
        Bundle r6 = r3.getBundle(r4);
        if (r6 == null) goto L5;
        return r6;
    L5:
        return r5;
    }

    public static ArrayList<Integer> getIntegerArrayListWithDefault(Bundle r3, String r4, ArrayList<Integer> r5) {
        ArrayList<Integer> r6 = r3.getIntegerArrayList(r4);
        if (r6 == null) goto L5;
        return r6;
    L5:
        return r5;
    }

    public static Bundle stringMapToBundle(Map<String, String> r3) {
        Bundle r4 = new Bundle();
        Iterator<Map.Entry<String, String>> r5 = r3.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry<String, String> r6 = r5.next();
        r4.putString(r6.getKey(), r6.getValue());
        goto L4
    L6:
        return r4;
    }

    public static <T> ArrayList<Bundle> toBundleArrayList(Collection<T> r3, Function<T, Bundle> r4) {
        ArrayList<Bundle> r5 = new ArrayList(r3.size());
        Iterator<T> r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r5.add(r4.apply(r6.next()));
        goto L4
    L6:
        return r5;
    }

    public static <T> ImmutableList<Bundle> toBundleList(List<T> r3, Function<T, Bundle> r4) {
        ImmutableList.Builder r5 = ImmutableList.u();
        int r6 = 0;
    L4:
        if (r6 >= r3.size()) goto L7;
        r5.i(r4.apply(r3.get(r6)));
        r6 = r6 + 1;
        goto L4
    L7:
        return r5.m();
    }

    public static <T> SparseArray<Bundle> toBundleSparseArray(SparseArray<T> r4, Function<T, Bundle> r5) {
        SparseArray<Bundle> r3 = new SparseArray(r4.size());
        int r6 = 0;
    L4:
        if (r6 >= r4.size()) goto L6;
        r3.put(r4.keyAt(r6), r5.apply(r4.valueAt(r6)));
        r6 = r6 + 1;
        goto L4
    L6:
        return r3;
    }
}
