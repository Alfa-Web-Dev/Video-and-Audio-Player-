package com.google.android.gms.common.internal;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zae {
    public final Set zaa;

    public zae(Set r3) {
        Preconditions.checkNotNull(r3);
        this.zaa = Collections.unmodifiableSet(r3);
    }
}
