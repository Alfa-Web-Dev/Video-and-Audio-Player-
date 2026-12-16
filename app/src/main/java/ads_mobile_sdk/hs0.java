package ads_mobile_sdk;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public abstract class hs0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f6559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yj3 f6560c;

    public hs0(CoroutineScope r3, Map r4, yj3 r5) {
        Intrinsics.h(r3, "scope");
        Intrinsics.h(r4, "listeners");
        Intrinsics.h(r5, "serialEventQueue");
        this.f6558a = r3;
        this.f6559b = r4;
        this.f6560c = r5;
    }

    public static Pair a(Map r4, gs0 r5) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, "predicate");
        LinkedHashMap r3 = new LinkedHashMap();
        LinkedHashMap r6 = new LinkedHashMap();
        Iterator r7 = r4.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L10;
        Map.Entry r8 = (Map.Entry) r7.next();
        if (((Boolean) r5.invoke(r8)).booleanValue() == true) goto L7;
        r6.put(r8.getKey(), r8.getValue());
        goto L4
    L7:
        r3.put(r8.getKey(), r8.getValue());
        goto L4
    L10:
        return new Pair(r3, r6);
    }

    public final Map f() {
        return this.f6559b;
    }

    public final CoroutineScope g() {
        return this.f6558a;
    }

    public final yj3 i() {
        return this.f6560c;
    }
}
