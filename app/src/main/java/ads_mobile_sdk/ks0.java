package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class ks0 extends LinkedHashMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f8867c;

    public ks0(int r3, ArrayList r4) {
        bi3 r5 = bi3.f1282c;
        this.f8865a = r3;
        this.f8866b = r5;
        this.f8867c = r4;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry r4) {
        if (size() > this.f8865a) goto L6;
        return false;
    L6:
        this.f8867c.add(new Pair(this.f8866b, r4.getValue()));
        return true;
    }
}
