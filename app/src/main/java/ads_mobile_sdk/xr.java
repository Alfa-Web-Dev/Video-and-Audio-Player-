package ads_mobile_sdk;

import com.google.gson.JsonElement;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class xr extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xr f18536a = null;

    static {
        f18536a = new xr();
    }

    public xr() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        JsonElement r4 = (JsonElement) r3;
        Intrinsics.h(r4, "it");
        return Double.valueOf(r4.getAsDouble());
    }
}
