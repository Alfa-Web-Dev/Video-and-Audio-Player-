package com.google.android.gms.common.data;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes3.dex */
public final class DataBufferUtils {

    @NonNull
    @KeepForSdk
    public static final String KEY_NEXT_PAGE_TOKEN = "next_page_token";

    @NonNull
    @KeepForSdk
    public static final String KEY_PREV_PAGE_TOKEN = "prev_page_token";

    private DataBufferUtils() {
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freezeAndClose(@NonNull DataBuffer<E> r3) {
        Elements r4 = (ArrayList<T>) new ArrayList(r3.getCount());
        Iterator<E> r5 = r3.iterator();     // Catch: Throwable -> L8
    L5:
        if (r5.hasNext() == false) goto L10;
        r4.add(r5.next().freeze());     // Catch: Throwable -> L8
        goto L5
    L10:
        r3.close();
        return r4;
    L8:
        th = move-exception;
        r3.close();
        throw th;
    }

    public static boolean hasData(@NonNull DataBuffer<?> r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.getCount() <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean hasNextPage(@NonNull DataBuffer<?> r3) {
        Bundle r4 = r3.getMetadata();
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.getString(KEY_NEXT_PAGE_TOKEN) == null) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean hasPrevPage(@NonNull DataBuffer<?> r3) {
        Bundle r4 = r3.getMetadata();
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.getString(KEY_PREV_PAGE_TOKEN) == null) goto L10;
        return true;
    L10:
        return false;
    }
}
