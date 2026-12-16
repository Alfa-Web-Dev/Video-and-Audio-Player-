package com.inmobi.media;

import com.google.ads.mediation.inmobi.InMobiNetworkKeys;
import com.google.android.gms.cast.MediaError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Bb {
    public static final Ab a(String r3) {
        Intrinsics.h(r3, "logLevel");
        if (StringsKt.L(r3, "DEBUG", true) == false) goto L7;
        return Ab.f46265b;
    L7:
        if (StringsKt.L(r3, MediaError.ERROR_TYPE_ERROR, true) == false) goto L11;
        return Ab.f46266c;
    L11:
        if (StringsKt.L(r3, "INFO", true) == false) goto L15;
        return Ab.f46264a;
    L15:
        if (StringsKt.L(r3, InMobiNetworkKeys.STATE, true) == false) goto L19;
        return Ab.f46267d;
    L19:
        return Ab.f46266c;
    }
}
