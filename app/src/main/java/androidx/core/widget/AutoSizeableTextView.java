package androidx.core.widget;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public interface AutoSizeableTextView {

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static final boolean PLATFORM_SUPPORTS_AUTOSIZE = false;

    static {
        if (Build.VERSION.SDK_INT < 27) goto L5;
        boolean r3 = true;
    L6:
        PLATFORM_SUPPORTS_AUTOSIZE = r3;
        return;
    L5:
        r3 = false;
        goto L6
    }

    int getAutoSizeMaxTextSize();

    int getAutoSizeMinTextSize();

    int getAutoSizeStepGranularity();

    int[] getAutoSizeTextAvailableSizes();

    int getAutoSizeTextType();

    void setAutoSizeTextTypeUniformWithConfiguration(int r3, int r4, int r5, int r6) throws IllegalArgumentException;

    void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] r3, int r4) throws IllegalArgumentException;

    void setAutoSizeTextTypeWithDefaults(int r3);
}
