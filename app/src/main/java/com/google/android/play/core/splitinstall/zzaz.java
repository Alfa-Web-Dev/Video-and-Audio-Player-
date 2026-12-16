package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzaz extends zzbb {
    zzaz(zzbc r3, TaskCompletionSource r4) {
        super(r3, r4);
    }

    @Override // com.google.android.play.core.splitinstall.zzbb, com.google.android.play.core.splitinstall.internal.zzbq
    public final void x(List r3) {
        super.x(r3);
        ArrayList r4 = new ArrayList(r3.size());
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(SplitInstallSessionState.n((Bundle) r5.next()));
        goto L4
    L6:
        this.f34888a.trySetResult(r4);
    }
}
