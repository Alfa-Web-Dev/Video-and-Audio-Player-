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
public final class ls extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ls f9722a = null;

    static {
        f9722a = new ls();
    }

    public ls() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r6) {
        JsonElement r7 = (JsonElement) r6;
        Intrinsics.h(r7, "it");
        Map<String, JsonElement> r8 = r7.getAsJsonObject().asMap();
        Intrinsics.g(r8, "asMap(...)");
        LinkedHashMap r3 = new LinkedHashMap(MapsKt.e(r8.size()));
        Iterator<T> r9 = r8.entrySet().iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        Map.Entry r4 = (Map.Entry) r9.next();
        r3.put(r4.getKey(), Double.valueOf(((JsonElement) r4.getValue()).getAsDouble()));
        goto L4
    L6:
        return r3;
    }
}
