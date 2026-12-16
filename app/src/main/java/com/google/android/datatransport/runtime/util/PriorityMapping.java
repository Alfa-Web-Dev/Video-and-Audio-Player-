package com.google.android.datatransport.runtime.util;

import android.util.SparseArray;
import com.google.android.datatransport.Priority;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class PriorityMapping {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray f33379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap f33380b;

    static {
        f33379a = new SparseArray();
        HashMap r3 = new HashMap();
        f33380b = r3;
        r3.put(Priority.f32813a, 0);
        f33380b.put(Priority.f32814b, 1);
        f33380b.put(Priority.f32815c, 2);
        Iterator r4 = f33380b.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Priority r5 = (Priority) r4.next();
        f33379a.append(((Integer) f33380b.get(r5)).intValue(), r5);
        goto L4
    }

    public static int a(Priority r3) {
        Integer r4 = (Integer) f33380b.get(r3);
        if (r4 == null) goto L7;
        return r4.intValue();
    L7:
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + r3);
    }

    public static Priority b(int r3) {
        Priority r4 = (Priority) f33379a.get(r3);
        if (r4 == null) goto L6;
        return r4;
    L6:
        throw new IllegalArgumentException("Unknown Priority for value " + r3);
    }
}
