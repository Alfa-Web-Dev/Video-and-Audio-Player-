package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zaag implements zaba {
    private final zabd zaa;
    private boolean zab;

    public zaag(zabd r3) {
        this.zab = false;
        this.zaa = r3;
    }

    @Override // com.google.android.gms.common.api.internal.zaba
    public final void zaa() {
    }

    @Override // com.google.android.gms.common.api.internal.zaba
    public final BaseImplementation.ApiMethodImpl zab(BaseImplementation.ApiMethodImpl r3) {
        zac(r3);
        return r3;
    }

    @Override // com.google.android.gms.common.api.internal.zaba
    public final BaseImplementation.ApiMethodImpl zac(BaseImplementation.ApiMethodImpl r4) {
        zabd r3 = this.zaa;     // Catch: DeadObjectException -> L10
        zaaz r5 = r3.zag;     // Catch: DeadObjectException -> L10
        r5.zai.zaa(r4);     // Catch: DeadObjectException -> L10
        Api.AnyClientKey r6 = r4.getClientKey();     // Catch: DeadObjectException -> L10
        Api.Client r7 = (Api.Client) r5.zac.get(r6);     // Catch: DeadObjectException -> L10
        Preconditions.checkNotNull(r7, "Appropriate Api was not requested.");     // Catch: DeadObjectException -> L10
        if (r7.isConnected() == false) goto L5;
    L8:
        r4.run(r7);     // Catch: DeadObjectException -> L10
        return r4;
    L5:
        if (r3.zab.containsKey(r4.getClientKey()) == false) goto L8;
        r4.setFailedResult(new Status(17));     // Catch: DeadObjectException -> L10
        return r4;
    L10:
        this.zaa.zar(new zaae(this, this));
        return r4;
    }

    @Override // com.google.android.gms.common.api.internal.zaba
    public final boolean zad() {
        if (this.zab == true) goto L13;
        zabd r3 = this.zaa;
        Set r4 = r3.zag.zah;
        if (r4 != null) goto L8;
    L15:
        r3.zaq(null);
        return true;
    L8:
        if (r4.isEmpty() == true) goto L15;
        this.zab = true;
        Iterator r5 = r4.iterator();
    L11:
        if (r5.hasNext() == false) goto L18;
        ((zacs) r5.next()).zab();
        goto L11
    L18:
        return false;
    L13:
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.zaba
    public final void zae() {
        if (this.zab == false) goto L6;
        this.zab = false;
        this.zaa.zar(new zaaf(this, this));
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zaba
    public final void zaf(@Nullable Bundle r3) {
    }

    @Override // com.google.android.gms.common.api.internal.zaba
    public final void zag(ConnectionResult r3, Api r4, boolean r5) {
    }

    @Override // com.google.android.gms.common.api.internal.zaba
    public final void zah(int r3) {
        zabd r4 = this.zaa;
        r4.zaq(null);
        boolean r5 = this.zab;
        r4.zah.zac(r3, r5);
    }

    final void zai() {
        if (this.zab == false) goto L6;
        this.zab = false;
        this.zaa.zag.zai.zab();
        zad();
        return;
    }

    final /* synthetic */ zabd zaj() {
        return this.zaa;
    }
}
