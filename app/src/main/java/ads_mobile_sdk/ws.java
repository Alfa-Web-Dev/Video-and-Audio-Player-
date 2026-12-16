package ads_mobile_sdk;

import com.google.gson.JsonElement;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ws extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ws f17859a = null;

    static {
        f17859a = new ws();
    }

    public ws() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        JsonElement r4 = (JsonElement) r3;
        Intrinsics.h(r4, "it");
        String r5 = r4.getAsString();
        Intrinsics.g(r5, "getAsString(...)");
        return r5;
    }
}
