package com.google.android.play.core.splitinstall;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f34910a;

    public zzi() {
        this.f34910a = new HashMap();
    }

    public final zzi a(String r3, String r4, String r5) {
        if (this.f34910a.containsKey(r4) == true) goto L5;
        this.f34910a.put(r4, new HashMap());
    L5:
        ((Map) this.f34910a.get(r4)).put(r3, r5);
        return this;
    }

    public final zzk b() {
        HashMap r3 = new HashMap();
        Iterator r4 = this.f34910a.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        Map.Entry r5 = (Map.Entry) r4.next();
        r3.put((String) r5.getKey(), Collections.unmodifiableMap(new HashMap((Map) r5.getValue())));
        goto L4
    L7:
        return new zzk(Collections.unmodifiableMap(r3), null);
    }
}
