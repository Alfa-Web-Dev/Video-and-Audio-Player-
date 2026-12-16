package com.google.android.gms.common;

import android.content.pm.Signature;
import android.content.pm.SigningInfo;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ Signature[] a(SigningInfo r3) {
        return r3.getSigningCertificateHistory();
    }
}
