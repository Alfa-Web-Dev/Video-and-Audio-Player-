package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzy implements Continuation {
    final /* synthetic */ Collection zza;

    zzy(Collection r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* bridge */ /* synthetic */ Object then(@NonNull Task r3) throws Exception {
        ArrayList r4 = new ArrayList();
        Iterator r5 = this.zza.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(((Task) r5.next()).getResult());
        goto L4
    L6:
        return r4;
    }
}
