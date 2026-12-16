package com.rareprob.adsengine.cp_ads.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/rareprob/adsengine/cp_ads/utils/CpNetworkUtils;", "", "<init>", "()V", "isOnline", "", "context", "Landroid/content/Context;", "ads-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CpNetworkUtils {

    @NotNull
    public static final CpNetworkUtils INSTANCE = null;

    static {
        INSTANCE = new CpNetworkUtils();
    }

    private CpNetworkUtils() {
    }

    @JvmStatic
    public static final boolean isOnline(@NotNull Context r3) {
        Intrinsics.h(r3, "context");
        Result.Companion r4 = Result.f86128b;     // Catch: Throwable -> L23
        Object r5 = r3.getSystemService("connectivity");     // Catch: Throwable -> L23
        if ((r5 instanceof ConnectivityManager) == false) goto L6;
        ConnectivityManager r6 = (ConnectivityManager) r5;     // Catch: Throwable -> L23
    L7:
        boolean r7 = false;
        if (r6 != null) goto L10;
        return false;
    L10:
        Network r8 = r6.getActiveNetwork();     // Catch: Throwable -> L23
        if (r8 != null) goto L13;
        return false;
    L13:
        NetworkCapabilities r9 = r6.getNetworkCapabilities(r8);     // Catch: Throwable -> L23
        if (r9 != null) goto L17;
        return false;
    L17:
        if (r9.hasCapability(12) == true) goto L19;
    L21:
        Object r10 = Result.b(Boolean.valueOf(r7));     // Catch: Throwable -> L23
    L25:
        Boolean r11 = Boolean.FALSE;
        if (Result.h(r10) == false) goto L29;
        r10 = r11;
    L29:
        return ((Boolean) r10).booleanValue();
    L19:
        if (r9.hasCapability(16) == false) goto L21;
        r7 = true;
        goto L21
    L6:
        r6 = null;
    L23:
        th = move-exception;
        Result.Companion r12 = Result.f86128b;
        r10 = Result.b(ResultKt.a(th));
        goto L25
    }
}
