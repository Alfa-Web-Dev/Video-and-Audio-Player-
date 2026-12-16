package ads_mobile_sdk;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class uo3 {
    public static z21 a(JsonObject r3) {
        Intrinsics.h(r3, "jsonObject");
        to3 r4 = new to3(r3);
        Intrinsics.h(r4, "block");
        return new u21(r4.invoke());
    L5:
        e = move-exception;
        return new n21(e, null, null, 6);
    }
}
