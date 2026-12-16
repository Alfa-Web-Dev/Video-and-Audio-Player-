package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zaaa {
    private final Map zaa;
    private final Map zab;

    public zaaa() {
        this.zaa = Collections.synchronizedMap(new WeakHashMap());
        this.zab = Collections.synchronizedMap(new WeakHashMap());
    }

    private final void zah(boolean r5, Status r6) {
        Map r3 = this.zaa;
        monitor-enter(r3);
        HashMap r4 = new HashMap(r3);     // Catch: Throwable -> L30
        monitor-exit(r3);     // Catch: Throwable -> L30
        Map r7 = this.zab;
        monitor-enter(r7);
        HashMap r8 = new HashMap(r7);     // Catch: Throwable -> L27
        monitor-exit(r7);     // Catch: Throwable -> L27
        Iterator r9 = r4.entrySet().iterator();
    L12:
        if (r9.hasNext() == false) goto L18;
        Map.Entry r10 = (Map.Entry) r9.next();
        if (r5 == true) goto L17;
        if (((Boolean) r10.getValue()).booleanValue() == false) goto L12;
    L17:
        ((BasePendingResult) r10.getKey()).forceFailureUnlessReady(r6);
        goto L12
    L18:
        Iterator r11 = r8.entrySet().iterator();
    L20:
        if (r11.hasNext() == false) goto L26;
        Map.Entry r12 = (Map.Entry) r11.next();
        if (r5 == true) goto L25;
        if (((Boolean) r12.getValue()).booleanValue() == false) goto L20;
    L25:
        ((TaskCompletionSource) r12.getKey()).trySetException(new ApiException(r6));
        goto L20
    L26:
        return;
    L27:
        th = move-exception;
        throw th;
    L30:
        th = move-exception;
        throw th;
    }

    final void zaa(BasePendingResult r3, boolean r4) {
        Boolean r5 = Boolean.valueOf(r4);
        this.zaa.put(r3, r5);
        r3.addStatusListener(new zay(this, r3));
    }

    final void zab(TaskCompletionSource r3, boolean r4) {
        Boolean r5 = Boolean.valueOf(r4);
        this.zab.put(r3, r5);
        r3.getTask().addOnCompleteListener(new zaz(this, r3));
    }

    final boolean zac() {
        if (this.zaa.isEmpty() == true) goto L5;
        return true;
    L5:
        if (this.zab.isEmpty() == false) goto L11;
        return false;
    L11:
        return true;
    }

    public final void zad() {
        zah(false, GoogleApiManager.zaa);
    }

    final void zae(int r4, @Nullable String r5) {
        StringBuilder r3 = new StringBuilder("The connection to Google Play services was lost");
        if (r4 != 1) goto L6;
        r3.append(" due to service disconnection.");
    L8:
        if (r5 == null) goto L10;
        r3.append(" Last reason for disconnect: ");
        r3.append(r5);
    L10:
        zah(true, new Status(20, r3.toString()));
        return;
    L6:
        if (r4 != 3) goto L8;
        r3.append(" due to dead object exception.");
        goto L8
    }

    final /* synthetic */ Map zaf() {
        return this.zaa;
    }

    final /* synthetic */ Map zag() {
        return this.zab;
    }
}
