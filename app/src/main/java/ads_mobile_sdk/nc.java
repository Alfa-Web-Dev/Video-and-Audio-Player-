package ads_mobile_sdk;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class nc {
    public nc() {
    }

    public static oc a(String r3) {
        Intrinsics.h(r3, "value");
        String r4 = r3.toLowerCase(Locale.ROOT);
        Intrinsics.g(r4, "toLowerCase(...)");
        if (Intrinsics.c(r4, "app_open_ad") == false) goto L7;
        return oc.f11538d;
    L7:
        return (oc) Enum.valueOf(oc.class, r3);
    }
}
