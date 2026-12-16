package ads_mobile_sdk;

import com.google.gson.JsonElement;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class xs extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xs f18542a = null;

    static {
        f18542a = new xs();
    }

    public xs() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r4) {
        JsonElement r5 = (JsonElement) r4;
        Intrinsics.h(r5, "it");
        Map<String, JsonElement> r6 = r5.getAsJsonObject().asMap();
        Intrinsics.g(r6, "asMap(...)");
        LinkedHashMap r3 = new LinkedHashMap(MapsKt.e(r6.size()));
        Iterator<T> r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Map.Entry r8 = (Map.Entry) r7.next();
        r3.put(r8.getKey(), ((JsonElement) r8.getValue()).getAsString());
        goto L4
    L6:
        return r3;
    }
}
