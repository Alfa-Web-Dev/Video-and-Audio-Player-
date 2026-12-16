package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes3.dex */
public final class FreezableUtils {
    public FreezableUtils() {
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull ArrayList<E> r4) {
        Elements r3 = (ArrayList<T>) new ArrayList(r4.size());
        int r5 = r4.size();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3.add(r4.get(r6).freeze());
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(@NonNull Iterable<E> r3) {
        Elements r4 = (ArrayList<T>) new ArrayList();
        Iterator<E> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(r5.next().freeze());
        goto L4
    L6:
        return r4;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull E[] r3) {
        Elements r4 = (ArrayList<T>) new ArrayList(r3.length);
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        r4.add(r3[r5].freeze());
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }
}
