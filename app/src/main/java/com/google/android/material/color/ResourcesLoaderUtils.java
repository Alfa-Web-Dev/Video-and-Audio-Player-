package com.google.android.material.color;

import android.content.Context;
import android.content.res.loader.ResourcesLoader;
import androidx.annotation.RequiresApi;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(api = 30)
final class ResourcesLoaderUtils {
    private ResourcesLoaderUtils() {
    }

    static boolean addResourcesLoaderToContext(Context r3, Map<Integer, Integer> r4) {
        ResourcesLoader r5 = ColorResourcesLoaderCreator.create(r3, r4);
        if (r5 == null) goto L6;
        i.a(r3.getResources(), new ResourcesLoader[]{r5});
        return true;
    L6:
        return false;
    }

    static boolean isColorResource(int r3) {
        if (28 <= r3) goto L5;
        return false;
    L5:
        if (r3 > 31) goto L10;
        return true;
    L10:
        return false;
    }
}
