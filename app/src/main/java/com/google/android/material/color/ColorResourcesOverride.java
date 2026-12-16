package com.google.android.material.color;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface ColorResourcesOverride {
    @Nullable
    static ColorResourcesOverride getInstance() {
        int r3 = Build.VERSION.SDK_INT;
        if (30 > r3) goto L9;
        if (r3 > 33) goto L9;
        return ResourcesLoaderColorResourcesOverride.getInstance();
    L9:
        if (r3 >= 34) goto L11;
        return null;
    L11:
        return ResourcesLoaderColorResourcesOverride.getInstance();
    }

    boolean applyIfPossible(@NonNull Context r3, @NonNull Map<Integer, Integer> r4);

    @NonNull
    Context wrapContextIfPossible(@NonNull Context r3, @NonNull Map<Integer, Integer> r4);
}
