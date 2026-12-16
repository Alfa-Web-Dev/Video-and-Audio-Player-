package ads_mobile_sdk;

import com.google.gson.JsonElement;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class rs extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rs f13972a = null;

    static {
        f13972a = new rs();
    }

    public rs() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        JsonElement r4 = (JsonElement) r3;
        Intrinsics.h(r4, "it");
        return Long.valueOf(r4.getAsLong());
    }
}
