package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class ScopeUtil {
    private ScopeUtil() {
    }

    @NonNull
    @KeepForSdk
    public static String[] toScopeString(@NonNull Set<Scope> r3) {
        Preconditions.checkNotNull(r3, "scopes can't be null.");
        Scope[] r4 = (Scope[]) r3.toArray(new Scope[r3.size()]);
        Preconditions.checkNotNull(r4, "scopes can't be null.");
        String[] r5 = new String[r4.length];
        int r6 = 0;
    L4:
        if (r6 >= r4.length) goto L6;
        r5[r6] = r4[r6].getScopeUri();
        r6 = r6 + 1;
        goto L4
    L6:
        return r5;
    }
}
