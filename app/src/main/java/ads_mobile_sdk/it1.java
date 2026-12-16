package ads_mobile_sdk;

import com.google.gson.JsonObject;
import java.util.UUID;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public interface it1 {
    Object a(JsonObject r3, String r4, Continuation r5);

    Object a(String r3, String r4, UUID r5, Duration r6, Continuation r7);

    default Object a(String r7, String r8, Continuation r9) {
        UUID r3 = UUID.randomUUID();
        Intrinsics.g(r3, "randomUUID(...)");
        return a(r7, r8, r3, null, r9);
    }
}
