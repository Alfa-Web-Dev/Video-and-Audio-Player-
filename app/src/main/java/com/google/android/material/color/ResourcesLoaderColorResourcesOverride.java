package com.google.android.material.color;

import android.content.Context;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.android.material.R;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(api = 30)
class ResourcesLoaderColorResourcesOverride implements ColorResourcesOverride {

    /* JADX INFO: renamed from: com.google.android.material.color.ResourcesLoaderColorResourcesOverride$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class ResourcesLoaderColorResourcesOverrideSingleton {
        private static final ResourcesLoaderColorResourcesOverride INSTANCE = null;

        static {
            INSTANCE = new ResourcesLoaderColorResourcesOverride(null);
        }

        private ResourcesLoaderColorResourcesOverrideSingleton() {
        }

        static /* synthetic */ ResourcesLoaderColorResourcesOverride access$000() {
            return INSTANCE;
        }
    }

    /* synthetic */ ResourcesLoaderColorResourcesOverride(AnonymousClass1 r3) {
        this();
    }

    static ColorResourcesOverride getInstance() {
        return ResourcesLoaderColorResourcesOverrideSingleton.access$000();
    }

    @Override // com.google.android.material.color.ColorResourcesOverride
    public boolean applyIfPossible(Context r3, Map<Integer, Integer> r4) {
        if (ResourcesLoaderUtils.addResourcesLoaderToContext(r3, r4) == false) goto L6;
        ThemeUtils.applyThemeOverlay(r3, R.style.ThemeOverlay_Material3_PersonalizedColors);
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.material.color.ColorResourcesOverride
    @NonNull
    public Context wrapContextIfPossible(Context r3, Map<Integer, Integer> r4) {
        ContextThemeWrapper r5 = new ContextThemeWrapper(r3, R.style.ThemeOverlay_Material3_PersonalizedColors);
        r5.applyOverrideConfiguration(new Configuration());
        if (ResourcesLoaderUtils.addResourcesLoaderToContext(r5, r4) == false) goto L5;
        return r5;
    L5:
        return r3;
    }

    private ResourcesLoaderColorResourcesOverride() {
    }
}
