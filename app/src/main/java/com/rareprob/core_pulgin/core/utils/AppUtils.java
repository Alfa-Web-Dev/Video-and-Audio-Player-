package com.rareprob.core_pulgin.core.utils;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.Keep;
import com.rareprob.core_pulgin.plugins.referral.utils.ReferralUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005J\u0018\u0010\t\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000e"}, d2 = {"Lcom/rareprob/core_pulgin/core/utils/AppUtils;", "", "<init>", "()V", "loadJSONFromAsset", "", "context", "Landroid/content/Context;", "fileName", "openTargetActivity", "", "targetActivityIntentFilter", "hasPremiumValidity", "", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppUtils {

    @NotNull
    public static final AppUtils INSTANCE = null;

    static {
        INSTANCE = new AppUtils();
    }

    private AppUtils() {
    }

    public static /* synthetic */ String loadJSONFromAsset$default(AppUtils r3, Context r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = "";
    L6:
        return r3.loadJSONFromAsset(r4, r5);
    }

    public final boolean hasPremiumValidity(@NotNull Context r3) {
        Intrinsics.h(r3, "context");
        return ReferralUtils.f59283a.f(r3);
    }

    @NotNull
    public final String loadJSONFromAsset(@NotNull Context r3, @NotNull String r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "fileName");
        InputStream r5 = r3.getAssets().open(r4);     // Catch: IOException -> L5
        Intrinsics.g(r5, "open(...)");     // Catch: IOException -> L5
        byte[] r6 = new byte[r5.available()];     // Catch: IOException -> L5
        r5.read(r6);     // Catch: IOException -> L5
        r5.close();     // Catch: IOException -> L5
        Charset r7 = Charset.forName("UTF-8");     // Catch: IOException -> L5
        Intrinsics.g(r7, "forName(...)");     // Catch: IOException -> L5
        return new String(r6, r7);
    L5:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public final void openTargetActivity(@Nullable Context r3, @NotNull String r4) {
        Intrinsics.h(r4, "targetActivityIntentFilter");
        Intent r5 = new Intent(r4);
        if (r3 == null) goto L6;
        r3.startActivity(r5);
        return;
    }
}
