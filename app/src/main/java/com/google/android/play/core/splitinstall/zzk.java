package com.google.android.play.core.splitinstall;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zzk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f34911a;

    /* synthetic */ zzk(Map r3, zzj r4) {
        this.f34911a = r3;
    }

    public final Map a(Collection r8) {
        HashMap r3 = new HashMap();
        Iterator r4 = this.f34911a.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L16;
        String r5 = (String) r4.next();
        if (this.f34911a.containsKey(r5) == true) goto L8;
        Set r6 = Collections.EMPTY_SET;
    L15:
        r3.put(r5, r6);
        goto L4
    L8:
        HashSet r7 = new HashSet();
        Iterator r9 = ((Map) this.f34911a.get(r5)).entrySet().iterator();
    L10:
        if (r9.hasNext() == false) goto L14;
        Map.Entry r10 = (Map.Entry) r9.next();
        if (r8.contains(r10.getKey()) == false) goto L10;
        r7.add((String) r10.getValue());
        goto L10
    L14:
        r6 = Collections.unmodifiableSet(r7);
        goto L15
    L16:
        return r3;
    }
}
