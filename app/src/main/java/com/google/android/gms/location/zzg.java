package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class zzg implements Comparator {
    zzg() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r5, Object r6) {
        ActivityTransition r7 = (ActivityTransition) r5;
        ActivityTransition r8 = (ActivityTransition) r6;
        Preconditions.checkNotNull(r7);
        Preconditions.checkNotNull(r8);
        int r3 = r7.getActivityType();
        int r4 = r8.getActivityType();
        if (r3 == r4) goto L7;
        if (r3 < r4) goto L6;
        return 1;
    L6:
        return -1;
    L7:
        int r9 = r7.getTransitionType();
        int r10 = r8.getTransitionType();
        if (r9 != r10) goto L11;
        return 0;
    L11:
        if (r9 < r10) goto L13;
        return 1;
    L13:
        return -1;
    }
}
