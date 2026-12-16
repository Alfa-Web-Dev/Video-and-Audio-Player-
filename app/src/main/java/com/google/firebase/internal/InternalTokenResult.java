package com.google.firebase.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.mbridge.msdk.mbbid.out.BidResponsed;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class InternalTokenResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f44174a;

    public boolean equals(Object r3) {
        if ((r3 instanceof InternalTokenResult) == true) goto L7;
        return false;
    L7:
        return Objects.equal(this.f44174a, ((InternalTokenResult) r3).f44174a);
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.f44174a});
    }

    public String toString() {
        return Objects.toStringHelper(this).add(BidResponsed.KEY_TOKEN, this.f44174a).toString();
    }
}
