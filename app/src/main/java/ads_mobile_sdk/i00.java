package ads_mobile_sdk;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i00 implements gt0 {
    public i00() {
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        String r3 = UUID.randomUUID().toString();
        Intrinsics.g(r3, "toString(...)");
        return (String) ou2.c(r3);
    }
}
