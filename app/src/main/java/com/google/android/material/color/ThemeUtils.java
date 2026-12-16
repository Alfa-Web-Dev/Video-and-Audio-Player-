package com.google.android.material.color;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ThemeUtils {
    private ThemeUtils() {
    }

    public static void applyThemeOverlay(@NonNull Context r3, @StyleRes int r4) {
        r3.getTheme().applyStyle(r4, true);
        if ((r3 instanceof Activity) == false) goto L8;
        Resources.Theme r5 = getWindowDecorViewTheme((Activity) r3);
        if (r5 == null) goto L9;
        r5.applyStyle(r4, true);
        return;
    L9:
        return;
    }

    @Nullable
    private static Resources.Theme getWindowDecorViewTheme(@NonNull Activity r3) {
        Window r4 = r3.getWindow();
        if (r4 == null) goto L10;
        View r5 = r4.peekDecorView();
        if (r5 == null) goto L12;
        Context r6 = r5.getContext();
        if (r6 != null) goto L9;
        return null;
    L9:
        return r6.getTheme();
    L12:
        return null;
    L10:
        return null;
    }
}
