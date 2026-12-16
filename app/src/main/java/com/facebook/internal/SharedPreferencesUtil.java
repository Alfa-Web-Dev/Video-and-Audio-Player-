package com.facebook.internal;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/facebook/internal/SharedPreferencesUtil;", "", "()V", "getDefaultSharedPreferences", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class SharedPreferencesUtil {

    @NotNull
    public static final SharedPreferencesUtil INSTANCE = null;

    static {
        INSTANCE = new SharedPreferencesUtil();
    }

    private SharedPreferencesUtil() {
    }

    @JvmStatic
    @NotNull
    public static final SharedPreferences getDefaultSharedPreferences(@NotNull Context r3) {
        Intrinsics.h(r3, "context");
        SharedPreferences r4 = r3.getSharedPreferences(r3.getPackageName() + "_preferences", 0);
        Intrinsics.g(r4, "context.getSharedPrefere…s\", Context.MODE_PRIVATE)");
        return r4;
    }
}
